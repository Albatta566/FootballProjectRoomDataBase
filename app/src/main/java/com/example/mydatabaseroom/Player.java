package com.example.mydatabaseroom;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import org.jetbrains.annotations.NotNull;

@Entity(
        tableName = "Player_Table",
        foreignKeys = @ForeignKey(
                entity = Team.class,
                parentColumns = "id",
                childColumns = "teamId"
        )
)
@TypeConverters(Convertor.class)
public class Player implements Parcelable {

    @NotNull
    private String name;
    private int teshirtnum;
    private String team;
    private String describe;
    private Bitmap imges;
    private int teamId;

    @PrimaryKey(autoGenerate = true)
    private int id_Player;

    public Player(@NotNull String name, int teshirtnum, String team, String describe, Bitmap imges, int teamId) {
        this.name = name;
        this.teshirtnum = teshirtnum;
        this.team = team;
        this.describe = describe;
        this.imges = imges;
        this.teamId = teamId;
    }

    @Ignore
    public Player(@NotNull String name, int teshirtnum, String team, String describe, Bitmap imges) {
        this.name = name;
        this.teshirtnum = teshirtnum;
        this.team = team;
        this.describe = describe;
        this.imges = imges;
    }

    @Ignore
    public Player(int id_Player, @NotNull String name, int teshirtnum, String team, String describe, Bitmap imges, int teamId) {
        this.id_Player = id_Player;
        this.name = name;
        this.teshirtnum = teshirtnum;
        this.team = team;
        this.describe = describe;
        this.imges = imges;
        this.teamId = teamId;
    }

    protected Player(Parcel in) {
        id_Player = in.readInt();
        name = in.readString();
        teshirtnum = in.readInt();
        team = in.readString();
        describe = in.readString();
        imges = in.readParcelable(Bitmap.class.getClassLoader());
        teamId = in.readInt();
    }

    public static final Creator<Player> CREATOR = new Creator<Player>() {
        @Override
        public Player createFromParcel(Parcel in) {
            return new Player(in);
        }

        @Override
        public Player[] newArray(int size) {
            return new Player[size];
        }
    };

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(id_Player);
        dest.writeString(name);
        dest.writeInt(teshirtnum);
        dest.writeString(team);
        dest.writeString(describe);
        dest.writeParcelable(imges, flags);
        dest.writeInt(teamId);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @NotNull
    public String getName() {
        return name;
    }

    public void setName(@NotNull String name) {
        this.name = name;
    }

    public int getTeshirtnum() {
        return teshirtnum;
    }

    public void setTeshirtnum(int teshirtnum) {
        this.teshirtnum = teshirtnum;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getDescribe() {
        return describe;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public Bitmap getImges() {
        return imges;
    }

    public void setImges(Bitmap imges) {
        this.imges = imges;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public int getId_Player() {
        return id_Player;
    }

    public void setId_Player(int id_Player) {
        this.id_Player = id_Player;
    }
}