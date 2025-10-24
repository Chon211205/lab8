package com.luislee241203.lab10.repo

import com.luislee241203.lab10.data.Character
import com.luislee241203.lab10.entity.CharacterDao
import com.luislee241203.lab10.entity.toDomain
import com.luislee241203.lab10.entity.toEntity
import com.luislee241203.lab10.network.RickAndMortyApi

interface CharacterRepository {
    suspend fun getCharacters(): List<Character>
    suspend fun getCharacterById(id: Int): Character
}

class CharacterRepositoryRoom(
    private val dao: CharacterDao,
    private val api: RickAndMortyApi
) : CharacterRepository {

    override suspend fun getCharacters(): List<Character> {
        val localData = dao.getAll()

        return if (localData.isEmpty()) {
            try {
                val response = api.getCharacters()
                val entities = response.results.map { it.toEntity() }
                dao.insertAll(entities)
                entities.map { it.toDomain() }
            } catch (_: Exception) {
                emptyList()
            }
        } else {
            localData.map { it.toDomain() }
        }
    }

    override suspend fun getCharacterById(id: Int): Character =
        requireNotNull(dao.getById(id)) { "Character $id no encontrado en Room" }.toDomain()
}
