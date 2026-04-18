/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package funcional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 *
 * @author Gerardo Arias
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner sn = new Scanner(System.in);
//        IOperacion operacion = (a,b)->{return a+b;};
//        System.out.println(operacion.operacion(sn.nextInt(), sn.nextInt()));
//        IOperacion operacion2 = (a,b)->{return a-b;};
//        System.out.println(operacion2.operacion(sn.nextInt(), sn.nextInt()));
//        IOperacion operacion3 = (a,b)->{return a*b;};
//        System.out.println(operacion3.operacion(sn.nextInt(), sn.nextInt()));
//        IOperacion2 operacion4 = (a,b)->{return a/b;};
//        System.out.println(operacion4.operacion(sn.nextInt(), sn.nextInt()));

        List<Integer> numeros = Arrays.asList(1,2,3,4,5,6,7,8,10);
        List<Integer> pares = new ArrayList<Integer>();
        //Iperativo
//        for(int i=0; i<numeros.size(); i++){
//            if(numeros.get(i)%2==0){
//                pares.add(numeros.get(i));
//            }
//        }

        //Declarativo
        pares = numeros.stream().filter( n -> n % 2 == 0).collect(Collectors.toList());
        System.out.println(pares);
    }
    
}
