package com.example.ocenianie;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RatingBar ratingBar1, ratingBar2;
    EditText editTextOpis;
    Button buttonDalej, buttonWstecz, buttonZapisz;
    Obrazek obrazek1 = new Obrazek(R.drawable.images4);
    Obrazek obrazek2 = new Obrazek(R.drawable.images5);
    Obrazek obrazek3 = new Obrazek(R.drawable.images6);
    ImageView imageView;
    int numer =1;
    ArrayList<Obrazek> arrayListObrazki;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ratingBar1 = findViewById(R.id.ratingBar);
        ratingBar2 = findViewById(R.id.ratingBar2);
        editTextOpis = findViewById(R.id.editTextText);
        buttonDalej = findViewById(R.id.button2);
        buttonWstecz = findViewById(R.id.button);
        buttonZapisz = findViewById(R.id.button3);
        imageView = findViewById(R.id.imageView);
        arrayListObrazki = new ArrayList<>();
        arrayListObrazki.add(new Obrazek(R.drawable.images4,"ladny"));
        arrayListObrazki.add(new Obrazek(R.drawable.images5,"ladny"));
        arrayListObrazki.add(new Obrazek(R.drawable.images6,"ladny"));


        buttonDalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        numer = numer + 1;

                        if(numer <= 0){
                            numer = arrayListObrazki.size()+1;
                        }
                        imageView.setImageResource(arrayListObrazki.get(numer).getZdjecie());
                    }

                    });
        buttonWstecz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        numer = numer - 1;
                        if(numer < 0){
                            numer = arrayListObrazki.size()-1;
                        }
                        imageView.setImageResource(arrayListObrazki.get(numer).getZdjecie());

                    }
                    });
        buttonZapisz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String opis = editTextOpis.getText().toString();
                        Integer ocena = ratingBar1.getNumStars();

                    }
                }
        );


    }
}