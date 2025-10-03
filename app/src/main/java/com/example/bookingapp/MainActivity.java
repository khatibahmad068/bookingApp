package com.example.bookingapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    }
}

public class Booking{
    private string place;
    private string time;
    private string payment;

    // Empty constructor required by Firestore
    public Booking() {}

    public Booking(String place,String time,String payment){
        this.place = place;
        this.time = time;
        this.payment = payment;
    }
    //Getters

    public string getPlace() {
        return place;
    }

    public string getTime() {
        return time;
    }

    public string getPayment() {
        return payment;
    }
}