/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Herencia;

/**
 *
 * @author Gerardo
 */
public class Persona {
    
    private String nombre;
    
    private String curp;
    
    private int edad;
    
    public Persona(){
        this.nombre = null;
        this.curp = null;
        this.edad = 0;
    }

    public Persona(String nombre, String curp, int edad) {
        this.nombre = nombre;
        this.curp = curp;
        this.edad = edad;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
}
