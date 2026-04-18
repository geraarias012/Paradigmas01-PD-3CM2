/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package Animal;

import java.awt.Color;
import java.util.Scanner;


/**
 *
 * @author Gerardo
 */
public class EscenarioComparacion {

    public static void main(String[] args) {
        //crear un objeto
//        Animal aux = new Animal("topo", 123.0, Color(225, 0, 0), true);
//                System.out.println();
//                aux.setColor(0, 225, 0);
//                System.out.println("El animal es un(a) "+aux.getTipo()+", pesa "+aux.getPeso()+" kg, es de color "+aux.getColor()+", es invertebrado? "+aux.isInver());
        
        Scanner entrada = new Scanner(System.in);
        Animal aux = new Animal();
        System.out.println("Introsuzca el tipo de animal: ");
        aux.setTipo(entrada.nextLine());
        System.out.println("Introsuzca el peso del animal: ");
        aux.setPeso(entrada.nextDouble());
        entrada.nextLine();
        System.out.println("Introsuzca el color de animal: ");
//        aux.setColor(entrada.nextLine());
        System.out.println("Es invertebrado?");
        aux.setInver(entrada.nextBoolean());
        System.out.println("El animal es un(a) "+aux.getTipo()+", pesa "+aux.getPeso()+" kg, es de color "+aux.getColor()+", es invertebrado? "+aux.isInver());
        
        /*
        aux.setTipo("Pato");
        aux.setColor("Rojo");
        aux.setInver(false);
        aux.setPeso(2.5);
        
        System.out.println("El animal es un(a) "+aux.getTipo()+", es de color "+aux.getColor()+", pesa "+aux.getPeso()+" kg, ¿es invertebrado? "+aux.isInver());
        
        Animal aux2 = new Animal();
        aux2.setTipo("Perro");
        aux2.setColor("Negro");
        aux2.setInver(false);
        aux2.setPeso(10);
        
        System.out.println("El animal es un(a) "+aux2.getTipo()+", es de color "+aux2.getColor()+", pesa "+aux2.getPeso()+" kg, ¿es invertebrado? "+aux2.isInver());
    
        Animal aux3 = new Animal();
        aux3.setTipo("Hiena");
        aux3.setColor("Cafe");
        aux3.setInver(false);
        aux3.setPeso(50);
        
        System.out.println("El animal es un(a) "+aux3.getTipo()+", es de color "+aux3.getColor()+", pesa "+aux3.getPeso()+" kg, ¿es invertebrado? "+aux3.isInver());
        */
    }

    private static Color Color(int i, int i0, int i1) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
