package com.example.mydatabaseroom;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Player.class, Team.class}, version = 4, exportSchema = false)
@TypeConverters({Convertor.class})
public abstract class PlayerRoomDataBase extends RoomDatabase {

    public abstract PlayerDno playerDno();
    public abstract TeamDao TeamDao();

    private static volatile PlayerRoomDataBase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    private static final RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            databaseWriteExecutor.execute(() -> {
                if (INSTANCE != null) {
                    TeamDao dao = INSTANCE.TeamDao();
                    dao.insetTeam(new Team("الأرجنتين", 3));
                    dao.insetTeam(new Team("البرازيل", 5));
                    dao.insetTeam(new Team("فرنسا", 2));
                    dao.insetTeam(new Team("إسبانيا", 1));
                    dao.insetTeam(new Team("ألمانيا", 4));
                }
            });
        }
    };

    static PlayerRoomDataBase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (PlayerRoomDataBase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    PlayerRoomDataBase.class, "word_database")
                            .fallbackToDestructiveMigration()
                            .addCallback(roomCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}