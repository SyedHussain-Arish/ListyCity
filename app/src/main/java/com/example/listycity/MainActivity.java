package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityListView;
    ArrayList<String> cityList;
    ArrayAdapter<String> cityAdapter;

    EditText cityInput;
    Button addCityButton;
    Button deleteCityButton;

    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityListView = findViewById(R.id.cityListView);
        cityInput = findViewById(R.id.cityInput);
        addCityButton = findViewById(R.id.addCityButton);
        deleteCityButton = findViewById(R.id.deleteCityButton);

        cityList = new ArrayList<>();
        cityList.add("Edmonton");
        cityList.add("Toronto");
        cityList.add("Vancouver");

        cityAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_activated_1,
                cityList
        );

        cityListView.setAdapter(cityAdapter);
        cityListView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        cityListView.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
        });

        addCityButton.setOnClickListener(v -> {

            if (cityInput.getVisibility() == View.GONE) {
                // First click: show input box
                cityInput.setVisibility(View.VISIBLE);
                cityInput.requestFocus();
            } else {
                // Second click: confirm add
                String newCity = cityInput.getText().toString().trim();

                if (!newCity.isEmpty()) {
                    cityList.add(newCity);
                    cityAdapter.notifyDataSetChanged();
                }

                cityInput.setText("");
                cityInput.setVisibility(View.GONE);
            }
        });


        deleteCityButton.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                cityList.remove(selectedPosition);
                cityAdapter.notifyDataSetChanged();

                cityListView.clearChoices();
                cityListView.requestLayout();

                selectedPosition = -1;
            }
        });

    }
}
