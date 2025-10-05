package com.luislee241203.lab10.data

import kotlinx.coroutines.delay

interface CharacterRepository {

    //Metodos de CharacterDb
    //Obtiene a los personajes.
    suspend fun getCharacters(): List<Character>

    //Obtiene a los personajes por su id.
    suspend fun getCharacterById(id: Int): Character
}

