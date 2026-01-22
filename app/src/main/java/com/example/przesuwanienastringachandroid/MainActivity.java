package com.example.przesuwanienastringachandroid;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button button;
    EditText editTextSlowo;
    TextView textViewWynik;
    Spinner spinner;

    Button buttonOblicz;
    TextView textViewAnagramWynik;
    EditText editTextSlowo1, getEditTextSlowo2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        spinner = findViewById(R.id.spinner);
        textViewWynik = findViewById(R.id.textView3);
        editTextSlowo = findViewById(R.id.editTextTextPersonName);

        buttonOblicz = findViewById(R.id.button2);
        textViewAnagramWynik = findViewById(R.id.textView4);
        editTextSlowo1 = findViewById(R.id.editTextTextPersonName2);
        getEditTextSlowo2 = findViewById(R.id.editTextTextPersonName3);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String slowo = editTextSlowo.getText().toString();
                int klucz = spinner.getSelectedItemPosition();
                textViewWynik.setText(szyfrujStringa(slowo, klucz));
            }
        });

        buttonOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String slowo1 = editTextSlowo1.getText().toString();
                String slowo2 = getEditTextSlowo2.getText().toString();
                String slowo = "";
                if(czyAnagram(slowo1, slowo2)){
                    slowo = "slowa to anagramy";
                }else {
                    slowo = "slowa nie sa anagramami";
                }
                textViewAnagramWynik.setText(slowo);
            }
        });


    }

    private String szyfrujStringa(String slowoDoZmiany, int klucz){
        String slowoPoZmianie = "";
        ArrayList<String> arrayListSlowo = new ArrayList<>();

        for(int i = 0; i < slowoDoZmiany.length(); i++) {
            arrayListSlowo.add(String.valueOf(slowoDoZmiany.charAt(i)));

        }
        for(int j = 0; j < arrayListSlowo.size(); j++){
                if(j + klucz >= arrayListSlowo.size()){
                    break;
                }
                String aktualnZnak = arrayListSlowo.get(j);
                String znakDoZmiany = arrayListSlowo.get(j + klucz);
                arrayListSlowo.set(j, String.valueOf(znakDoZmiany));
                arrayListSlowo.set(j + klucz, String.valueOf(aktualnZnak));
        }



        for(int i = 0; i < arrayListSlowo.size(); i++){
            slowoPoZmianie += arrayListSlowo.get(i);
        }


        return slowoPoZmianie;
    }

    private boolean czyAnagram(String slowo1,String slowo2){

        if (slowo1.length() != slowo2.length()){
            return false;
        }

        int[] licznik = new int[256];

        for(int i = 0; i < slowo1.length(); i++){
            licznik[slowo1.charAt(i)]++;
            licznik[slowo2.charAt(i)]--;
        }

        for (int i = 0;i < licznik.length; i++){
            if(licznik[i] != 0){
                return false;
            }
        }

        return true;

    }

}

