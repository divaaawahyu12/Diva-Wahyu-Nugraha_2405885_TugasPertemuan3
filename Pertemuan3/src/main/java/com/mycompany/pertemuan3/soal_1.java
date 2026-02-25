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

public class soal_1 {
    
    // Soal 1: Cek Pola Konsonan-Vokal-Konsonan
    public static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    
    public static boolean isConsonant(char c) {
        return (c >= 'a' && c <= 'z') && !isVowel(c);
    }
    
    public static boolean cekPolaCVC(char c1, char c2, char c3) {
        // CVC = Consonant-Vowel-Consonant
        if (isConsonant(c1) && isVowel(c2) && isConsonant(c3)) {
            return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- SOAL 1: Cek Pola Konsonan-Vokal-Konsonan ---");
        System.out.print("Masukkan 3 karakter kecil (tanpa spasi): ");
        String kata = input.nextLine();
        
        if (kata.length() == 3) {
            char c1 = kata.charAt(0);
            char c2 = kata.charAt(1);
            char c3 = kata.charAt(2);
            
            if (cekPolaCVC(c1, c2, c3)) {
                System.out.println("Hasil: \"" + kata + "\" memiliki pola Konsonan-Vokal-Konsonan");
            } else {
                System.out.println("Hasil: \"" + kata + "\" TIDAK memiliki pola Konsonan-Vokal-Konsonan");
            }
        } else {
            System.out.println("Input harus tepat 3 karakter!");
        }
        
        input.close();
    }
}
