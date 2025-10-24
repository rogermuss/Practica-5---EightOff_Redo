package eightoff_logica;

import DeckOfCards.CartaInglesa;
import eightoff_gui.Estado;

//Clase que permite guardar un estado de juego en conjunto de las cartas que se movieron para generar dicho estado
public class Movimiento {

    Estado estado;
    CartaInglesa carta1; //carta seleccionada a mover
    CartaInglesa carta2; //carta fija en la que se posiciona la carta seleccionada

    public Movimiento() {
        carta1 = null;
        carta2 = null;
        estado = null;
    }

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
        if(carta2 == null){
            return "Movimiento: " + carta1 + " a WasteZone ";
        }
        else if(carta2.toString().equals(carta1.toString())){
            return "Movimiento: " + carta1 + " a Foundation ";
        }
        return "Movimiento: " + carta1 + " a " + carta2   ;
    }
}
