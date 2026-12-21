package juego;

public class Casilla {
    private boolean mina;
    private boolean blanco;
    private boolean bandera;
    private boolean visible;
    private int numero;

    public boolean isMina() {
        return mina;
    }

    public boolean isBlanco() {
        return blanco;
    }

    public boolean isBandera() {
        return bandera;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getNumero() {
        return numero;
    }

    public void setMina(boolean mina) {
        this.mina = mina;
    }

    public void setBandera(boolean bandera) {
        this.bandera = bandera;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}



