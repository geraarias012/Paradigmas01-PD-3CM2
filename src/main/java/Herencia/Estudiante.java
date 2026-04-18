/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Herencia;

/**
 *
 * @author Gerardo
 */
public class Estudiante extends Persona{
    
    private String escuela;
    
    private String nivel;
    
    public Estudiante(){
        super();
        this.escuela = null;
        this.nivel = null;
    }
    
    public Estudiante(String escuela, String nivel, String nombre, String curp, int edad){
        super(nombre,curp,edad);
        this.escuela = escuela;
        this.nivel = nivel;        
        
    }

    public String getEscuela() {
        return escuela;
    }

    public void setEscuela(String escuela) {
        this.escuela = escuela;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
    
    

}
