package com.example.moviesapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MyMovieAdapter extends RecyclerView.Adapter<MyMovieAdapter.ViewHolder> {
    MyMovieData[] myMovieData;
    Context context;

    public MyMovieAdapter(MyMovieData[] myMovieData, MainActivity mainActivity) {
        this.myMovieData = myMovieData;
        this.context = mainActivity;
    }


    @NonNull
    @Override
    public MyMovieAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(parent.getContext());
        View view=layoutInflater.inflate(R.layout.movie_item_list,parent, false);
        ViewHolder VH=new ViewHolder(view);
        return VH;
    }


    @Override
    public void onBindViewHolder(@NonNull MyMovieAdapter.ViewHolder holder, int position) {
        final MyMovieData MyMovieDataList  = myMovieData[position];
        holder.textViewName.setText(MyMovieDataList.getMovieName());
        holder.textViewDate.setText(MyMovieDataList.getMovieDate());
        holder.movieImage.setImageResource(MyMovieDataList.getMovieImage());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, MyMovieDataList.getMovieName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return myMovieData.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView movieImage;
        TextView textViewName;
        TextView textViewDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            movieImage=itemView.findViewById(R.id.imageView);
            textViewName=itemView.findViewById(R.id.textName);
            textViewDate=itemView.findViewById(R.id.textDate);
        }
    }
}
