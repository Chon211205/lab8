package com.luislee241203.lab10.entity

import com.luislee241203.lab10.data.Character
import com.luislee241203.lab10.data.Location
import com.luislee241203.lab10.network.CharacterDto
import com.luislee241203.lab10.network.LocationDto


fun CharacterEntity.toDomain(): Character =
    Character(
        id = id,
        name = name,
        species = species,
        status = status,
        gender = gender,
        image = image
    )

fun Character.toEntity(): CharacterEntity =
    CharacterEntity(
        id = id,
        name = name,
        species = species,
        status = status,
        gender = gender,
        image = image
    )

fun CharacterDto.toEntity(): CharacterEntity =
    CharacterEntity(
        id = id,
        name = name,
        species = species,
        status = status,
        gender = gender,
        image = image
    )


fun LocationEntity.toDomain(): Location =
    Location(
        id = id,
        name = name,
        type = type,
        dimension = dimension
    )

fun Location.toEntity(): LocationEntity =
    LocationEntity(
        id = id,
        name = name,
        type = type,
        dimension = dimension
    )

fun LocationDto.toEntity(): LocationEntity =
    LocationEntity(
        id = id,
        name = name,
        type = type,
        dimension = dimension
    )
