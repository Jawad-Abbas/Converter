package com.example.converter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.converter.databinding.ActivityMainBinding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    double fromValue=0.0;
    String fromUnit="";
    double toValue=0.0;
    String toUnit="";

    private List<String> units = Arrays.asList(
          "INR","LBP","UED",
          "USD"

    );



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

         binding=ActivityMainBinding.inflate(getLayoutInflater());



        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        initComponents();





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void initComponents() {
        Collections.sort(units);
        ArrayAdapter<String> arrayAdapter =new ArrayAdapter<String>(this, android.R.layout.activity_list_item,units);
        binding.toUnit.setAdapter(arrayAdapter);
        binding.fromUnit.setAdapter(arrayAdapter);

        binding.convertButton.setOnClickListener(view->{
            try{

                fromValue=Double.parseDouble(binding.fromValue.getText().toString());
                fromUnit=binding.fromUnit.getSelectedItem().toString();
                toUnit=binding.toUnit.getSelectedItem().toString();
                convertValue();

            }catch(Exception e)
            {
                Toast.makeText(this,e.getMessage(),Toast.LENGTH_LONG).show();
            }
        });
    }

    private void convertValue() {
        if(fromUnit.equalsIgnoreCase("LBP")&& toUnit.equalsIgnoreCase("USD")){

           toValue=fromValue/89000;
        } else if (fromUnit.equalsIgnoreCase("USD")&& toUnit.equalsIgnoreCase("LBP")) {

            toValue=fromValue*89000;
        }
    }
}