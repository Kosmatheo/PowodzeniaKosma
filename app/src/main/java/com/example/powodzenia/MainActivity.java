package com.example.powodzenia;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Random random = new Random();
    private int licznik = 0;
    private ArrayList<Pytania> Lista = new ArrayList<>();
    private TextView textView;
    private Button Takbutton;
    private Button Niebutton;
    private Button Nastepne;
    private Button Podpowiedz;
    private ImageView obraz;
    private int aktualnePytanie = 0;
    private int iloscDobrze = 0;
    private Button reset;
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
        textView = findViewById(R.id.pytanie);
        Takbutton = findViewById(R.id.tak);
        Niebutton = findViewById(R.id.nie);
        Nastepne = findViewById(R.id.nast);
        obraz = findViewById(R.id.Obraz);
        Podpowiedz = findViewById(R.id.podpowiedz);
        reset = findViewById(R.id.reset);
        Lista.add(new Pytania(
                "Czy ten człowiek zabił 80% ludności?" ,
                R.drawable.eren ,
                true ,
                "Udało mu się aktywować Dudnienie"
        ));
        Lista.add(new Pytania(
                "Czy to jest mężczyzna?" ,
                R.drawable.yeelena ,
                false ,
                "Odpowiedź nie jest taka oczywista jakby się wydawała"
        ));
        Lista.add(new Pytania(
                "Czy on próbował popełnić samobujstwo" ,
                R.drawable.reiner ,
                true ,
                "Był żołnieżem"
        ));
        Lista.add(new Pytania(
                "Czy ona kogoś zabiła" ,
                R.drawable.gabi ,
                true ,
                "Była wiernym żołnieżem"
        ));

        Takbutton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {sprawdzOdpowiedz(true , aktualnePytanie);}
                }
        );
        Niebutton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        sprawdzOdpowiedz(false , aktualnePytanie);
                    }
                }
        );
        Nastepne.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        aktualnePytanie++;
                        Nastepnepytanie(aktualnePytanie);
                    }
                }
        );
        reset.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        aktualnePytanie = 0;
                        obraz.setVisibility(View.VISIBLE);
                        Takbutton.setVisibility(View.VISIBLE);
                        Niebutton.setVisibility(View.VISIBLE);
                        Podpowiedz.setVisibility(View.VISIBLE);
                        Nastepne.setVisibility(View.VISIBLE);
                        reset.setVisibility(View.INVISIBLE);
                        iloscDobrze = 0;
                        Nastepnepytanie(aktualnePytanie);
                    }
                }
        );
        Podpowiedz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(licznik % 2 == 0) {
                            obraz.setVisibility(View.INVISIBLE);
                            textView.setText(Lista.get(aktualnePytanie).getPodpowiedz());
                            Takbutton.setVisibility(View.INVISIBLE);
                            Niebutton.setVisibility(View.INVISIBLE);
                            Podpowiedz.setVisibility(View.VISIBLE);
                            Nastepne.setVisibility(View.INVISIBLE);
                            reset.setVisibility(View.INVISIBLE);
                            licznik++;
                        }
                        else {
                            Nastepnepytanie(aktualnePytanie);
                            obraz.setVisibility(View.VISIBLE);
                            Takbutton.setVisibility(View.VISIBLE);
                            Niebutton.setVisibility(View.VISIBLE);
                            Podpowiedz.setVisibility(View.VISIBLE);
                            Nastepne.setVisibility(View.VISIBLE);
                            reset.setVisibility(View.INVISIBLE);
                            licznik++;
                        }
                    }
                }
        );
    }

    public void sprawdzOdpowiedz(boolean odpowiedz , int aktualnePytanie){
        if(Lista.get(aktualnePytanie).isOdpowiedz() == odpowiedz){
            Lista.get(aktualnePytanie).setCzyDobrze(true);
            Toast.makeText(this, "Dobra odpowiedź.", Toast.LENGTH_SHORT).show();
        }
        else {
            Lista.get(aktualnePytanie).setCzyDobrze(false);
            Toast.makeText(this, "Źła odpowiedź.", Toast.LENGTH_SHORT).show();
        }
    }
    public void Nastepnepytanie(int aktualnePytanie){
        if(aktualnePytanie == Lista.size()){
            for(Pytania x: Lista){
                if(x.isCzyDobrze()){
                    iloscDobrze++;
                }
            }
            obraz.setVisibility(View.INVISIBLE);
            textView.setText(iloscDobrze+" / "+Lista.size()+" Dobrze");
            Takbutton.setVisibility(View.INVISIBLE);
            Niebutton.setVisibility(View.INVISIBLE);
            Podpowiedz.setVisibility(View.INVISIBLE);
            Nastepne.setVisibility(View.INVISIBLE);
            reset.setVisibility(View.VISIBLE);
        }
        else {
            textView.setText(Lista.get(aktualnePytanie).getPytanie());
            obraz.setImageResource(Lista.get(aktualnePytanie).getIdObrazka());
        }
    }
}