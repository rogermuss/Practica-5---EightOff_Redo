package eightoff_logica;

import DeckOfCards.CartaInglesa;
import eightoff_gui.Estado;

public class Movimiento {

    Estado estado;
    CartaInglesa carta1; //carta seleccionada a mover
    CartaInglesa carta2; //carta fija en la que se posiciona la carta seleccionada

    public void setCarta1(CartaInglesa carta1) {
        this.carta1 = carta1;
    }

    public void setCarta2(CartaInglesa carta2) {
        this.carta2 = carta2;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public CartaInglesa getCarta1() {
        return carta1;
    }

    public CartaInglesa getCarta2() {
        return carta2;
    }

    public Estado getEstado() {
        return estado;
    }

    public String toString(){
        return "Movimiento: " + carta1 + " a " + carta2   ;
    }
}
