package com.example.szyfrcezaraikwadratem;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private RadioButton radioButtonSzyfrCezara;
    private RadioButton radioButtonSzyfrKwadratem;
    private EditText editTextKlucz;
    private EditText editTextTekstDoSzyfrowania;
    private Button buttonSzyfruj;
    private TextView textViewWynik;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioButtonSzyfrCezara = findViewById(R.id.radioButtonSzyfrCezara);
        radioButtonSzyfrKwadratem = findViewById(R.id.radioButtonSzyfrKwadratem);
        editTextKlucz = findViewById(R.id.editTextKlucz);
        editTextTekstDoSzyfrowania = findViewById(R.id.editTextTekstDoSzyfrowania);
        buttonSzyfruj = findViewById(R.id.buttonSzyfruj);
        textViewWynik = findViewById(R.id.textViewWynik);

        buttonSzyfruj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(radioButtonSzyfrCezara.isChecked()){
                textViewWynik.setText(szyfrCezara(Integer.parseInt(editTextKlucz.getText().toString()),editTextTekstDoSzyfrowania.getText().toString())+"");
                }else if(radioButtonSzyfrKwadratem.isChecked()){
                textViewWynik.setText(szyfrujKwadratem(editTextTekstDoSzyfrowania.getText().toString()));
                }
            }
        });

    }
    public static String szyfrCezara(int klucz, String tekstDoZaszyfrowania){
        String tekstZaszyfrowany = "";
        String alfabetPrzesuniety;
        String alfabetJawny = "abcdefghijklmnopqrstuvwxyz";
        klucz = klucz % 26;
        if(klucz > 0){
            alfabetPrzesuniety = alfabetJawny.substring(klucz) + alfabetJawny.substring(0,klucz);
        }else{
            klucz = -klucz;
            alfabetPrzesuniety = alfabetJawny.substring(alfabetJawny.length() - klucz) + alfabetJawny.substring(0,alfabetJawny.length() - klucz);
        }
        for (int i = 0; i < tekstDoZaszyfrowania.length(); i++) {
            char litera = tekstDoZaszyfrowania.charAt(i);
            if(litera==' '){
                tekstZaszyfrowany += " ";
            }else{
                int indeks = alfabetJawny.indexOf(litera);
                char literaPrzesunieta = alfabetPrzesuniety.charAt(indeks);
                tekstZaszyfrowany += literaPrzesunieta;
            }
        }
        return tekstZaszyfrowany;
    }
    public static String szyfrujKwadratem(String slowoDoZaszyfrowania){
        if(slowoDoZaszyfrowania.length()==0){
            return "";
        }
        String zaszyfrowaneSlowo = "";
        int bok = 1;
        while(bok*bok < slowoDoZaszyfrowania.length()){
            bok++;
        }
        while(slowoDoZaszyfrowania.length() < bok * bok){
            slowoDoZaszyfrowania += "_";
        }
        for (int i = 0; i < bok; i++) {
            for (int j = i; j < slowoDoZaszyfrowania.length(); j = j + bok) {
                zaszyfrowaneSlowo += slowoDoZaszyfrowania.charAt(j);
            }
        }
        return zaszyfrowaneSlowo;
    }

}