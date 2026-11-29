package com.example.mydatabaseroom;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mydatabaseroom.databinding.ActivityDescriptionBinding;

public class Description extends AppCompatActivity {
    ActivityDescriptionBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityDescriptionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent=getIntent();
        if (intent != null) {
            Player player =intent.getParcelableExtra("player");
            if (player!=null){

                binding.tvDetailName.setText(player.getName());
                binding.tvDetailTeam.setText(player.getTeam());
                binding.tvDetailShirtNumber.setText(String.valueOf(player.getTeshirtnum()));
                binding.tvDetailDescription.setText(player.getDescribe());

                if (player.getImges()!=null){
                    binding.ivDetailImage.setImageBitmap(player.getImges());
                }
                else {
                    binding.ivDetailImage.setImageResource(R.drawable.profile);
                }


            }


        }

        
    }
}