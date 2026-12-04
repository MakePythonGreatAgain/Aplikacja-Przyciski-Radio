package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button DalejButton;
    TextView textViewPytanie;
    RadioGroup Radiogrupa;

    RadioButton radio1, radio2, radio3, radio4;
    ArrayList<Pytanie> pytania = new ArrayList<>();

    int aktualnePytanie = 0;
    RadioButton[] radioButtons;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DalejButton = findViewById(R.id.DalejButton);
        textViewPytanie = findViewById(R.id.TextViewPytanie);
        Radiogrupa = findViewById(R.id.RadioGrupa);
        radio1 = findViewById(R.id.radio1);
        radio2 = findViewById(R.id.radio2);
        radio3 = findViewById(R.id.radio3);
        radio4 = findViewById(R.id.radio4);
        radioButtons = new RadioButton[]{
                radio1, radio2, radio3, radio4
        };

        pytania = new ArrayList<>();
        pytania.add(
                new Pytanie("Jaki Głos ma Koker? ", "Winston Churchill", "Willem Dafoe", "Korwin Mikke", "Frank Sinatra", 0)
        );
        pytania.add(
                new Pytanie("Co powiedział Roszak o 09:14:04 CET 02.12.2026 w położeniu 50.449476920309436, 18.86110776630383? ", "Nie wierzyłeś mi?", "Ding Ding Ding", "To Dewey z Rodziny Ulmów", "Poopy por", 1)
        );
        pytania.add(
                new Pytanie("Kto jest najlepszym folkiem? ", "Senka", "Kot Roszaka", "Aleksandra", "Koker", 3)
        );

        wypelnijWidokOdpowiedzi(0);
        DalejButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        sprawdzOdpowiedz();
                        if (aktualnePytanie == pytania.size() - 1) {
                            return;

                        }
                        aktualnePytanie++;
                        wypelnijWidokOdpowiedzi(aktualnePytanie);
                        Radiogrupa.clearCheck();
//                            for (int i = 0; i < radioButtons.length; i++){
//                                if(radioButtons[i].isChecked())
//                                {
//                                    pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(i);
//                                    Toast.makeText(MainActivity.this,
//                                            "udzielono odpowiedzi: " + pytania.get(aktualnePytanie).getOdpowiedzi()[i],
//                                    Toast.LENGTH_SHORT).show();
//                                }
//                            }
                        //zaznaczOdpowiedz();

                    }
                }

        );

    }
    private int policzPunkty()
    {
        int punkty = 0;
        for(Pytanie pytanie : pytania)
        {
            if(pytanie.getIndeksPoprawnejOdpowiedzi() == pytanie.getIndeksUdzielonejOdpowiedzi())
            {
                punkty++;
            }
        }
        return punkty;
    }

    private void sprawdzOdpowiedz() {
        for (int i = 0; i < radioButtons.length; i++) {
            if (radioButtons[i].isChecked()) {
                pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(i);
                Toast.makeText(MainActivity.this,
                        "udzielono odpowiedzi: " + pytania.get(aktualnePytanie).getOdpowiedzi()[i],
                        Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void sprawdzOdpowiedz2()
    {
        int wybor = Radiogrupa.getCheckedRadioButtonId();
        if(wybor == R.id.radio1)
        {
            pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(0);
        }
        else if(wybor == R.id.radio2)
        {
            pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(1);
        }
        else if(wybor == R.id.radio3)
        {
            pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(2);
        }
        else if(wybor == R.id.radio4)
        {
            pytania.get(aktualnePytanie).setIndeksUdzielonejOdpowiedzi(3);
        }
    }


    private void wypelnijWidokOdpowiedzi(int ktorePytanie) {
        Pytanie pytanie = pytania.get(ktorePytanie);
        textViewPytanie.setText(pytanie.getTresc());
        radio1.setText(pytanie.getOdpowiedzi()[0]);
        radio2.setText(pytanie.getOdpowiedzi()[1]);
        radio3.setText(pytanie.getOdpowiedzi()[2]);
        radio4.setText(pytanie.getOdpowiedzi()[3]);
    }


}