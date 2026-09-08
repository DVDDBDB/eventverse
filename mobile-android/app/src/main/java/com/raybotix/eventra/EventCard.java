package com.raybotix.eventra;

import org.json.JSONObject;

final class EventCard {
    final String id;
    final String title;
    final String bannerUrl;
    final String city;
    final String venue;
    final String date;
    final String genre;
    final String summary;
    final int minPrice;

    EventCard(String id, String title, String bannerUrl, String city, String venue,
              String date, String genre, String summary, int minPrice) {
        this.id = id;
        this.title = title;
        this.bannerUrl = bannerUrl;
        this.city = city;
        this.venue = venue;
        this.date = date;
        this.genre = genre;
        this.summary = summary;
        this.minPrice = minPrice;
    }

    static EventCard fromJson(JSONObject json) {
        return new EventCard(
                json.optString("id"),
                json.optString("title", "Eventra Event"),
                json.optString("banner"),
                json.optString("city", "Ahmedabad"),
                json.optString("venue", "Ahmedabad"),
                json.optString("date"),
                json.optString("genre", "Event"),
                json.optString("summary", "Discover this experience on Eventra."),
                (int) Math.round(json.optDouble("min_price", 0))
        );
    }

    static EventCard sample() {
        return new EventCard("sample", "Rang Garba Nights", "", "Ahmedabad",
                "Riverfront Grounds, Ahmedabad", "2026-10-17", "Garba",
                "An unforgettable night of music, tradition and togetherness on the banks of the Sabarmati.",
                499);
    }

    String priceLabel() {
        return minPrice <= 0 ? "Free" : "From ₹" + minPrice;
    }

    String dateAndCity() {
        String cleanDate = date == null || date.isEmpty() ? "Upcoming" : date;
        return cleanDate + " • " + city;
    }
}
