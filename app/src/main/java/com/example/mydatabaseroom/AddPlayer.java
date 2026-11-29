package com.example.mydatabaseroom;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.mydatabaseroom.databinding.ActivityAddPlayerBinding;

import java.util.ArrayList;
import java.util.List;

public class AddPlayer extends AppCompatActivity {
    ActivityAddPlayerBinding binding;
    PlayerViewModel playerViewModel;
    private Bitmap selectedImageBitmap = null;
    private List<Team> availableTeams = new ArrayList<>();
    private int selectedTeamId = -1;
    private String selectedTeamName = "";

    ActivityResultLauncher<Intent> launcher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult o) {
                    if (o.getResultCode() == RESULT_OK && o.getData() != null) {
                        Bitmap bitmap = null;
                        if (o.getData().getExtras() != null) {
                            bitmap = (Bitmap) o.getData().getExtras().get("data");
                        }
                        if (bitmap != null) {
                            selectedImageBitmap = bitmap;
                            binding.ivPlayerImage.setImageBitmap(selectedImageBitmap);
                        } else {
                            Toast.makeText(AddPlayer.this, "تعذر قراءة الصورة", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddPlayerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        playerViewModel = new ViewModelProvider(this).get(PlayerViewModel.class);

        setupTeamSpinner();
        observeTeams();

        binding.btnSavePlayer.setOnClickListener(v -> {
            String name = binding.etPlayerName.getText().toString().trim();
            String numTeShirtStr = binding.etShirtNumber.getText().toString().trim();
            String description = binding.etDescription.getText().toString().trim();

            if (name.isEmpty()) {
                binding.etPlayerName.setError("الرجاء إدخال اسم اللاعب");
                return;
            }

            if (numTeShirtStr.isEmpty()) {
                binding.etShirtNumber.setError("الرجاء إدخال رقم القميص");
                return;
            }

            if (availableTeams.isEmpty() || selectedTeamId <= 0) {
                Toast.makeText(this, "الفرق لم تجهز بعد، جرّب مرة أخرى", Toast.LENGTH_SHORT).show();
                return;
            }

            int numTeShirt = Integer.parseInt(numTeShirtStr);
            if (selectedImageBitmap == null) {
                selectedImageBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.profile);
            }

            Player newPlayer = new Player(name, numTeShirt, selectedTeamName, description, selectedImageBitmap);
            newPlayer.setTeamId(selectedTeamId);
            playerViewModel.isertPlayer(newPlayer);

            Toast.makeText(this, "تم حفظ اللاعب بنجاح", Toast.LENGTH_SHORT).show();
            finish();
        });

        binding.btnPickImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                launcher.launch(intent);
            }
        });
    }

    private void observeTeams() {
        playerViewModel.getAllTeams().observe(this, teams -> {
            if (teams == null || teams.isEmpty()) {
                availableTeams.clear();
                selectedTeamId = -1;
                selectedTeamName = "";
                return;
            }

            availableTeams = teams;
            List<String> teamNames = new ArrayList<>();
            for (Team t : availableTeams) {
                teamNames.add(t.getName());
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    teamNames
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            binding.spPlayerTeam.setAdapter(adapter);

            if (!availableTeams.isEmpty()) {
                Team firstTeam = availableTeams.get(0);
                selectedTeamId = firstTeam.getId();
                selectedTeamName = firstTeam.getName();
            }
        });
    }

    private void setupTeamSpinner() {
        binding.spPlayerTeam.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position >= 0 && position < availableTeams.size()) {
                    Team chosen = availableTeams.get(position);
                    selectedTeamId = chosen.getId();
                    selectedTeamName = chosen.getName();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
}