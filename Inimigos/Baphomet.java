package Inimigos;

public class Baphomet extends Inimigo{

    private boolean faseFuria = false;

    //boss, com 20% de vida ou menos entra em fúria
    public Baphomet(){
        super("Baphomet, o Torturador de Almas", 90, 13, 6, 4);
        maxCuras = 1;
    }

    //especial dobro do ataque
    @Override
    public int ataqueEspecial(){
        return ataqueBase * 2;
    }

    //só 1 cura
    @Override
    public void cura(){
        recuperaVida(12);
    }

    //se chegou a 20% ou menos pela primeira vez, entra na fase 2
    @Override
    public void recebeDano(int dano){
        if(!estaVivo()){
            return;
        }
        super.recebeDano(dano);
        if(!faseFuria && vidaAtual * 5 <= getVidaMax()){
            entraEmFuria();
        }
    }

    private void entraEmFuria(){
        faseFuria = true;
        vidaAtual = getVidaMax();      // recupera toda a vida
        defesaBase = 0;                // perde a defesa
        ataqueBase = ataqueBase * 2;
        intervaloEspecial = 3;         // cooldown cai de 4 para 3
        contadorEspecial = 0;          // pra evitar especial no primeiro turno da fase
        System.out.println(getNome() + "\nO sino quase toca. Baphomet agarra a corda em chamas e entra em fúria!\n");
    }

    public boolean estaEmFuria(){
        return faseFuria;
    }
}
