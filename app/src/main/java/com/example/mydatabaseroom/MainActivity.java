package com.example.mydatabaseroom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.mydatabaseroom.databinding.ActivityMainBinding;
import com.example.mydatabaseroom.PlayersAdapter;

import java.util.List;


public class MainActivity extends AppCompatActivity implements Listenr {


    PlayersAdapter adapter;
     ActivityMainBinding binding;
    PlayerViewModel playerViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
         playerViewModel=new ViewModelProvider(this).get(PlayerViewModel.class);



        binding.rvPlayers.setLayoutManager(new LinearLayoutManager(this));

        playerViewModel.showAllPlyers().observe(this,players -> {

            if (players!=null){
                adapter = new PlayersAdapter(this,players);
                binding.rvPlayers.setAdapter(adapter);
            }

        });

        binding.fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(MainActivity.this,AddPlayer.class);

                startActivity(intent);

            }
        });




    }


    @Override
    public void onClick(Player player) {
        Intent intent=new Intent(MainActivity.this,Description.class);
        intent.putExtra("player", player);
        startActivity(intent);

    }

    @Override
    public void onDelete(Player player) {
        new AlertDialog.Builder(MainActivity.this).setTitle("تأكيد الحذف").setMessage("هل أنت تأكد من رغبتك في حذف هذا الاعب؟")
                .setPositiveButton("نعم", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        playerViewModel.deletePlayer(player);
                        Toast.makeText(MainActivity.this, "تم حذف الاعب بنجاح", Toast.LENGTH_SHORT).show();

                    }
                }).show();

    }

    @Override
    public void onEdite(Player player) {
        Intent intent =new Intent(MainActivity.this,EditPlayer.class);
        intent.putExtra("player",player);
        startActivity(intent);

    }
}