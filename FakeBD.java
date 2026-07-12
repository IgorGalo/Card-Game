package tp4;

import java.util.Random;
import java.util.Vector;

public class FakeBD {

    private Vector<Carta> Cartas;

    public FakeBD() {
        this.Cartas = new Vector<>();
    }

    public void insereNovaCarta(Carta novaCarta) {
        this.Cartas.add(novaCarta);
    }

    public Carta selecionaCartaAleatória() {
        Random ger = new Random();
        int valorAle = ger.nextInt(1, Cartas.size());
        return Cartas.get(valorAle);

    }

    public Vector<Carta> getCartas() {
        return Cartas;
    }
    public void deletaCarta(int ÍndiceCarta){
        Cartas.removeElementAt(ÍndiceCarta);
        
    }

}
