/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VotingKetuaOSIS;

import java.util.Scanner;

/**
 *
 * @author Lapiz
 */
public class ProgramVoting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int suaraA = 0;
        int suaraB = 0;
        String pilih;
        
        System.out.println("======PROGRAM VOTING KETUA OSIS=====");
        
        while(true) {
            System.out.println("masukkan pilihan ketua osis anda (A/B) ");
            pilih = input.nextLine();
            
            if(pilih.equalsIgnoreCase("selesai")) {
                break;
            }
            
            if(pilih.equalsIgnoreCase("A")) {
                suaraA++;
            }else if (pilih.equalsIgnoreCase("B")) {
                suaraB++;
            }else {
                System.out.println("pilihan tidak valid");
                
            }
        }
        
        System.out.println("\n===HASIL AKHIR===");
        System.out.println("total suaraA : " + suaraA);
        System.out.println("total suaraB : " + suaraB);
    }
}
