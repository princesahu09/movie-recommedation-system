package com.reelwise.movierecommedation.controller;


import com.reelwise.movierecommedation.Service.MovieService;
import com.reelwise.movierecommedation.model.MovieMatch;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<MovieMatch>> search(@RequestParam("query") String query)
    {

        return  ResponseEntity.ok(movieService.search(query));

    }


}