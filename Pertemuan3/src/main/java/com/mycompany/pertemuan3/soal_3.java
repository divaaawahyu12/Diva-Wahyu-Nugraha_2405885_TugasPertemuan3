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

public class soal_3 {
    
    // Soal 3: Hitung Lama Bekerja
    public static int hitungLamaBekerja(int jamMasuk, int jamKeluar) {
        int lamaBekerja;
        
        if (jamKeluar >= jamMasuk) {
            // Jam keluar masih di waktu yang sama atau lebih besar
            lamaBekerja = jamKeluar - jamMasuk;
        } else {
            // Jam keluar melewati tengah malam (contoh: masuk jam 11, keluar jam 3)
            lamaBekerja = (12 - jamMasuk) + jamKeluar;
        }
        
        return lamaBekerja;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- SOAL 3: Hitung Lama Bekerja ---");
        System.out.print("Masukkan jam masuk (1-12): ");
        int jamMasuk = input.nextInt();
        System.out.print("Masukkan jam keluar (1-12): ");
        int jamKeluar = input.nextInt();
        
        int lamaBekerja = hitungLamaBekerja(jamMasuk, jamKeluar);
        System.out.println("Lama Bekerja: " + lamaBekerja + " Jam");
        
        input.close();
    }
}

