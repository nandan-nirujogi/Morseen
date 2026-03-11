package com.morseen.app;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private enum Mode { MORSE_TO_TEXT, TEXT_TO_MORSE }
    private Mode currentMode = Mode.MORSE_TO_TEXT;

    private TextView tabMorseToText, tabTextToMorse;
    private EditText etInput;
    private View controlsLayout;
    private View btnDot, btnDash, btnClear, btnLetterSpace, btnWordSpace, btnTranslate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupListeners();
        updateUI();
    }

    private void initViews() {
        tabMorseToText = findViewById(R.id.tabMorseToText);
        tabTextToMorse = findViewById(R.id.tabTextToMorse);
        etInput = findViewById(R.id.etInput);
        controlsLayout = findViewById(R.id.controlsLayout);
        btnDot = findViewById(R.id.btnDot);
        btnDash = findViewById(R.id.btnDash);
        btnClear = findViewById(R.id.btnClear);
        btnLetterSpace = findViewById(R.id.btnLetterSpace);
        btnWordSpace = findViewById(R.id.btnWordSpace);
        btnTranslate = findViewById(R.id.btnTranslate);
    }

    private void setupListeners() {
        tabMorseToText.setOnClickListener(v -> {
            currentMode = Mode.MORSE_TO_TEXT;
            updateUI();
        });

        tabTextToMorse.setOnClickListener(v -> {
            currentMode = Mode.TEXT_TO_MORSE;
            updateUI();
        });

        btnDot.setOnClickListener(v -> appendToInput("."));
        btnDash.setOnClickListener(v -> appendToInput("-"));
        btnLetterSpace.setOnClickListener(v -> appendToInput(" "));
        btnWordSpace.setOnClickListener(v -> appendToInput("   "));
        
        btnClear.setOnClickListener(v -> {
            String text = etInput.getText().toString();
            if (!text.isEmpty()) {
                etInput.setText(text.substring(0, text.length() - 1));
                etInput.setSelection(etInput.getText().length());
            }
        });

        btnClear.setOnLongClickListener(v -> {
            etInput.setText("");
            return true;
        });

        btnTranslate.setOnClickListener(v -> performTranslation());
    }

    private void appendToInput(String str) {
        int start = Math.max(etInput.getSelectionStart(), 0);
        int end = Math.max(etInput.getSelectionEnd(), 0);
        etInput.getText().replace(Math.min(start, end), Math.max(start, end),
                str, 0, str.length());
    }

    private void updateUI() {
        if (currentMode == Mode.MORSE_TO_TEXT) {
            tabMorseToText.setBackgroundResource(R.drawable.tab_active_bg);
            tabMorseToText.setTextColor(ContextCompat.getColor(this, R.color.dark_primary_text));
            tabTextToMorse.setBackground(null);
            tabTextToMorse.setTextColor(ContextCompat.getColor(this, R.color.tab_inactive_text));
            
            etInput.setHint(R.string.hint_morse);
            etInput.setInputType(InputType.TYPE_NULL); // Prevent keyboard
            controlsLayout.setVisibility(View.VISIBLE);
            hideKeyboard();
        } else {
            tabTextToMorse.setBackgroundResource(R.drawable.tab_active_bg);
            tabTextToMorse.setTextColor(ContextCompat.getColor(this, R.color.dark_primary_text));
            tabMorseToText.setBackground(null);
            tabMorseToText.setTextColor(ContextCompat.getColor(this, R.color.tab_inactive_text));
            
            etInput.setHint(R.string.hint_text);
            etInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
            controlsLayout.setVisibility(View.GONE);
            showKeyboard();
        }
        etInput.setText(""); // Clear on switch
    }

    private void performTranslation() {
        String input = etInput.getText().toString();
        String result;
        if (currentMode == Mode.MORSE_TO_TEXT) {
            result = MorseConverter.toText(input);
        } else {
            result = MorseConverter.toMorse(input);
        }
        etInput.setText(result);
        etInput.setSelection(etInput.getText().length());
    }

    private void hideKeyboard() {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(etInput.getWindowToken(), 0);
    }

    private void showKeyboard() {
        etInput.requestFocus();
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        imm.showSoftInput(etInput, InputMethodManager.SHOW_IMPLICIT);
    }
}
