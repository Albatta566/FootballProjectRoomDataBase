package com.example.mydatabaseroom;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class PlayerReporiste {

    private PlayerDno playerDno;
    private TeamDao teamDao;

    public PlayerReporiste(Application application) {
        PlayerRoomDataBase db = PlayerRoomDataBase.getDatabase(application);
        playerDno = db.playerDno();
        teamDao = db.TeamDao();
    }

    void isertPlayer(Player player) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            playerDno.isertPlayer(player);
        });
    }

    void updatePlayer(Player player) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            playerDno.updatePlayer(player);
        });
    }

    void deletePlayer(Player player) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            playerDno.deletePlayer(player);
        });
    }

    LiveData<List<Player>> showAllPlyers() {
        return playerDno.showAllPlyers();
    }

    void insetTeam(Team team) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            teamDao.insetTeam(team);
        });
    }

    void updateTeam(Team team) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            teamDao.updateTeam(team);
        });
    }

    void deleteTeam(Team team) {
        PlayerRoomDataBase.databaseWriteExecutor.execute(() -> {
            teamDao.deleteTeam(team);
        });
    }

    LiveData<List<Team>> getAllTeams() {
        return teamDao.getAllTeams();
    }

    LiveData<List<Team>> getTeamById(int teamId) {
        return teamDao.getTeamById(teamId);
    }
}