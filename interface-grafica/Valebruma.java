import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.charset.Charset;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.regex.*;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.text.*;
import personagens.*;
import util.Sorteio;

/** Janela independente. O mesmo Jogo do terminal continua decidindo cada turno. */
public final class Valebruma extends JPanel {
    static final Color NOITE = new Color(0x101B29), OURO = new Color(0xF2C477),
        MARFIM = new Color(0xFFF1D5), CINZA = new Color(0xAEC2D3), AZUL = new Color(0x203449);
    static final Pattern OPCAO = Pattern.compile("^(\\d+) - (.+)");
    static final Pattern INIMIGO = Pattern.compile("^(.+?) \\| Vida: (\\d+) \\| Defesa: (\\d+)$");
    final BufferedImage[] artes = new BufferedImage[4];
    final JPanel painel = new JPanel(new BorderLayout(0, 18));
    final JPanel acoes = bloco();
    final JTextPane diario = new JTextPane();
    final JTextField nome = new JTextField();
    final LinkedBlockingQueue<String> escolhas = new LinkedBlockingQueue<>();
    final ByteArrayOutputStream texto = new ByteArrayOutputStream();
    final Long semente;
    Jogo jogo;
    Personagem heroi;
    int arte, etapa, rodada, correntes, vidaAlvo, defesaAlvo, maxAlvo;
    String inimigo = "", evento = "";
    boolean aguardando;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                var tela = new Valebruma(args.length == 0 ? null : Long.valueOf(args[0]));
                JFrame janela = new JFrame("O Sino de Valebruma");
                janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                janela.setContentPane(tela);
                janela.setIconImage(tela.artes[0]);
                var area = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
                janela.setMinimumSize(new Dimension(Math.min(850,area.width),Math.min(590,area.height)));
                janela.setSize(Math.min(1120,area.width), Math.min(740,area.height));
                janela.setLocationRelativeTo(null);
                janela.setVisible(true);
                tela.nome.requestFocusInWindow();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.toString(), "Valebruma", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    Valebruma(Long semente) throws IOException {
        this.semente = semente;
        String[] arquivos = {"sino","trilha","golem","bau"};
        for (int i=0;i<4;i++) {
            String caminho="imagens/"+arquivos[i]+".png";
            var recurso=Valebruma.class.getResource("/"+caminho);
            artes[i] = recurso!=null ? ImageIO.read(recurso) :
                ImageIO.read(new File("interface-grafica",caminho));
        }
        setBackground(NOITE);
        setLayout(null);
        painel.setOpaque(false);
        add(painel);
        diario.setEditable(false);
        diario.setBackground(NOITE);
        diario.setForeground(MARFIM);
        diario.setFont(fonte(17));
        nome.setFont(fonte(18));
        nome.setCaretColor(MARFIM);
        nome.setForeground(MARFIM);
        nome.setBackground(AZUL);
        nome.setBorder(new CompoundBorder(new LineBorder(new Color(0x52677D)),new EmptyBorder(10,14,10,14)));
        nome.addActionListener(e -> acoes.getComponent(0).requestFocusInWindow());
        inicio();
    }

    @Override public void doLayout() {
        int x = getWidth()*39/100;
        int margem = getHeight()<620 ? 20 : 36;
        painel.setBounds(x+32,margem,getWidth()-x-64,getHeight()-2*margem);
    }

