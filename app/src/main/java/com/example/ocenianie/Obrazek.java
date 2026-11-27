package com.example.ocenianie;

import java.util.ArrayList;

public class Obrazek {
    private int zdjecie;
    ArrayList<Integer> oceny =new ArrayList<>();
    String opis;

    public Obrazek(int zdjecie) {
        this.zdjecie = zdjecie;

    }

    public Obrazek(int zdjecie, String opis) {
        this.zdjecie = zdjecie;
        this.opis = opis;
    }

    public Obrazek(String opis) {

        this.opis = opis;
    }
    public int getZdjecie() {
        return zdjecie;
    }
}
