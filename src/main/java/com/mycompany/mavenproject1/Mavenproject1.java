/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

/**
 *
 * @author ferch
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        // Generar dos números aleatorios entre 1 y 100
        int numero1 = (int) (Math.random() * 100) + 1;
        int numero2 = (int) (Math.random() * 100) + 1;

        // Calcular la suma
        int suma = numero1 + numero2;

        // Mostrar resultados
        System.out.println("Número 1: " + numero1);
        System.out.println("Número 2: " + numero2);
        System.out.println("La suma es: " + suma);
       }
}
