package com.example.android.harp;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView T;
    EditText in;
    public final static String MESSAGE_KEY = "M";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if(InitApplication.getInstance().isNightModeEnabled()) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        setContentView(R.layout.activity_main);
        T = findViewById(R.id.outputView);
        in = findViewById(R.id.inputView);
    }


    public void showOverview(View view){
        finish();
    }

    private String inpuFunc() {
        String N = String.valueOf(in.getText());
        return N;
    }

    public void pastFunc(View view) {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null || !clipboard.hasPrimaryClip()) {
            Toast.makeText(this, R.string.clipboard_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        ClipData pasteData = clipboard.getPrimaryClip();
        if (pasteData == null || pasteData.getItemCount() == 0) {
            Toast.makeText(this, R.string.clipboard_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        CharSequence clipText = pasteData.getItemAt(0).getText();
        if (clipText == null || clipText.toString().trim().isEmpty()) {
            Toast.makeText(this, R.string.clipboard_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        in.setText(clipText.toString());
    }

    public void goFunc(View view) {
        String converted = SargamConverter.convert(inpuFunc());
        if (converted.isEmpty()) {
            Toast.makeText(this, R.string.empty_input, Toast.LENGTH_SHORT).show();
            return;
        }
        T.setText(converted);
        Intent intent = new Intent(view.getContext(), HarpActivity.class);
        intent.putExtra(MESSAGE_KEY, converted);
        startActivity(intent);
    }

}