    static Font fonte(int tamanho) { return new Font("Segoe UI", Font.PLAIN, tamanho); }
    static Font titulo(int tamanho) { return new Font("Georgia", Font.BOLD, tamanho); }
    static JPanel bloco() {
        JPanel p = new JPanel(new GridLayout(0,1,0,8));
        p.setOpaque(false);
        return p;
    }
    static JLabel legenda(String s, Font f, Color cor) {
        JLabel l = new JLabel(s);
        l.setFont(f);
        l.setForeground(cor);
        return l;
    }
    static void barra(Graphics2D g,int x,int y,int w,String tipo,int valor,int max,Color cor) {
        g.setColor(MARFIM);
        g.setFont(fonte(16).deriveFont(Font.BOLD));
        g.drawString(tipo,x,y);
        String s = valor+" / "+max;
        g.drawString(s,x+w-g.getFontMetrics().stringWidth(s),y);
        g.setColor(new Color(0x344459));
        g.fillRoundRect(x,y+10,w,9,7,7);
        g.setColor(cor);
        g.fillRoundRect(x,y+10,w*valor/Math.max(1,max),9,7,7);
    }
    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D)graphics.create();
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        int w=getWidth()*39/100, h=getHeight();
        g.clipRect(0,0,w,h);
        BufferedImage img=artes[arte];
        double escala=Math.max((double)w/img.getWidth(),(double)h/img.getHeight());
        int iw=(int)Math.ceil(img.getWidth()*escala), ih=(int)Math.ceil(img.getHeight()*escala);
        g.drawImage(img,(w-iw)/2,(h-ih)/2,iw,ih,null);
        g.setPaint(new GradientPaint(0,h/3,new Color(6,13,22,0),0,h-75,new Color(6,13,22,248)));
        g.fillRect(0,0,w,h);
        g.setColor(OURO);
        g.fillRect(w-2,0,2,h);
        int x=30;
        if (heroi==null) {
            g.setFont(titulo(Math.min(46,w/9)));
            g.setColor(MARFIM);
            g.drawString("O Sino de",x,h-108);
            g.setColor(OURO);
            g.drawString("Valebruma",x,h-53);
        } else {
            int y=h-195;
            g.setFont(fonte(15).deriveFont(Font.BOLD));
            g.drawString(heroi.getClass().getSimpleName().toUpperCase(),x,y-42);
            g.setColor(MARFIM);
            g.setFont(titulo(30));
            String n=heroi.getNome();
            while(n.length()>1 && g.getFontMetrics().stringWidth(n)>w-70)
                n=n.substring(0,n.length()-1);
            g.drawString(n.equals(heroi.getNome()) ? n : n+"…",x,y);
            g.setFont(fonte(17));
            g.drawString("Ataque  "+heroi.getAtaque()+"      Defesa  "+heroi.getDefesa(),x,y+35);
            barra(g,x,y+80,w-60,"Vida",heroi.getVidaAtual(),heroi.getVidaMaxima(),new Color(0xEA7971));
            if (heroi instanceof Mago m) barra(g,x,y+143,w-60,"Mana",m.getManaAtual(),m.getManaMaxima(),new Color(0x79B9FF));
            else if (heroi instanceof Arqueiro a) barra(g,x,y+143,w-60,"Foco",a.getFoco(),2,OURO);
            else barra(g,x,y+143,w-60,"Correntes partidas",correntes,8,OURO);
        }
        g.dispose();
    }

    JButton botao(String rotulo, Runnable comando) {
        JButton b=new JButton(rotulo);
        b.setUI(new BasicButtonUI(){
            @Override protected void paintText(Graphics g, AbstractButton botao, Rectangle r, String s){
                g.setColor(botao.isEnabled()?botao.getForeground():CINZA);
                g.drawString(s,r.x,r.y+g.getFontMetrics().getAscent());
            }
        });
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setFont(fonte(16).deriveFont(Font.BOLD));
        b.setForeground(MARFIM);
        b.setBackground(AZUL);
        b.setRolloverEnabled(true);
        b.setBorder(new EmptyBorder(11,16,11,16));
        b.getModel().addChangeListener(e -> {
            boolean ativo=b.isEnabled() && b.getModel().isRollover();
            b.setBackground(!b.isEnabled() ? new Color(0x182636) : ativo ? OURO : AZUL);
            b.setForeground(ativo ? NOITE : MARFIM);
        });
        b.addActionListener(e -> comando.run());
        acoes.add(b);
        return b;
    }
    void inicio() {
        heroi=null;
        etapa=rodada=correntes=arte=0;
        inimigo=evento="";
        diario.setText("");
        painel.removeAll();
        acoes.removeAll();
        acoes.setLayout(new GridLayout(0,1,0,10));
        JPanel form=new JPanel(new BorderLayout(0,18));
        form.setOpaque(false);
        JPanel cab=new JPanel(new BorderLayout(0,8));
        cab.setOpaque(false);
        cab.add(legenda("N O V A   C A M P A N H A",fonte(13).deriveFont(Font.BOLD),OURO),"North");
        cab.add(legenda("Escolha seu herói",titulo(34),MARFIM),"Center");
        cab.add(legenda("Quebre as oito correntes e leve as crianças de volta à vila.",fonte(16),CINZA),"South");
        form.add(cab,"North");
        JPanel campo=new JPanel(new BorderLayout(0,7));
        campo.setOpaque(false);
        campo.add(legenda("Nome do herói",fonte(15),MARFIM),"North");
        campo.add(nome,"Center");
        campo.add(legenda("Selecione uma classe para começar",fonte(15),OURO),"South");
        form.add(campo,"Center");
        String[] classes={"Guerreiro","Mago","Arqueiro"};
        String[] detalhes={"Golpe pesado e defesa temporária","Bola de fogo e meditação","Acumule foco para o tiro preciso"};
        Personagem[] tipos={new Guerreiro(""),new Mago(""),new Arqueiro("")};
        for(int i=0;i<3;i++){
            int id=i+1;
            Personagem p=tipos[i];
            botao("<html><b>"+classes[i]+"</b> &nbsp; <span style='font-size:12pt;font-weight:normal'>"+
                p.getVidaMaxima()+" vida &nbsp; · &nbsp; "+p.getAtaque()+" ataque &nbsp; · &nbsp; "+
                p.getDefesa()+" defesa<br>"+detalhes[i]+"</span></html>",()->iniciar(id));
        }
        form.add(acoes,"South");
        JPanel centro=new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints c=new GridBagConstraints();
        c.fill=GridBagConstraints.HORIZONTAL;
        c.weightx=1;
        centro.add(form,c);
        painel.add(centro);
        revalidate();
        repaint();
    }

    // Entrada mantém um Scanner estático. A mesma fila atende inclusive às novas partidas.
    final InputStream teclado = new InputStream() {
        byte[] linha = new byte[0];
        int pos;
        @Override public int read(byte[] b,int off,int len) throws IOException {
            if(len==0) return 0;
            if(pos==linha.length) {
                if(escolhas.isEmpty()) atualizar(false);
                try {
                    linha=(escolhas.take()+"\n").getBytes(Charset.defaultCharset());
                    pos=0;
                } catch(InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                }
            }
            int n=Math.min(len,linha.length-pos);
            System.arraycopy(linha,pos,b,off,n);
            pos+=n;
            return n;
        }
        @Override public int read() throws IOException {
            byte[] b=new byte[1];
            read(b,0,1);
            return b[0]&255;
        }
    };

    void iniciar(int id) {
        acoes.removeAll();
        escolhas.clear();
        escolhas.add(nome.getText().replaceAll("\\R"," ").strip());
        escolhas.add(String.valueOf(id));
        jogo=new Jogo();
        texto.reset();
        System.setIn(teclado);
        System.setOut(new PrintStream(texto,true,Charset.defaultCharset()));
        new Thread(()->{
            try {
                if(semente!=null) Sorteio.definirSemente(semente);
                jogo.iniciar();
            } catch(RuntimeException e){
                e.printStackTrace(System.err);
                System.out.println("Erro na partida. "+e.getMessage());
            } finally {
                atualizar(true);
            }
        },"campanha").start();
    }

    void atualizar(boolean fim) {
        String saida=texto.toString(Charset.defaultCharset());
        texto.reset();
        SwingUtilities.invokeLater(()->mostrar(saida,fim));
    }

    JButton opcao(int id,String s) {
        return botao(s,()->{
            if(!aguardando) return;
            aguardando=false;
            for(Component b:acoes.getComponents()) b.setEnabled(false);
            escolhas.add(String.valueOf(id));
        });
    }

    void registrar(String s,Color cor) {
        StyledDocument doc=diario.getStyledDocument();
        SimpleAttributeSet estilo=new SimpleAttributeSet();
        StyleConstants.setForeground(estilo,cor);
        StyleConstants.setFontFamily(estilo,"Segoe UI");
        StyleConstants.setFontSize(estilo,16);
        StyleConstants.setBold(estilo,cor==OURO);
        try {doc.insertString(doc.getLength(),s+"\n",estilo);}
        catch(BadLocationException e){throw new IllegalStateException(e);}
    }

    void mostrar(String saida,boolean fim) {
        heroi=jogo.getJogador();
        painel.removeAll();
        acoes.removeAll();
        boolean explorar=saida.contains("1 - Explorar");
        boolean bolsa=saida.contains("Escolha um item para usar");
        boolean luta=saida.contains("1 - Ataque básico") && !bolsa;
        boolean status=false;
        for(String linha:saida.lines().toList()){
            String s=linha.strip();
            if(s.isEmpty() || s.startsWith("===")) continue;
            if(s.startsWith("---")){status=false;continue;}
            if(s.startsWith("Status do personagem")){status=true;continue;}
            if(status || s.startsWith("Digite o nome") || s.startsWith("Escolha a sua classe")
                    || s.startsWith("O Sino de Valebruma") || s.startsWith("Sua escolha")
                    || s.startsWith("Escolha um item") || s.startsWith("Inventário:")
                    || s.startsWith("Foco:") || s.startsWith("Mana:")) continue;
            if(s.startsWith("Etapa ")){
                etapa=Integer.parseInt(s.split("[ /]")[1]);
                continue;
            }
            if(s.startsWith("Rodada ")){
                rodada=Integer.parseInt(s.split(" ")[1]);
                continue;
            }
            Matcher alvo=INIMIGO.matcher(s);
            if(alvo.matches()){
                inimigo=alvo.group(1).split(",")[0];
                vidaAlvo=Integer.parseInt(alvo.group(2));
                defesaAlvo=Integer.parseInt(alvo.group(3));
                maxAlvo=rodada==1?vidaAlvo:Math.max(maxAlvo,vidaAlvo);
                continue;
            }
            if(s.startsWith("Evento: ") || s.startsWith("Evento Chefe: ")){
                evento=s.substring(s.indexOf(':')+2);
                registrar("\n"+evento,OURO);
                continue;
            }
            Matcher m=OPCAO.matcher(s);
            if(m.matches()){
                if(!explorar && !luta && !bolsa && !fim)
                    opcao(Integer.parseInt(m.group(1)),m.group(2));
                continue;
            }
            if(s.startsWith("A corrente se parte")) correntes++;
            Color cor=s.contains("venceu")||s.startsWith("A corrente")||s.contains("fúria!")?OURO:
                    s.startsWith("Você causou")?new Color(0x91E3CC):
                    s.contains(" de dano")?new Color(0xFF9A8F):MARFIM;
            registrar(s,cor);
        }
        String rotulo;
        if(fim){
            rotulo=saida.contains("Vitória!")?"Vitória":saida.contains("Fim de jogo")?"Derrota":"Fim da partida";
            arte=0;
            botao("Nova partida",this::inicio);
            botao("Fechar",()->System.exit(0));
        } else if(bolsa){
            rotulo="Inventário";
            arte=3;
            int i=0;
            for(var slot:heroi.getInventario().getSlots()){
                var item=slot.getItem();
                opcao(++i,item.getNome()+"  ×"+slot.getQuantidade()+"   ·   "+item.getDescricao()).setToolTipText(item.getDescricao());
            }
            opcao(0,"Voltar");
        } else if(explorar){
            rotulo=etapa==14?"A Porta do Inferno":"Trilha de Valebruma";
            arte=etapa==14?0:1;
            opcao(1,"Explorar");
            opcao(3,"Inventário");
            botao("Ver atributos",()->JOptionPane.showMessageDialog(this,
               "Vida  "+heroi.getVidaAtual()+"/"+heroi.getVidaMaxima()+"\nAtaque  "+heroi.getAtaque()+
               "\nDefesa  "+heroi.getDefesa()+"\nCorrentes partidas  "+correntes+"/8",
               heroi.getClass().getSimpleName(),JOptionPane.PLAIN_MESSAGE));
            botao("Encerrar partida",()->{
                if(JOptionPane.showConfirmDialog(this,"Encerrar a partida atual?","Valebruma",
                        JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION && aguardando){
                    aguardando=false;
                    escolhas.add("4");
                }
            });
        } else if(luta){
            rotulo=inimigo;
            arte=inimigo.equals("Golem")?2:inimigo.equals("Baphomet")?0:1;
            opcao(1,"Ataque básico");
            if(heroi instanceof Guerreiro){
                opcao(2,"Golpe pesado").setToolTipText("Libera 3× o ataque no próximo turno.");
                opcao(3,"Defesa +3  ·  3 rodadas");
            } else if(heroi instanceof Mago m){
                opcao(2,"Bola de fogo  ·  20 mana").setEnabled(m.getManaAtual()>=20);
                opcao(3,"Meditar  ·  +10 mana extra");
            } else if(heroi instanceof Arqueiro a){
                opcao(2,"Tiro preciso  ·  2 de foco").setEnabled(a.getFoco()>=2);
            }
            opcao(heroi instanceof Arqueiro?3:4,"Usar item").setEnabled(!heroi.getInventario().estaVazio());
        } else {
            rotulo=evento;
            arte=evento.contains("Baú")?3:0;
        }
        aguardando=!fim;
        acoes.setLayout(new GridLayout(0,explorar||luta||fim?2:1,10,9));
        JPanel topo=new JPanel(new BorderLayout(0,7));
        topo.setOpaque(false);
        topo.add(legenda("ETAPA  "+etapa+"/14      ·      CORRENTES  "+correntes+"/8"+
            (luta?"      ·      RODADA  "+rodada:""),fonte(14).deriveFont(Font.BOLD),OURO),"North");
        topo.add(legenda(rotulo,titulo(31),MARFIM),"Center");
        if(luta){
            JPanel hp=new JPanel(){
                @Override protected void paintComponent(Graphics g){
                    super.paintComponent(g);
                    barra((Graphics2D)g,0,19,getWidth(),"Vida do inimigo    ·    Defesa "+defesaAlvo,vidaAlvo,maxAlvo,new Color(0xD68A5A));
                }
            };
            hp.setOpaque(false);
            hp.setPreferredSize(new Dimension(1,42));
            topo.add(hp,"South");
        }
        painel.add(topo,"North");
        JScrollPane scroll=new JScrollPane(diario);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(9,0));
        painel.add(scroll,"Center");
        painel.add(acoes,"South");
        revalidate();
        repaint();
        SwingUtilities.invokeLater(()->{
            diario.setCaretPosition(diario.getDocument().getLength());
            JScrollBar bar=scroll.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }
}
