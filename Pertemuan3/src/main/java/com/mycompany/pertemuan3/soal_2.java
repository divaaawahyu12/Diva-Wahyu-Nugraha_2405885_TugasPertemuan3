/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pertemuan3;

/**
 *
 * @author dipag
 */
import java.util.Scanner;

public class soal_2 {
    
    // Soal 2: Cek Apakah Membentuk Kubus
    public static String cekKubus(int sisi1, int sisi2, int sisi3) {
        if (sisi1 == sisi2 && sisi2 == sisi3) {
            return "Termasuk Kubus";
        } else {
            return "Bukan Kubus";
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- SOAL 2: Cek Apakah Membentuk Kubus ---");
        System.out.print("Masukkan sisi 1: ");
        int sisi1 = input.nextInt();
        System.out.print("Masukkan sisi 2: ");
        int sisi2 = input.nextInt();
        System.out.print("Masukkan sisi 3: ");
        int sisi3 = input.nextInt();
        
        String hasil = cekKubus(sisi1, sisi2, sisi3);
        System.out.println("Hasil: " + hasil);
        
        input.close();
    }
}

