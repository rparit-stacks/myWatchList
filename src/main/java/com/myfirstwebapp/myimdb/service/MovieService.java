package com.myfirstwebapp.myimdb.service;


import com.myfirstwebapp.myimdb.DTO.Root;
import com.myfirstwebapp.myimdb.Repository.MovieRepository;
import com.myfirstwebapp.myimdb.model.MyMoviesDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    @Autowired
    MovieRepository movieRepository;

    @Value("${movie.api.url}")
    private String apiUrl;

   RestTemplate restTemplate = new RestTemplate();

    public MyMoviesDetails getMovie(String movieTitle) {
        String url = apiUrl + movieTitle;
        Root root = restTemplate.getForObject(url, Root.class);


        assert root != null;
        if(root.getResponse().equalsIgnoreCase("true")){
            return new MyMoviesDetails( root.title,
                    root.year, root.rated, root.released, root.runtime,
                    root.genre, root.director, root.language, root.country);

        }

        return null;

        }

    public MyMoviesDetails addToMyWatchList(String movieTitle) {
        String url = apiUrl + movieTitle;
        Root root = restTemplate.getForObject(url, Root.class);
        assert root != null;
        return movieRepository.save(new MyMoviesDetails( root.title,
                root.year, root.rated, root.released, root.runtime,
                root.genre, root.director, root.language, root.country));

    }

    public List<MyMoviesDetails> getMyWatchList() {

        return movieRepository.findAll();
    }
}
