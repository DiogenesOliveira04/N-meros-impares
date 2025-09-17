/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numeros4;
import java.util.Scanner;
/**
 *
 * @author Plugify
 */
public class Numeros4 {

    public static void main(String[] args) {
    
        
        Scanner scanner = new Scanner(System.in);
        
        // Solicitamos ao usuário os valores inicial e final
        System.out.print("Informe o valor inicial: ");
        int inicio = scanner.nextInt();
        
        System.out.print("Informe o valor final: ");
        int fim = scanner.nextInt();
        
        System.out.println("Números ímpares entre " + inicio + " e " + fim + ":");
        
        // Percorremos todos os números do intervalo
        for (int numero = inicio; numero <= fim; numero++) {
            // Verificamos se o número é ímpar (resto da divisão por 2 é diferente de 0)
            if (numero % 2 != 0) {
                System.out.print(numero + " "); // Exibimos o número ímpar
            }
        }
        
        scanner.close();
    }
}
    

