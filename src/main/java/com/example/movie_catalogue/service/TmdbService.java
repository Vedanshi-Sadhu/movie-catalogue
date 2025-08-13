package com.example.movie_catalogue.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.example.movie_catalogue.model.TmdbMovie;

@Service
public class TmdbService {
    private final RestTemplate restTemplate;
    private final String apiKey;
    private final String tmdbBase = "https://api.themoviedb.org/3";

    public TmdbService(RestTemplate restTemplate, @Value("${tmdb.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public List<TmdbMovie> getTrending() {
        String url = UriComponentsBuilder.fromUriString(tmdbBase + "/trending/movie/week")
                .queryParam("api_key", apiKey)
                .toUriString();
        Map<?, ?> resp = restTemplate.getForObject(url, Map.class);
        return parseResults(resp);
    }

    public List<TmdbMovie> search(String query) {
        String url = UriComponentsBuilder.fromUriString(tmdbBase + "/search/movie")
                .queryParam("api_key", apiKey)
                .queryParam("query", query)
                .toUriString();
        Map<?, ?> resp = restTemplate.getForObject(url, Map.class);
        return parseResults(resp);
    }

    public Optional<TmdbMovie> getDetails(Long id) {
        String url = UriComponentsBuilder.fromUriString(tmdbBase + "/movie/" + id)
                .queryParam("api_key", apiKey)
                .toUriString();
        Map<?, ?> rawResp = restTemplate.getForObject(url, Map.class);
        if (rawResp == null) return Optional.empty();

        @SuppressWarnings("unchecked")
        Map<String, Object> resp = (Map<String, Object>) rawResp;

        TmdbMovie m = mapToMovie(resp);
        return Optional.of(m);
    }

    // Helpers
    @SuppressWarnings("unchecked")
    private List<TmdbMovie> parseResults(Map<?, ?> resp) {
        if (resp == null) return Collections.emptyList();
        Object results = resp.get("results");
        if (!(results instanceof List)) return Collections.emptyList();
        List<Map<String, Object>> list = (List<Map<String, Object>>) results;
        List<TmdbMovie> movies = new ArrayList<>();
        for (Map<String, Object> item : list) {
            movies.add(mapToMovie(item));
        }
        return movies;
    }

    private TmdbMovie mapToMovie(Map<String, Object> item) {
        TmdbMovie m = new TmdbMovie();
        m.setId(((Number) item.getOrDefault("id", 0)).longValue());
        m.setTitle((String) item.getOrDefault("title", item.getOrDefault("name", "")));
        m.setOverview((String) item.getOrDefault("overview", ""));
        m.setPosterPath((String) item.getOrDefault("poster_path", ""));
        Object release = item.getOrDefault("release_date", item.getOrDefault("first_air_date", ""));
        m.setReleaseDate(release != null ? release.toString() : "");
        Object vote = item.getOrDefault("vote_average", 0);
        m.setRating(Double.parseDouble(String.valueOf(vote)));
        return m;
    }
}
