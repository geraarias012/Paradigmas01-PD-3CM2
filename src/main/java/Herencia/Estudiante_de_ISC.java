/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Herencia;

/**
 *
 * @author Gerardo
 */
public class Estudiante_de_ISC extends EstudianteIPN{
    
    private String grupo;
    
    public Estudiante_de_ISC(){
        super();
        this.grupo = null;
    }
    
   
    
    public Estudiante_de_ISC(String grupo, String boleta, String campus, String escuela, String nivel, String nombre, String curp, int edad){
        super(boleta, campus, "ISC", escuela, nivel, nombre, curp, edad);
        this.grupo = grupo;
        
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
    
    
    
}
