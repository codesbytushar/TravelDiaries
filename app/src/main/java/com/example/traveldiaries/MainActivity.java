package com.example.traveldiaries;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.traveldiaries.model.Trip;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView tripsRecyclerView;
    FloatingActionButton addTripFab;

    // Temporary list (later you can store in Room / Firebase)
    ArrayList<Trip> tripList;
    TripAdapter tripAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        tripsRecyclerView = findViewById(R.id.tripsRecyclerView);
        addTripFab = findViewById(R.id.addTripFab);

        // Initialize data list
        tripList = new ArrayList<>();

        // RecyclerView setup (2-column grid)
        tripsRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        tripAdapter = new TripAdapter(this, tripList);
        tripsRecyclerView.setAdapter(tripAdapter);

        // Floating button click → open AddTripActivity
        addTripFab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTripActivity.class);
            startActivity(intent);
        });
    }
}
