package com.example.mydatabaseroom;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mydatabaseroom.databinding.ItemPlayersBinding;

import java.util.IllegalFormatCodePointException;
import java.util.List;

public class PlayersAdapter extends RecyclerView.Adapter<PlayerViewHolder>{

    List<Player> playerList;
    Listenr listenr;

    public PlayersAdapter(Listenr listenr, List<Player> playerList) {
        this.listenr = listenr;
        this.playerList = playerList;
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPlayersBinding binding=ItemPlayersBinding.inflate(LayoutInflater.from(parent.getContext()),parent,false);


        return new PlayerViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player=playerList.get(position);
        holder.setBinding(player);
        int pos = position;
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listenr.onClick(player);
            }
        });
        holder.binding.ivEditProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pos!=RecyclerView.NO_POSITION){listenr.onEdite(player);}
            }
        });
        holder.binding.ivDeleteProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pos!=RecyclerView.NO_POSITION){listenr.onDelete(player);}


            }
        });




    }

    @Override
    public int getItemCount() {
        return playerList.size();
    }
}
class PlayerViewHolder extends RecyclerView.ViewHolder {
    ItemPlayersBinding binding;


    public PlayerViewHolder(@NonNull ItemPlayersBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
    public void setBinding(Player player){
        binding.tvPlayerName.setText(player.getName());
        binding.tvTeam.setText(player.getTeam());
        binding.tvShirtNumber.setText(String.valueOf(player.getTeshirtnum()));
        if (player.getImges()!=null){ binding.ivItemPlayerImage.setImageBitmap(player.getImges());}
        else {
            binding.ivItemPlayerImage.setImageResource(R.drawable.profile);
        }



    }
}
