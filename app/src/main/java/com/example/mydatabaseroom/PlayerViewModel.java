package com.example.mydatabaseroom;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.room.Delete;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

public class PlayerViewModel extends AndroidViewModel {
    private PlayerReporiste playerReporiste;
    public PlayerViewModel(@NonNull Application application) {
        super(application);
        playerReporiste = new PlayerReporiste(application);


    }
    public void isertPlayer(Player player){playerReporiste.isertPlayer(player);}
    public void updatePlayer(Player player){playerReporiste.updatePlayer(player);}
    public void deletePlayer(Player player){playerReporiste.deletePlayer(player);}

    LiveData<List<Player>> showAllPlyers(){return playerReporiste.showAllPlyers();}
    void insetTeam(Team team) {
        playerReporiste.insetTeam(team);
    }

    void updateTeam(Team team) {
        playerReporiste.updateTeam(team);
    }

    void deleteTeam(Team team) {
        playerReporiste.deleteTeam(team);
    }

    LiveData<List<Team>> getAllTeams() {
        return playerReporiste.getAllTeams();
    }

    LiveData<List<Team>> getTeamById(int teamId) {
        return playerReporiste.getTeamById(teamId);
    }
}
