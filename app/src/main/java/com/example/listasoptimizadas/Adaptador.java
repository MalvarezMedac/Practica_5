package com.example.listasoptimizadas;

import androidx.recyclerview.widget.RecyclerView;

public class Adaptador extends RecyclerView.Adaptador<Adaptador.PokemonsViewHolder> {
    private pokemons[] listaPokemons;
    public Adaptador(pokemons[] listaPokemons){
        this.listaPokemons = listaPokemons;
    }
}
