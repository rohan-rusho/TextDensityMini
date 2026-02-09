package com.canvadesign.designapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextWords, editTextSentences;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTextDensityMiniResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextWords = findViewById(R.id.editTextWords);
        editTextSentences = findViewById(R.id.editTextSentences);
        btnCalculate = findViewById(R.id.btnCalculateTextDensityMini);
        btnCopy = findViewById(R.id.btnCopyTextDensityMini);
        btnShare = findViewById(R.id.btnShareTextDensityMini);
        btnReset = findViewById(R.id.btnResetTextDensityMini);
        resultCard = findViewById(R.id.resultCardTextDensityMini);
        textTextDensityMiniResult = findViewById(R.id.textTextDensityMiniResult);

        resultCard.setVisibility(View.VISIBLE);
        textTextDensityMiniResult.setText("Words per sentence will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTextDensityMini();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateTextDensityMini() {
        String wordsStr = editTextWords.getText().toString().trim();
        String sentencesStr = editTextSentences.getText().toString().trim();

        if (wordsStr.isEmpty() || sentencesStr.isEmpty()) {
            Toast.makeText(this, "Enter words and sentences.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int words = Integer.parseInt(wordsStr);
            int sentences = Integer.parseInt(sentencesStr);

            if (words <= 0 || sentences <= 0) {
                resultText = "Words and sentences must be greater than zero.";
            } else {
                double wps = (double) words / sentences;
                resultText = "Words per Sentence: " + String.format("%.2f", wps);
            }
            textTextDensityMiniResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textTextDensityMiniResult.setText("Words per sentence will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TextDensityMini Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextWords.setText("");
        editTextSentences.setText("");
        resultText = "";
        textTextDensityMiniResult.setText("Words per sentence will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}