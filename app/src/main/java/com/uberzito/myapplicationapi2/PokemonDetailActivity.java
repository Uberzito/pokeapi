package com.uberzito.myapplicationapi2;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.util.stream.Collectors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PokemonDetailActivity extends AppCompatActivity {

    private ImageView pokemonSpriteImageView;
    private TextView pokemonNameTextView;
    private TextView pokemonInfoTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_detail);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        pokemonSpriteImageView = findViewById(R.id.pokemon_sprite_imageview);
        pokemonNameTextView = findViewById(R.id.pokemon_name_textview);
        pokemonInfoTextView = findViewById(R.id.pokemon_info_textview);

        String pokemonId = getIntent().getStringExtra("pokemon_id");

        if (pokemonId != null && !pokemonId.isEmpty()) {
            fetchPokemonData(pokemonId);
        } else {
            Toast.makeText(this, "Pokemon ID not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchPokemonData(String pokemonId) {
        PokemonApiService apiService = RetrofitClient.getClient().create(PokemonApiService.class);
        Call<Pokemon> call = apiService.getPokemon(pokemonId);

        call.enqueue(new Callback<Pokemon>() {
            @Override
            public void onResponse(@NonNull Call<Pokemon> call, @NonNull Response<Pokemon> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Pokemon pokemon = response.body();
                    pokemonNameTextView.setText(pokemon.getName());

                    String types = pokemon.getTypes().stream()
                            .map(t -> t.getType().getName())
                            .collect(Collectors.joining(", "));

                    String info = "Weight: " + pokemon.getWeight() + "\n"
                            + "Height: " + pokemon.getHeight() + "\n"
                            + "Types: " + types;
                    pokemonInfoTextView.setText(info);

                    Glide.with(PokemonDetailActivity.this)
                            .load(pokemon.getSprites().getFrontDefault())
                            .into(pokemonSpriteImageView);
                } else {
                    Toast.makeText(PokemonDetailActivity.this, "Pokemon not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<Pokemon> call, @NonNull Throwable t) {
                Toast.makeText(PokemonDetailActivity.this, "Error fetching data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
