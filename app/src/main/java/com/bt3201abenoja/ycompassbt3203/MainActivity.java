package com.bt3201abenoja.ycompassbt3203;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button clear, calculate;
    EditText prelimsGradeInput, midtermsGradeInput, prefinalsGradeInput, finalsGradeInput;
    TextView totalText;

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

        clear = findViewById(R.id.clearBtn);
        calculate = findViewById(R.id.calculateBtn);
        prelimsGradeInput = findViewById(R.id.prelimsGrade);
        midtermsGradeInput = findViewById(R.id.midtermsGrade);
        prefinalsGradeInput = findViewById(R.id.prefinalsGrade);
        finalsGradeInput = findViewById(R.id.finalsGrade);
        totalText = findViewById(R.id.total);


        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double prelimsGrade = Double.parseDouble(prelimsGradeInput.getText().toString());
                double midtermsGrade = Double.parseDouble(midtermsGradeInput.getText().toString());
                double prefinalsGrade = Double.parseDouble(prefinalsGradeInput.getText().toString());
                double finalsGrade = Double.parseDouble(finalsGradeInput.getText().toString());

                double total = (prelimsGrade + midtermsGrade + prefinalsGrade + finalsGrade + finalsGrade) / 5;
                String result = total + "";
                totalText.setText(result);
            }
        });

        clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prelimsGradeInput.setText("");
                midtermsGradeInput.setText("");
                prefinalsGradeInput.setText("");
                finalsGradeInput.setText("");
                totalText.setText("0.00");
            }
        });
    }

}