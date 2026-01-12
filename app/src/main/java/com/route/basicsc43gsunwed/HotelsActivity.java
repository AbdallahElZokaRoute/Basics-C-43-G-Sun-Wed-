package com.route.basicsc43gsunwed;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class HotelsActivity extends AppCompatActivity {
    TextView helloWorldText; // null
    ConstraintLayout constraintLayoutMain;

    // XML -> Markup Language   ->
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //   R     class
        //         generated Class that represents Resources
        //  Java -> XML
        setContentView(R.layout.activity_hotels);
//        constraintLayoutMain = findViewById(R.id.constraint_layout_main);
//        helloWorldText = new TextView(this); //
//        helloWorldText.setTextSize(32F);
//        helloWorldText.setText(" We are testing adding views Runtime");
//        constraintLayoutMain.addView(helloWorldText);
    }
}
