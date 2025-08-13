package com.example.movie_catalogue.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.movie_catalogue.model.FavoriteMovie;
import com.example.movie_catalogue.model.TmdbMovie;
import com.example.movie_catalogue.repository.FavoriteMovieRepository;
import com.example.movie_catalogue.service.TmdbService;

@Controller
public class MovieController {
    private final TmdbService tmdbService;
    private final FavoriteMovieRepository favoriteRepo;

    public MovieController(TmdbService tmdbService, FavoriteMovieRepository favoriteRepo) {
        this.tmdbService = tmdbService;
        this.favoriteRepo = favoriteRepo;
    }

    @GetMapping("/")
    public String index(@RequestParam(value = "q", required = false) String q, Model model) {
        List<TmdbMovie> movies;
        if (q != null && !q.isBlank()) {
            movies = tmdbService.search(q);
            model.addAttribute("searchQuery", q);
        } else {
            movies = tmdbService.getTrending();
        }
        model.addAttribute("movies", movies);
        model.addAttribute("favorites", favoriteRepo.findAll());
        return "index";
    }

    @GetMapping("/movie/{id}")
    public String movieDetails(@PathVariable Long id, Model model) {
        Optional<TmdbMovie> opt = tmdbService.getDetails(id);
        if (opt.isEmpty()) return "redirect:/";
        model.addAttribute("movie", opt.get());
        model.addAttribute("isFavorited", favoriteRepo.existsById(id));
        return "movie";
    }

    @PostMapping("/favorite/{id}")
    public String addFavorite(@PathVariable Long id, RedirectAttributes ra) {
        Optional<TmdbMovie> opt = tmdbService.getDetails(id);
        if (opt.isPresent() && !favoriteRepo.existsById(id)) {
            TmdbMovie m = opt.get();
            FavoriteMovie f = new FavoriteMovie(m.getId(), m.getTitle(), m.getOverview(), m.getPosterPath(), m.getReleaseDate(), m.getRating());
            favoriteRepo.save(f);
            ra.addFlashAttribute("message", "Added to favorites");
        }
        return "redirect:/movie/" + id;
    }

    @PostMapping("/favorite/remove/{id}")
    public String removeFavorite(@PathVariable Long id, RedirectAttributes ra) {
        if (favoriteRepo.existsById(id)) {
            favoriteRepo.deleteById(id);
            ra.addFlashAttribute("message", "Removed from favorites");
        }
        return "redirect:/favorites";
    }

    @GetMapping("/favorites")
    public String favorites(Model model) {
        model.addAttribute("favorites", favoriteRepo.findAll());
        return "favorites";
    }
}
