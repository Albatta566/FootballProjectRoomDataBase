package com.example.mydatabaseroom;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface PlayerDno {
    @Insert
 void isertPlayer(Player player);
@Update
 void updatePlayer(Player player);
@Delete
 void deletePlayer(Player player);
 @Query("SELECT * FROM Player_Table")
 LiveData<List<Player>> showAllPlyers();

}
