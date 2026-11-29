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

import com.example.mydatabaseroom.databinding.ActivityEditPlayerBinding;

import java.util.ArrayList;
import java.util.List;

public class EditPlayer extends AppCompatActivity {
    ActivityEditPlayerBinding binding;
    PlayerViewModel playerViewModel;
    private Player currentPlayer;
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
                            Toast.makeText(EditPlayer.this, "تعذر قراءة الصورة", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditPlayerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        playerViewModel = new ViewModelProvider(this).get(PlayerViewModel.class);

        currentPlayer = getIntent().getParcelableExtra("player");
        if (currentPlayer != null) {
            binding.etPlayerName.setText(currentPlayer.getName());
            binding.etShirtNumber.setText(String.valueOf(currentPlayer.getTeshirtnum()));
            binding.etDescription.setText(currentPlayer.getDescribe());
            selectedTeamId = currentPlayer.getTeamId();
            selectedTeamName = currentPlayer.getTeam() != null ? currentPlayer.getTeam() : "";

            selectedImageBitmap = currentPlayer.getImges();
            if (selectedImageBitmap != null) {
                binding.ivPlayerImage.setImageBitmap(selectedImageBitmap);
            } else {
                binding.ivPlayerImage.setImageResource(R.drawable.profile);
            }
        }

        setupTeamSpinner();
        observeTeams();

        binding.btnPickImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                launcher.launch(intent);
            }
        });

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

            if (currentPlayer != null) {
                currentPlayer.setName(name);
                currentPlayer.setTeshirtnum(numTeShirt);
                currentPlayer.setTeam(selectedTeamName);
                currentPlayer.setTeamId(selectedTeamId);
                currentPlayer.setDescribe(description);
                currentPlayer.setImges(selectedImageBitmap);

                playerViewModel.updatePlayer(currentPlayer);
            }

            Toast.makeText(this, "تم تعديل بيانات اللاعب بنجاح", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void observeTeams() {
        playerViewModel.getAllTeams().observe(this, teams -> {
            if (teams == null || teams.isEmpty()) {
                availableTeams.clear();
                return;
            }

            availableTeams = teams;
            List<String> teamNames = new ArrayList<>();
            int matchIndex = 0;

            for (int i = 0; i < availableTeams.size(); i++) {
                Team t = availableTeams.get(i);
                teamNames.add(t.getName());
                if (t.getId() == selectedTeamId ||
                        (!selectedTeamName.isEmpty() && t.getName().equalsIgnoreCase(selectedTeamName))) {
                    matchIndex = i;
                }
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    teamNames
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            binding.spPlayerTeam.setAdapter(adapter);
            binding.spPlayerTeam.setSelection(matchIndex);

            Team initialTeam = availableTeams.get(matchIndex);
            selectedTeamId = initialTeam.getId();
            selectedTeamName = initialTeam.getName();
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