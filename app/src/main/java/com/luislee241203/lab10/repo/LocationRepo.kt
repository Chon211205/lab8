package com.luislee241203.lab10.repo

import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.entity.LocationDao
import com.luislee241203.lab10.entity.toDomain

interface LocationRepository {
    suspend fun getLocations(): List<Location>
    suspend fun getLocationById(id: Int): Location
}

class LocationRepositoryRoom(
    private val dao: LocationDao
) : LocationRepository {
    override suspend fun getLocations(): List<Location> =
        dao.getAll().map { it.toDomain() }

    override suspend fun getLocationById(id: Int): Location =
        requireNotNull(dao.getById(id)).toDomain()
}
