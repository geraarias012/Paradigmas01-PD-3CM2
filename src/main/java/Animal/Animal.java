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
public class Animal extends SerVivo{
    
    //atributo (variables) Modificador de Acceso(MA)/tipo/identificador
    //Clases wrapper
    private String tipo;
    private double peso;
    private Color color;
    private boolean inver;
    
    public Animal(){
    tipo = null;
    peso = 0;
    color = new Color(0, 0, 0);
    inver = false;
    
    }
    
    public Animal(String tipo, double peso, Color color, boolean inver){
        this.tipo = tipo;
        this.peso = peso;
        this.color = color;
        this.inver = inver;
    }
    
    //MA / Valor de Retotno(VR) / identificador / parametros / implementación
    
    public void saludar (){
        
     System.out.println("Hi, soy un "+tipo+"y mi peso es: "+peso);
        
    }
    
    public void saludar (String persona){
        
     System.out.println("Hi "+persona+", soy un "+tipo+"y mi peso es: "+peso);
        
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean isInver() {
        return inver;
    }

    public void setInver(boolean inver) {
        this.inver = inver;
    }

    void setColor(int i, int i0, int i1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
}
