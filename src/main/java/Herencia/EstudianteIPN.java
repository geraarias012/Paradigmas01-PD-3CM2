/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Herencia;

/**
 *
 * @author Gerardo
 */
public class EstudianteIPN extends Estudiante{
    
    private String boleta;
    
    private String campus;
    
    private String carrera;
    
    public EstudianteIPN(){
        super();
        this.boleta = null;
        this.campus = null;
        this.carrera = null;
    }
    
    public EstudianteIPN(String boleta, String campus, String carrera, String escuela, String nivel, String nombre, String curp, int edad){
        super(escuela, nivel, nombre, curp, edad);
        this.boleta = boleta;
        this.campus = campus;
        this.carrera = carrera;
    }

    public String getBoleta() {
        return boleta;
    }

    public void setBoleta(String boleta) {
        this.boleta = boleta;
    }

    public String getCampus() {
        return campus;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    
}
