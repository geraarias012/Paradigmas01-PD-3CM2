/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package Herencia;

import java.util.Scanner;

/**
 *
 * @author Gerardo
 */
public class ProyectoHerencia {

    public static void main(String[] args) {
        //Scanner entrada = new Sacanner(System.in);}
        
        /*Estudiante_de_ISC aux = new Estudiante_de_ISC();
        aux.setNombre("Gerardo Arias Magaña");
        aux.setEdad(18);
        aux.setCurp("AIMG031010HGTRGRA5");
        aux.setEscuela("Instituto Politecnico Nacional");
        aux.setNivel("Superior");
        aux.setBoleta("2022670191");
        aux.setCarrera("Ingenieria en Sistemas Computacionales");
        aux.setCampus("Zacatecas");
        aux.setGrupo("3CM2");
        System.out.println("Pernosa 1");
        System.out.println("Nombre del Alumno: "+aux.getNombre());
        System.out.println("Edad del Alumno: "+aux.getEdad()+" años");
        System.out.println("CURP del Alumno: "+aux.getCurp());
        System.out.println("Nivel al que pertenece el Alumno: "+aux.getNivel());
        System.out.println("Escuela a la que pertenece el Alumno: "+aux.getEscuela());
        System.out.println("Campus al que pertenece el Alumno: "+aux.getCampus());
        System.out.println("Boleta del Alumno: "+aux.getBoleta());
        System.out.println("Carrera a la que pertenece el Alumno: "+aux.getCarrera());
        System.out.println("Grupo al que pertenece el Alumno: "+aux.getGrupo());
        
        EstudianteIPN aux2 = new EstudianteIPN();
        aux2.setNombre("Sebastian Eli Roman Alvarez");
        aux2.setEdad(19);
        aux2.setCurp("XXXXXXXXXXXXXXXXXX");
        aux2.setEscuela("Instituto Politecnico Nacional");
        aux2.setNivel("Superior");
        aux2.setBoleta("XXXXXXXXXX");
        aux2.setCarrera("Ingenieria en Sistemas Computacionales");
        aux2.setCampus("Zacatecas");
        System.out.println("\nPernosa 2");
        System.out.println("Nombre del Alumno: "+aux2.getNombre());
        System.out.println("Edad del Alumno: "+aux2.getEdad()+" años");
        System.out.println("CURP del Alumno: "+aux2.getCurp());
        System.out.println("Nivel al que pertenece el Alumno: "+aux2.getNivel());
        System.out.println("Escuela a la que pertenece el Alumno: "+aux2.getEscuela());
        System.out.println("Campus al que pertenece el Alumno: "+aux2.getCampus());
        System.out.println("Boleta del Alumno: "+aux2.getBoleta());
        System.out.println("Carrera a la que pertenece el Alumno: "+aux2.getCarrera());
        
        Estudiante aux3 = new Estudiante();
        aux3.setNombre("Brianna Denisse Madrigal Vargas");
        aux3.setEdad(19);
        aux3.setCurp("XXXXXXXXXXXXXXXXXX");
        aux3.setEscuela("Universidad Quetzalcoatl en Irapuato");
        aux3.setNivel("Superior");
        System.out.println("\nPernosa 3");
        System.out.println("Nombre del Alumno: "+aux3.getNombre());
        System.out.println("Edad del Alumno: "+aux3.getEdad()+" años");
        System.out.println("CURP del Alumno: "+aux3.getCurp());
        System.out.println("Nivel al que pertenece el Alumno: "+aux3.getNivel());
        System.out.println("Escuela a la que pertenece el Alumno: "+aux3.getEscuela());
        
        Persona aux4 = new Persona();
        aux4.setNombre("Ivan Arroyo Caldera");
        aux4.setEdad(19);
        aux4.setCurp("XXXXXXXXXXXXXXXXXX");
        System.out.println("\nPernosa 4");
        System.out.println("Nombre de la Persona: "+aux4.getNombre());
        System.out.println("Edad de la Persona: "+aux4.getEdad()+" años");
        System.out.println("CURP de la Persona: "+aux4.getCurp());
        */
        Estudiante_de_ISC isc1 = new Estudiante_de_ISC("3CM2", "2022670191", "UPIIZ", "IPN", "Superior", "Gerardo Arias Magaña", "AIMG031010HGTRGRA5", 18);
        
        System.out.println(isc1.getNombre());
        System.out.println(isc1.getEdad());
        System.out.println(isc1.getCurp());
        System.out.println(isc1.getNivel());
        System.out.println(isc1.getEscuela());
        System.out.println(isc1.getCampus());
        System.out.println(isc1.getCarrera());
        System.out.println(isc1.getBoleta());
        System.out.println(isc1.getGrupo());
    }
}
