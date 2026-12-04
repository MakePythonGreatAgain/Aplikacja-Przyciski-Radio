package com.example.myapplication;

import java.util.ArrayList;

public class Pytanie
{
    private String tresc;
    private String[] odpowiedzi;

    private int indeksPoprawnejOdpowiedzi; //odp a to indeks 0;

    private int indeksUdzielonejOdpowiedzi;

    //Konstruktor tresc i indeksODP
    public Pytanie(String tresc, String odpa, String odpb,String odpc , String odpd , int indeksPoprawnejOdpowiedzi) {
        this.tresc = tresc;
        odpowiedzi = new String[]{
                odpa, odpb, odpc, odpd

        };
        indeksUdzielonejOdpowiedzi = -1;
        this.indeksPoprawnejOdpowiedzi = indeksPoprawnejOdpowiedzi;
    }

    //Gettery(wszystko) , Settery (Udzielona ODP)

    public String getTresc() {
        return tresc;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public int getIndeksPoprawnejOdpowiedzi() {
        return indeksPoprawnejOdpowiedzi;
    }

    public int getIndeksUdzielonejOdpowiedzi() {
        return indeksUdzielonejOdpowiedzi;
    }

    public void setIndeksUdzielonejOdpowiedzi(int indeksUdzielonejOdpowiedzi) {
        this.indeksUdzielonejOdpowiedzi = indeksUdzielonejOdpowiedzi;
    }
}
