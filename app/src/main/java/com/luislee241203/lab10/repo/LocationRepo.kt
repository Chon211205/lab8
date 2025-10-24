package com.luislee241203.lab10.repo

import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.entity.LocationDao
import com.luislee241203.lab10.entity.toDomain
import com.luislee241203.lab10.entity.toEntity
import com.luislee241203.lab10.network.RickAndMortyApi

interface LocationRepository {
    suspend fun getLocations(): List<Location>
    suspend fun getLocationById(id: Int): Location
}

class LocationRepositoryRoom(
    private val dao: LocationDao,
    private val api: RickAndMortyApi
) : LocationRepository {

    override suspend fun getLocations(): List<Location> {
        val localData = dao.getAll()

        return if (localData.isEmpty()) {
            try {
                val response = api.getLocations()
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

    override suspend fun getLocationById(id: Int): Location =
        requireNotNull(dao.getById(id)) { "Location $id no encontrado en Room" }.toDomain()
}
