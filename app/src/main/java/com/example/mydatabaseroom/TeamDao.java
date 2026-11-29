package com.example.mydatabaseroom;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TeamDao {

    @Insert
    void insetTeam(Team team);
    @Update
    void updateTeam(Team team);
    @Delete
    void deleteTeam(Team team);
    @Query("SELECT * FROM TEAM")
    LiveData<List<Team>> getAllTeams();
    @Query("SELECT * FROM TEAM WHERE id = :teamId")
    LiveData<List<Team>> getTeamById(int teamId);

}
