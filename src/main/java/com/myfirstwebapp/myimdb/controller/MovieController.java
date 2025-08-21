package com.myfirstwebapp.myimdb.controller;

import com.myfirstwebapp.myimdb.model.MyMoviesDetails;
import com.myfirstwebapp.myimdb.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/allmovies")
public class MovieController {

    @Autowired
    MovieService movieService;

    @GetMapping
    public List<MyMoviesDetails> getMovies(@RequestParam String movieTitle){
        List<MyMoviesDetails> myListOfMovies = new ArrayList<>();
         myListOfMovies.add(movieService.getMovie(movieTitle));
         return myListOfMovies;
    }

    @PostMapping
    public List<MyMoviesDetails> addToMyWatchList(@RequestParam String movieTitle) {
        List<MyMoviesDetails> response = new ArrayList<>();
        response.add(movieService.addToMyWatchList(movieTitle));
        return response;
    }

    @GetMapping("/mywatchlist")
    public List<MyMoviesDetails> getMyWatchList(){
       return movieService.getMyWatchList();

    }


}
