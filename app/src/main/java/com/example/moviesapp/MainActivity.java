package com.example.moviesapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private static final String TMDB_API_KEY = "your api key";

    private static final String BASE_URL ="https://api.themoviedb.org/3/movie/popular";
    private static final String TAG = "MainActivity";
    private RecyclerView recyclerView;
    private MyMovieAdapter myMovieAdapter;
    private EditText searchEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RecyclerView RV=findViewById(R.id.RecyclerView);
        RV.setHasFixedSize(true);
        RV.setLayoutManager(new LinearLayoutManager(this));
        MyMovieData[] myMovieData = new MyMovieData[]{
                new MyMovieData("avatar","December 18, 2009",R.drawable.avatar),
                new MyMovieData("black panther","February 16, 2018",R.drawable.black_panther),
                new MyMovieData("dune","October 22, 2021",R.drawable.dune),
                new MyMovieData("interstellar","November 7, 2014",R.drawable.interstellar),
                new MyMovieData("joker","October 4, 2019",R.drawable.joker),
                new MyMovieData("matrix","March 31, 1999",R.drawable.matrix),
                new MyMovieData("mercy","May 19, 2023",R.drawable.mercy),
                new MyMovieData("the godfather","March 24, 1972",R.drawable.the_godfather),

        };
        MyMovieAdapter MA=new MyMovieAdapter(myMovieData,MainActivity.this);
        RV.setAdapter(MA);
    }
}