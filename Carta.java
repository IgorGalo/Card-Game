package tp4;

public class Carta {

    private String nome;
    private String desc;
    private int ataque;
    private int defesa;
    private String tipo;
    private boolean estado;
    //true - ataque; false - defesa
    private boolean posição;
    //true - posicionado; false - não posicionado

    private String Equipamento = "";
    private int AtqueEfetuado = 0;

    public void setEquipamento(int ataqueExtra, int defesaExtra, String EquipamentoAcoplado) {


        Equipamento = EquipamentoAcoplado;
        ataque = ataque + ataqueExtra;
        defesa = defesa + defesaExtra;
    }

    public void setAtqueEfetuado(int AtqueEfetuado) {
        this.AtqueEfetuado = AtqueEfetuado;
    }

    public int getAtqueEfetuado() {
        return AtqueEfetuado;
    }

   

    public void setEquipamento(String Equipamento) {
        this.Equipamento = Equipamento;
    }

    

    public String getEquipamento() {
        return Equipamento;
    }

    public Carta(String nome, String desc, int ataque, int defesa, String tipo) {
        this.nome = nome;
        this.desc = desc;
        this.ataque = ataque;
        this.defesa = defesa;
        this.tipo = tipo;
    }

    public void setPosição(boolean posição) {
        this.posição = posição;
    }

    public boolean isPosição() {
        return posição;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getNome() {
        return nome;
    }

    public String getDesc() {
        return desc;
    }

    public String getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getValor() {
        if (estado == true) {
            return ataque;
        } else {
            return defesa;
        }
    }
}
