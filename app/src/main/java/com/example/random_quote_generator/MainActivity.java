package com.example.random_quote_generator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    TextView txtQuote, txtAuthor;
    Button btnQuote;

    String[] quotes = {
            "Believe in yourself.",
            "Success comes from hard work.",
            "Never give up.",
            "Dream big and work hard.",
            "Stay positive."
    };

    String[] authors = {
            "- Anonymous",
            "- A.P.J. Abdul Kalam",
            "- Winston Churchill",
            "- Unknown",
            "- Confucius"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtQuote = findViewById(R.id.txtQuote);
        txtAuthor = findViewById(R.id.txtAuthor);
        btnQuote = findViewById(R.id.btnQuote);

        btnQuote.setOnClickListener(view -> {
            Random random = new Random();
            int index = random.nextInt(quotes.length);

            txtQuote.setText(quotes[index]);
            txtAuthor.setText(authors[index]);
        });
    }
}