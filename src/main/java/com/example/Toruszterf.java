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

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Toruszterf {

    static final Locale HU = Locale.forLanguageTag("hu");

    static final boolean COLOR = System.getenv("NO_COLOR") == null;
    static final String RESET = "\u001b[0m", BOLD = "\u001b[1m", DIM = "\u001b[2m",
            CYAN = "\u001b[36m", GREEN = "\u001b[32m", YELLOW = "\u001b[33m", RED = "\u001b[31m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(paint(BOLD + CYAN, "Tórusz térfogata"));
        System.out.println(paint(DIM, "A program egy tórusz térfogatát számítja ki."));

        while (true) {
            System.out.println();
            box(CYAN, "Menü", List.of("1  Számítás", "2  Névjegy", "0  Kilépés"));
            System.out.print(paint(YELLOW, "Választás: "));
            switch (sc.nextLine().trim()) {
                case "1" -> szamitas(sc);
                case "2" -> nevjegy();
                case "0", "q" -> { return; }
                default -> System.out.println(paint(RED, "Nincs ilyen menüpont."));
            }
        }
    }

    static void szamitas(Scanner sc) {
        double r = pozitivSzam(sc, "Generáló kör sugara (r): ");
        double R = pozitivSzam(sc, "Forgástengely és középpont távolsága (R): ");
        double V = 2 * Math.PI * Math.PI * R * r * r;

        box(GREEN, "Eredmény", List.of(
                String.format(HU, "r = %s", num(r)),
                String.format(HU, "R = %s", num(R)),
                "",
                String.format(HU, "V = %s egység³", num(V))));
    }

    static void nevjegy() {
        box(CYAN, "Névjegy", List.of(
                "Készítette: Kazi Máté Benjámin",
                "Csoport: Szoft II-E",
                "Dátum: 2026-12-17",
                "GitHub: github.com/kadraen"));
    }

    static double pozitivSzam(Scanner sc, String kerdes) {
        while (true) {
            System.out.print(paint(YELLOW, kerdes));
            String be = sc.nextLine().trim().replace(',', '.');
            try {
                double v = Double.parseDouble(be);
                if (Double.isFinite(v) && v > 0) {
                    return v;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println(paint(RED, "Csak pozitív szám lehet."));
        }
    }

    static String num(double x) {
        return String.format(HU, "%.4f", x);
    }

    static void box(String szin, String cim, List<String> sorok) {
        int w = cim.length();
        for (String s : sorok) {
            w = Math.max(w, s.length());
        }
        String vonal = "─".repeat(w + 2);
        System.out.println(paint(szin, "╭" + vonal + "╮"));
        System.out.println(paint(szin, "│ ") + paint(BOLD, pad(cim, w)) + paint(szin, " │"));
        System.out.println(paint(szin, "├" + vonal + "┤"));
        for (String s : sorok) {
            System.out.println(paint(szin, "│ ") + pad(s, w) + paint(szin, " │"));
        }
        System.out.println(paint(szin, "╰" + vonal + "╯"));
    }

    static String pad(String s, int w) {
        return s + " ".repeat(Math.max(0, w - s.length()));
    }

    static String paint(String kod, String s) {
        return COLOR ? kod + s + RESET : s;
    }
}
