package com.raybotix.eventra;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

final class EventraApi {
    static final String ORIGIN = "https://eventverse.raybotixdigital.online";
    static final String API = ORIGIN + "/api";

    interface DiscoveryCallback {
        void success(EventCard event, Bitmap banner);
        void error(String message);
    }

    static void loadFeaturedEvent(DiscoveryCallback callback) {
        new Thread(() -> {
            HttpURLConnection connection = null;
            try {
                connection = open(API + "/events/discovery?city=Ahmedabad");
                JSONObject payload = new JSONObject(read(connection));
                JSONArray items = payload.optJSONArray("featured");
                if (items == null || items.length() == 0) items = payload.optJSONArray("trending");
                if (items == null || items.length() == 0) {
                    callback.error("No published events are available.");
                    return;
                }
                EventCard event = EventCard.fromJson(items.getJSONObject(0));
                Bitmap banner = downloadBitmap(event.bannerUrl);
                callback.success(event, banner);
            } catch (Exception exception) {
                callback.error(exception.getMessage() == null ? "Unable to load events." : exception.getMessage());
            } finally {
                if (connection != null) connection.disconnect();
            }
        }, "eventra-discovery").start();
    }

    private static HttpURLConnection open(String address) throws Exception {
        HttpURLConnection connection = (HttpURLConnection) new URL(address).openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(12000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty("Accept", "application/json");
        connection.setRequestProperty("User-Agent", "EventraAndroid/1.0");
        int status = connection.getResponseCode();
        if (status < 200 || status >= 300) throw new IllegalStateException("Eventra API returned " + status);
        return connection;
    }

    private static String read(HttpURLConnection connection) throws Exception {
        StringBuilder result = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                connection.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) result.append(line);
        }
        return result.toString();
    }

    private static Bitmap downloadBitmap(String address) {
        if (address == null || address.isEmpty()) return null;
        try {
            URL url = new URL(address.startsWith("/") ? ORIGIN + address : address);
            try (InputStream stream = new BufferedInputStream(url.openStream())) {
                return BitmapFactory.decodeStream(stream);
            }
        } catch (Exception ignored) {
            return null;
        }
    }
}
