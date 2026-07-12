
package tp4;

import java.util.Vector;

public class Jogador {

    private int vida=10000 ;
    private Vector<Carta> Mão;

    public Jogador() {
        this.Mão = new Vector<>();
    }

    public Vector<Carta> getMão() {
        return Mão;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public void setMão(Vector<Carta> Mão) {
        this.Mão = Mão;
    }

    public Jogador AdicionaCartas(Carta NovaCarta) {

        Mão.add(NovaCarta);

        return null;
    }

}
