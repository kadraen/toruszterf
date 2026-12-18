/*
* File: Toruszterf.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-17
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Toruszterf {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Tórusz térfogata");
        System.out.println("A program egy tórusz térfogatát számítja ki.");

        while (true) {
            System.out.println();
            System.out.println("1  Számítás");
            System.out.println("2  Névjegy");
            System.out.println("0  Kilépés");
            System.out.print("Választás: ");
            switch (sc.nextLine().trim()) {
                case "1" -> szamitas(sc);
                case "2" -> nevjegy();
                case "0", "q" -> { return; }
                default -> System.out.println("Nincs ilyen menüpont.");
            }
        }
    }

    static void szamitas(Scanner sc) {
        System.out.print("Generáló kör sugara (r): ");
        double r = Double.parseDouble(sc.nextLine().replace(',', '.'));
        System.out.print("Forgástengely és középpont távolsága (R): ");
        double R = Double.parseDouble(sc.nextLine().replace(',', '.'));

        double V = 2 * Math.PI * Math.PI * R * r * r;
        System.out.println("Térfogat: " + V);
    }

    static void nevjegy() {
        System.out.println("Készítette: Kazi Máté Benjámin");
        System.out.println("Csoport: Szoft II-E");
        System.out.println("Dátum: 2026-12-17");
        System.out.println("GitHub: github.com/kadraen");
    }
}
