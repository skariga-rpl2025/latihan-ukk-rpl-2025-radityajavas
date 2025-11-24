/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProgramPendaftaranGYM;

import java.util.Scanner;

/**
 *
 * @author Lapiz
 */
public class PendaftaranGYM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah = 0;
        String lagi;

        do {
            System.out.print("Masukkan nama anggota: ");
            String nama = input.nextLine();
            jumlah++;

            System.out.print("apakah ada yang mau daftar anggota lagi? [ya/tidak]: ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("ya"));

        System.out.println("\nTotal anggota yang terdaftar hari ini: " + jumlah);
    }
}
