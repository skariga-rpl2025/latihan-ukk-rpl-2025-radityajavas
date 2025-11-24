/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kalkulator;

import java.util.Scanner;

/**
 *
 * @author Lapiz
 */
public class KalkulatorSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=====Kalkulator Sederhana=====");
        System.out.println("1. Penjumlahan");
        System.out.println("2. pengurangan");
        System.out.println("3. perkalian");
        System.out.println("4. perkalian");
        System.out.println(" pilih operasi yang ingin digunakan (pilih 1-4) : ");
        int pilih = input.nextInt();
        
        System.out.println("masukkan angka pertama : ");
        double a1 = input.nextDouble();
        
        System.out.println("Masukkan angka kedua : ");
        double a2 = input.nextDouble();
        
        double hasil;
        
        switch (pilih) {
            case 1:
                hasil = a1 + a2;
                break;
            
            case 2:
                hasil = a1 - a2;
                break;
                
            case 3:
                hasil = a1 * a2;
                break;
                
            case 4:
                hasil = a1 / a2;
                break;
                
            default :
                System.out.println("Pilihan tidak valid");
                return;
        }
        
        System.out.println("hasil = " + hasil);
    }
}
