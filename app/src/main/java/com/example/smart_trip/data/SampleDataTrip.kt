package com.example.smart_trip.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.smart_trip.model.TripModel
import com.example.smart_trip.model.TripPlaceModel
import java.time.LocalDate
import com.example.smart_trip.R.drawable.*

@RequiresApi(Build.VERSION_CODES.O)
val trips = listOf(
    TripModel(
        id = 1,
        name = "Découverte de Rome",
        destination = "Rome",
        country = "Italie",
        startDate = LocalDate.of(2023, 7, 1),
        endDate = LocalDate.of(2023, 7, 15),
        initialBudget = 1000.0,
        currency = "EUR",
        description = "Découverte de la ville éternelle, de son patrimoine antique et de la gastronomie italienne.",
        imageResId = destination_rome_nuit,
        latitude = 41.9028,
        longitude = 12.4964,

    ),
    TripModel(
        id = 2,
        name = "Week-end à Barcelone",
        destination = "Barcelone",
        country = "Espagne",
        startDate = LocalDate.of(2027, 4, 16),
        endDate = LocalDate.of(2027, 4, 19),
        initialBudget = 650.0,
        currency = "EUR",
        description = "Un week-end entre architecture, tapas et plages méditerranéennes.",
        imageResId = destination_barcelone,
        latitude = 41.3874,
        longitude = 2.1686
    ),
    TripModel(
        id = 3,
        name = "Aventure au Japon",
        destination = "Tokyo",
        country = "Japon",
        startDate = LocalDate.of(2027, 10, 5),
        endDate = LocalDate.of(2027, 10, 20),
        initialBudget = 3500.0,
        currency = "EUR",
        description = "Immersion dans la culture japonaise, entre traditions et modernité.",
        imageResId = destination_tokyo,
        latitude = 35.6762,
        longitude = 139.6503
    ),
    TripModel(
        id = 4,
        name = "Escapade à Londres",
        destination = "Londres",
        country = "Royaume-Uni",
        startDate = LocalDate.of(2026, 11, 25),
        endDate = LocalDate.of(2026, 11, 29),
        initialBudget = 850.0,
        currency = "EUR",
        description = "Découverte des quartiers londoniens, des musées et des monuments historiques.",
        imageResId = destination_londres,
        latitude = 51.5074,
        longitude = -0.1278
    ),
    TripModel(
        id = 5,
        name = "Vacances à Lisbonne",
        destination = "Lisbonne",
        country = "Portugal",
        startDate = LocalDate.of(2026, 9, 5),
        endDate = LocalDate.of(2026, 9, 10),
        initialBudget = 950.0,
        currency = "EUR",
        description = "Balades dans les ruelles de l'Alfama et découverte de la cuisine portugaise.",
        imageResId = com.example.smart_trip.R.drawable.destination_lisbonne,
        latitude = 38.7223,
        longitude = -9.1393
    )


)


val places = listOf(
    TripPlaceModel(
        id = 1,
        tripId = 1,
        name = "Colisée",
        originalName = "Colosseo",
        imageResId = place_colisee,
        address = "Piazza del Colosseo, 1, 00184 Roma RM, Italy",
        description = "Amphitheatrum Flavium (amphithéâtre Flavien), en référence à la dynastie des Flaviens.",
        isVisited = true,
    ),

    TripPlaceModel(
        id = 2,
        tripId = 1,
        name = "Cité du Vatican",
        originalName = "Città del Vaticano",
        imageResId = place_vatican,
        address = "Vatican City, 37923 Rome RM, Italy",
        description = "La Cité du Vatican, située au cœur de Rome, est le plus petit État du monde, célèbre pour la basilique Saint-Pierre, ses trésors artistiques et son importance religieuse.",
        isVisited = true,
    ),
    TripPlaceModel(
        id = 3,
        tripId = 1,
        name = "Fontaine de Trevi",
        originalName = "Fontana di Trevi",
        imageResId = place_fontaine_trevi,
        address = "Piazza del Trevi, 1, 00184 Roma RM, Italy",
        description = "La fontaine de Trevi, située à Rome, est une magnifique fontaine baroque ornée de sculptures majestueuses en marbre blanc et d'un grand bassin aux eaux turquoise.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 4,
        tripId = 1,
        name = "Château Saint-Ange",
        originalName = "Castel Sant'Angelo",
        address = "Lungotevere Castello, 50, 00193 Roma RM, Italy",
        imageResId = place_chateau_saint_ange,
        description = "Le château Saint-Ange, situé à Rome, est un impossant mausolée transformé en forteresse, offrant une vue panoramique sur la ville et abritant des expositions historiques fascinantes.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 5,
        tripId = 2,
        name = "Sagrada Família",
        originalName = "Basílica de la Sagrada Família",
        imageResId = place_sagrada_familia,
        address = "Carrer de Mallorca, 401, 08013 Barcelona, Spain",
        description = "La Sagrada Família, située à Barcelone, est une basilique emblématique conçue par l'architecte Antoni Gaudí, célèbre pour son architecture unique et ses détails artistiques impressionnants.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 6,
        tripId = 2,
        name = "Parc Güell",
        originalName = "Parc Güell",
        imageResId = place_parc_guell,
        address = "Carrer d'Olot, 5, 08024 Barcelona, Spain",
        description = "Le Parc Güell, situé à Barcelone, est un parc public conçu par l'architecte Antoni Gaudí, célèbre pour ses structures colorées, ses mosaïques artistiques et ses vues panoramiques sur la ville.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 7,
        tripId = 2,
        name = "Casa Batlló",
        originalName = "Casa Batlló",
        imageResId = place_casa_batllo,
        address = "Passeig de Gràcia, 43, 08007 Barcelona, Spain",
        description = "La Casa Batlló, située à Barcelone, est un chef-d'œuvre architectural conçu par Antoni Gaudí, célèbre pour sa façade ondulante, ses couleurs vives et ses détails artistiques uniques.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 8,
        tripId = 2,
        name = "Palais de la musique catalane",
        originalName = "Palau de la Música Catalana",
        imageResId = place_palais_musique_catalane,
        address = "C/ Palau de la Música, 4-6, 08003 Barcelona, Spain",
        description = "Le Palais de la musique catalane, situé à Barcelone, est une salle de concert emblématique de style moderniste, célèbre pour son architecture ornée, ses vitraux colorés et son acoustique exceptionnelle.",
        isVisited = false,
    )
)