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
        isVisited = true,
    ),
    TripPlaceModel(
        id = 4,
        tripId = 1,
        name = "Château Saint-Ange",
        originalName = "Castel Sant'Angelo",
        address = "Lungotevere Castello, 50, 00193 Roma RM, Italy",
        imageResId = place_chateau_saint_ange,
        description = "Le château Saint-Ange, situé à Rome, est un impossant mausolée transformé en forteresse, offrant une vue panoramique sur la ville et abritant des expositions historiques fascinantes.",
        isVisited = true,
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
    ),
    TripPlaceModel(
        id = 9,
        tripId = 3,
        name = "Le Temple Sensō-ji",
        originalName = "Sensō-ji",
        imageResId = place_temple_sensoji,
        address = "2 Chome-3-1 Asakusa, Taito City, Tokyo 111-0032, Japan",
        description = "Le temple Sensō-ji, situé à Tokyo, est le plus ancien temple bouddhiste de la ville, célèbre pour sa porte Kaminarimon, sa pagode à cinq étages et son atmosphère spirituelle unique.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 10,
        tripId = 3,
        name = "Le Palais impérial de Tokyo",
        originalName = "Kōkyo",
        imageResId = place_palais_imperial_tokyo,
        address = "1-1 Chiyoda, Chiyoda City, Tokyo 100-8111, Japan",
        description = "Le Palais impérial de Tokyo, situé au cœur de la ville, est la résidence officielle de l'empereur du Japon, entouré de magnifiques jardins et de douves, offrant un aperçu de l'histoire et de la culture japonaise.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 11,
        tripId = 3,
        name = "Le quartier de Shinjuku",
        originalName = "Shinjuku",
        imageResId = place_quartier_shinjuku,
        address = "Shinjuku City, Tokyo 160-0022, Japan",
        description = "Le quartier de Shinjuku, situé à Tokyo, est un centre animé de commerce, de divertissement et de transport, célèbre pour ses gratte-ciel, ses centres commerciaux, ses restaurants et sa vie nocturne vibrante.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 12,
        tripId = 3,
        name = "Le sanctuaire Meiji",
        originalName = "Meiji Jingu",
        imageResId = place_sanctuaire_meiji,
        address = "1-1 Yoyogikamizonocho, Shibuya City, Tokyo 151-8557, Japan",
        description = "Le sanctuaire Meiji, situé à Tokyo, est un sanctuaire shinto dédié à l'empereur Meiji et à l'impératrice Shoken, entouré d'une forêt paisible et offrant un lieu de recueillement et de tranquillité au cœur de la ville.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 13,
        tripId = 3,
        name = "La Tokyo Skytree",
        originalName = "Tokyo Skytree",
        imageResId = place_tokyo_skytree,
        address = "1 Chome-1-2 Oshiage, Sumida City, Tokyo 131-0045, Japan",
        description = "La Tokyo Skytree, située à Tokyo, est une tour de diffusion et d'observation emblématique, offrant une vue panoramique sur la ville depuis ses plateformes d'observation et abritant des boutiques, des restaurants et un aquarium.",
        isVisited = false,
    ),
    TripPlaceModel(
        id = 14,
        tripId = 4,
        name = "Big Ben",
        originalName = "Elizabeth Tower",
        imageResId = place_big_ben,
        address = "Westminster, London SW1A 0AA, United Kingdom",
        description = "Big Ben, situé à Londres, est le surnom de la célèbre cloche de l'horloge de la tour Elizabeth, emblématique du Parlement britannique et symbole de la ville, offrant une vue impressionnante sur la Tamise et les environs.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 15,
        tripId = 4,
        name = "Abbaye de Westminster",
        originalName = "Westminster Abbey",
        imageResId = place_abbaye_westminster,
        address = "20 Deans Yd, Westminster, London SW1P 3PA, United Kingdom",
        description = "L'abbaye de Westminster, située à Londres, est une église gothique emblématique, célèbre pour ses cérémonies royales, ses sépultures historiques et son architecture impressionnante, offrant un aperçu de l'histoire et de la culture britannique.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 16,
        tripId = 4,
        name = "La Tour de Londres",
        originalName = "Tower of London",
        imageResId = place_tour_londres,
        address = "St Katharine's & Wapping, London EC3N 4AB, United Kingdom",
        description = "La Tour de Londres, située sur la rive nord de la Tamise, est un site historique emblématique, célèbre pour son rôle dans l'histoire britannique, ses fortifications médiévales, ses joyaux de la couronne et ses légendes fascinantes.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 17,
        tripId = 4,
        name = "La Cathédrale Saint-Paul",
        originalName = "St Paul's Cathedral",
        imageResId = place_cathedrale_saint_paul,
        address = "St. Paul's Churchyard, London EC4M 8AD, United Kingdom",
        description = "La cathédrale Saint-Paul, située à Londres, est un chef-d'œuvre architectural emblématique, célèbre pour son dôme majestueux, ses intérieurs ornés et son rôle historique en tant que lieu de culte et de cérémonies importantes.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 18,
        tripId = 4,
        name = "Le quartier Camden Town",
        originalName = "Camden Town",
        imageResId = place_camden_town,
        address = "Camden Town, London NW1, United Kingdom",
        description = "Camden Town, situé à Londres, est un quartier vibrant et éclectique, célèbre pour ses marchés animés, sa scène musicale alternative, ses boutiques uniques et son ambiance artistique, offrant une expérience culturelle diversifiée et dynamique.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 19,
        tripId = 5,
        name = "Château Saint-Georges",
        originalName = "Castelo de São Jorge",
        imageResId = place_chateau_saint_georges,
        address = "R. de Santa Cruz do Castelo, 1100-129 Lisboa, Portugal",
        description = "Le château Saint-Georges, situé à Lisbonne, est une forteresse médiévale offrant une vue panoramique sur la ville, avec ses remparts, ses tours et ses jardins, témoignant de l'histoire et de la culture portugaise.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 20,
        tripId = 5,
        name = "Tour de Belém",
        originalName = "Torre de Belém",
        imageResId = place_tour_belem,
        address = "Av. Brasília, 1400-038 Lisboa, Portugal",
        description = "La tour de Belém, située à Lisbonne, est un monument emblématique de l'architecture manuéline, offrant une vue sur le fleuve Tage et témoignant de l'histoire maritime du Portugal, avec ses détails sculpturaux et son rôle historique dans la défense de la ville.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 21,
        tripId = 5,
        name = "Monastère des Hiéronymites",
        originalName = "Mosteiro dos Jerónimos",
        imageResId = place_monastere_hieronymites,
        address = "Praça do Império 1400-206 Lisboa, Portugal",
        description = "Le monastère des Hiéronymites, situé à Lisbonne, est un chef-d'œuvre de l'architecture manuéline, célèbre pour ses cloîtres ornés, ses sculptures détaillées et son importance historique en tant que lieu de culte et de sépulture des explorateurs portugais.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 22,
        tripId = 5,
        name = "Le Monument aux Découvertes",
        originalName = "Padrão dos Descobrimentos",
        imageResId = place_monument_decouvertes,
        address = "Av. Brasília, 1400-038 Lisboa, Portugal",
        description = "Le Monument aux Découvertes, situé à Lisbonne, est un hommage aux explorateurs portugais, représentant des figures emblématiques de l'ère des découvertes, avec ses sculptures détaillées et sa vue panoramique sur le fleuve Tage, symbolisant l'histoire maritime du Portugal.",
        isVisited = true
    ),
    TripPlaceModel(
        id = 23,
        tripId = 5,
        name = "Le Tramway 28",
        originalName = "Eléctrico 28",
        imageResId = place_tramway_28,
        address = "Lisbonne, Portugal",
        description = "Le Tramway 28, à Lisbonne, est un moyen de transport emblématique qui serpente à travers les collines de la ville, offrant aux passagers une expérience pittoresque et authentique, avec ses vues panoramiques sur les quartiers historiques, les ruelles étroites et les monuments emblématiques de la capitale portugaise.",
        isVisited = true
    )
)