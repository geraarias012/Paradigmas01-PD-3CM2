/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Animal;

import java.awt.Color;

/**
 *
 * @author Gerardo
 */
public class SerVivo {
    
    private String tipo;
    private double peso;
    private Color color;

    public SerVivo() {
        this.tipo = null;
        this.peso = 0.0;
        this.color = null;
    }

    public SerVivo(String tipo, double peso, Color color) {
        this.tipo = tipo;
        this.peso = peso;
        this.color = color;
    }

    /**
     * @return the tipo
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * @return the peso
     */
    public double getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(double peso) {
        this.peso = peso;
    }

    /**
     * @return the color
     */
    public Color getColor() {
        return color;
    }

    /**
     * @param color the color to set
     */
    public void setColor(Color color) {
        this.color = color;
    }
    
    
    
}
