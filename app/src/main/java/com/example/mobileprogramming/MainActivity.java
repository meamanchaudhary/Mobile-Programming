package com.example.mobileprogramming;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout;
import android.widget.ToggleButton;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {
//    private int counter = 0;
//    private TextView tvCounter;

//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.counterbutton);
//
//        tvCounter = findViewById(R.id.tvCounter);
//        Button btnPlus = findViewById(R.id.btnPlus);
//        Button btnMinus = findViewById(R.id.btnMinus);
//
//        btnPlus.setOnClickListener(v -> {
//            counter++;
//            updateCounter();
//        });
//
//        btnMinus.setOnClickListener(v -> {
//            counter--;
//            updateCounter();
//        });
//    }

//    private void updateCounter() {
//        tvCounter.setText(String.valueOf(counter));
//
//        if (counter < 0) {
//            tvCounter.setTextColor(Color.RED);
//        } else if (counter == 0) {
//            tvCounter.setTextColor(Color.BLACK);
//        } else {
//            tvCounter.setTextColor(Color.GREEN);
//        }
//    }

//    EditText marksInput;
//    Button checkBtn;

    //EditText textV;
    Button btnCheck,bw;
    LinearLayout mainLayout;
    ToggleButton toggleButton;
    TextView textView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        mainLayout = findViewById(R.id.mainLayout);

        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new MessageFragment()).commit();


//        toggleButton = findViewById(R.id.togglebutton);
//        mainLayout = findViewById(R.id.mainLayout);
//        textView = findViewById(R.id.textView);
//        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
//            if(isChecked){
//                mainLayout.setBackgroundColor(getResources().getColor(android.R.color.black));
//                textView.setTextColor(getResources().getColor(android.R.color.white));
//            }
//            else {
//                mainLayout.setBackgroundColor(getResources().getColor(android.R.color.white));
//                textView.setTextColor(getResources().getColor(android.R.color.black));
//            }
//        });
    }

        //bw = findViewById(R.id.bw);


//        checkBtn = findViewById(R.id.marksbutton);
//        marksInput = findViewById(R.id.marksinputbtn);
//
//        checkBtn.setOnClickListener(v -> {
//            String input = marksInput.getText().toString().trim();
//
//            if (input.isEmpty()) {
//                Toast.makeText(MainActivity.this, "Please enter marks", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            int marks = Integer.parseInt(input);
//
//            if (marks < 40) {
//                Toast.makeText(MainActivity.this, "You Failed ❌", Toast.LENGTH_SHORT).show();
//            } else if (marks < 80) {
//                Toast.makeText(MainActivity.this, "You Passed ✔", Toast.LENGTH_SHORT).show();
//            } else {
//                Toast.makeText(MainActivity.this, "Distinction ⭐", Toast.LENGTH_SHORT).show();
//            }
//        });

//        bw.setOnClickListener(v -> {
//            mainLayout.setBackgroundColor(Color.BLACK);
//
//        });
//        textV = findViewById(R.id.txtMarks);
//        btnCheck = findViewById(R.id.btnCheck);
//        btnCheck.setTextColor(Color.WHITE);
//        textV.setTextColor(Color.WHITE);
//
//        btnCheck.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String s = textV.getText().toString().trim();
//
//                if (s.isEmpty()) {
//                    Toast.makeText(MainActivity.this, "Please enter a score", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//                int score = Integer.parseInt(s);
//                Intent i;
//
//                if (score < 40) {
//                    i = new Intent(MainActivity.this, FailActivity.class);
//                    i.putExtra("status", "Fail");
//                } else if (score < 80) {
//                    i = new Intent(MainActivity.this, FailActivity.class);
//                    i.putExtra("status", "Pass");
//                } else {
//                    i = new Intent(MainActivity.this, DistinctionActivity.class);
//                    i.putExtra("status", "Distinction");
//                }
//
//
//
//
//                startActivity(i);



    }



// 🔥





    // step1: Use Toggle , LinearLayougt , and TextView in layout and class  file
   // step 2: Use setOnCheckedchange listner on toggle and pass (buteton, is checked)
  //step 3 : if ischecked is true then chsnge the color to black/ dark
 // step4; if ischecked  is false then change  the the color to lighgt / white


