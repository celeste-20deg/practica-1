/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listanombres;
import java.util.ArrayList;
import java.util.Scanner;

public class ListaNombres {
    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.print("Ingrese el nombre " + i + ": ");
            String nombre = sc.nextLine();
            nombres.add(nombre); 
        }

      
        System.out.println("\nLista de nombres ingresados:");
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}
