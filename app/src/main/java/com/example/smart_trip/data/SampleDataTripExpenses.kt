package com.example.smart_trip.data

import android.os.Build
import androidx.annotation.RequiresApi
import com.example.smart_trip.model.ExpenseCategory
import com.example.smart_trip.model.TripExpenseModel
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
val expenses = listOf(
    TripExpenseModel(
        id = 1,
        tripId = 1,
        name = "Hôtel à Rome",
        amount = 420.0,
        date = LocalDate.of(2023, 7, 1),
        category = ExpenseCategory.ACCOMMODATION,
        description = "Location d'un appartement pour le séjour.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 2,
        tripId = 1,
        name = "Transports en commun",
        amount = 35.0,
        date = LocalDate.of(2023, 7, 2),
        category = ExpenseCategory.TRANSPORT,
        description = "Tickets de métro et de bus à Rome",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 3,
        tripId = 1,
        name = "Visite du Colisée",
        amount = 36.0,
        date = LocalDate.of(2023, 7, 3),
        category = ExpenseCategory.ACTIVITIES,
        description = "Billet pour le Colisée et le Forum romain.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 4,
        tripId = 1,
        name = "Musée du Vatican",
        amount = 42.0,
        date = LocalDate.of(2023, 7, 5),
        category = ExpenseCategory.ACTIVITIES,
        description = "Visite des musées du Vatican et de la chapelle Sixtine",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 5,
        tripId = 1,
        name = "Restaurant italien",
        amount = 47.0,
        date = LocalDate.of(2023, 7, 6),
        category = ExpenseCategory.FOOD,
        description = "Dîner dans une trattoria du quartier de Trastevere.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 6,
        tripId = 2,
        name = "Hôtel à Barcelone",
        amount = 180.0,
        date = LocalDate.of(2026, 12, 10),
        category = ExpenseCategory.ACCOMMODATION,
        description = "Réservation de trois nuits dans le quartier de l'Eixample.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 7,
        tripId = 2,
        name = "Billets d'avion",
        amount = 95.0,
        date = LocalDate.of(2026, 12, 12),
        category = ExpenseCategory.TRANSPORT,
        description = "Vol aller-retour pour Barcelone.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 8,
        tripId = 2,
        name = "Billet Sagrada Família",
        amount = 26.0,
        date = LocalDate.of(2026, 12, 15),
        category = ExpenseCategory.ACTIVITIES,
        description = "Réservation d'un billet pour la visite de la basilique.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 9,
        tripId = 2,
        name = "Billet Parc Güell",
        amount = 18.0,
        date = LocalDate.of(2026, 12, 15),
        category = ExpenseCategory.ACTIVITIES,
        description = "Réservation d'un accès à la zone monumentale du parc.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 10,
        tripId = 2,
        name = "Billet Casa Batlló",
        amount = 35.0,
        date = LocalDate.of(2026, 12, 16),
        category = ExpenseCategory.ACTIVITIES,
        description = "Réservation d'une visite de la maison conçue par Antoni Gaudí.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 11,
        tripId = 3,
        name = "Billets d'avion pour Tokyo",
        amount = 890.0,
        date = LocalDate.of(2026, 12, 18),
        category = ExpenseCategory.TRANSPORT,
        description = "Vol aller-retour entre Paris et Tokyo.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 12,
        tripId = 3,
        name = "Hôtel à Shinjuku",
        amount = 750.0,
        date = LocalDate.of(2026, 12, 20),
        category = ExpenseCategory.ACCOMMODATION,
        description = "Réservation de quinze nuits dans le quartier de Shinjuku.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 13,
        tripId = 3,
        name = "Transfert aéroport",
        amount = 32.0,
        date = LocalDate.of(2026, 12, 21),
        category = ExpenseCategory.TRANSPORT,
        description = "Réservation du transfert entre l'aéroport et le centre de Tokyo.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 14,
        tripId = 3,
        name = "Billet Tokyo Skytree",
        amount = 24.0,
        date = LocalDate.of(2026, 12, 22),
        category = ExpenseCategory.ACTIVITIES,
        description = "Préachat fictif d'un billet pour les plateformes d'observation de la Tokyo Skytree.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 15,
        tripId = 3,
        name = "Cours de cuisine japonaise",
        amount = 65.0,
        date = LocalDate.of(2026, 12, 23),
        category = ExpenseCategory.FOOD,
        description = "Réservation d'un atelier de préparation de sushis à Tokyo.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 16,
        tripId = 4,
        name = "Hôtel à Londres",
        amount = 380.0,
        date = LocalDate.of(2026, 11, 25),
        category = ExpenseCategory.ACCOMMODATION,
        description = "Quatre nuits dans un hôtel situé à proximité de Westminster.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 17,
        tripId = 4,
        name = "Transports londoniens",
        amount = 45.0,
        date = LocalDate.of(2026, 11, 25),
        category = ExpenseCategory.TRANSPORT,
        description = "Déplacements en métro et en bus durant le séjour.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 18,
        tripId = 4,
        name = "Abbaye de Westminster",
        amount = 35.0,
        date = LocalDate.of(2026, 11, 26),
        category = ExpenseCategory.ACTIVITIES,
        description = "Billet d'entrée pour la visite de l'abbaye de Westminster.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 19,
        tripId = 4,
        name = "Visite de la Tour de Londres",
        amount = 42.0,
        date = LocalDate.of(2026, 11, 27),
        category = ExpenseCategory.ACTIVITIES,
        description = "Visite de la forteresse historique et des joyaux de la Couronne.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 20,
        tripId = 4,
        name = "Restaurant à Camden Town",
        amount = 38.0,
        date = LocalDate.of(2026, 11, 28),
        category = ExpenseCategory.FOOD,
        description = "Repas dans un restaurant du quartier de Camden Town.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 21,
        tripId = 5,
        name = "Appartement dans l'Alfama",
        amount = 480.0,
        date = LocalDate.of(2026, 9, 5),
        category = ExpenseCategory.ACCOMMODATION,
        description = "Location d'un appartement pour cinq nuits dans le quartier historique de l'Alfama.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 22,
        tripId = 5,
        name = "Vol aller-retour",
        amount = 290.0,
        date = LocalDate.of(2026, 8, 15),
        category = ExpenseCategory.TRANSPORT,
        description = "Billets d'avion aller-retour pour Lisbonne.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 23,
        tripId = 5,
        name = "Château Saint-Georges",
        amount = 18.0,
        date = LocalDate.of(2026, 9, 6),
        category = ExpenseCategory.ACTIVITIES,
        description = "Billet d'entrée pour la visite du château Saint-Georges.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 24,
        tripId = 5,
        name = "Visite du quartier de Belém",
        amount = 32.0,
        date = LocalDate.of(2026, 9, 8),
        category = ExpenseCategory.ACTIVITIES,
        description = "Dépenses liées aux visites des monuments historiques du quartier de Belém.",
        currency = "EUR"
    ),
    TripExpenseModel(
        id = 25,
        tripId = 5,
        name = "Restaurants et spécialités portugaises",
        amount = 165.0,
        date = LocalDate.of(2026, 9, 10),
        category = ExpenseCategory.FOOD,
        description = "Repas et dégustations de spécialités portugaises durant le séjour.",
        currency = "EUR"
    ),
)