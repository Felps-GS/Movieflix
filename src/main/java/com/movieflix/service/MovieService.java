package com.movieflix.service;

import com.movieflix.entity.Category;
import com.movieflix.entity.Movie;
import com.movieflix.entity.Streaming;
import com.movieflix.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final CategoryService categoryService;
    private final StreamingService streamingService;

    public Movie saveMovie(Movie movie){
        List<Category> categories = this.findCategories(movie.getCategories());
        List<Streaming> streamings = this.findStreamings(movie.getStreamings());
        movie.setCategories(categories);
        movie.setStreamings(streamings);
        return movieRepository.save(movie);
    }

    public List<Movie> listAllMovie(){
        return movieRepository.findAll();
    }

    public Optional<Movie> findMoviebyId(Long id){
        return movieRepository.findById(id);
    }

    public List<Movie> findMovieByCategories(Long id){
        return movieRepository.findMovieByCategories(List.of(Category.builder().id(id).build()));
    }

    public List<Movie> findMovieByStreamings(Long id){
        return movieRepository.findMovieByStreamings(List.of(Streaming.builder().id(id).build()));
    }

    public Optional<Movie> updateMovie(Long id, Movie movie){
        Optional<Movie> byId = movieRepository.findById(id);
        if (byId.isPresent()){
            List<Category> categories = this.findCategories(movie.getCategories());
            List<Streaming> streamings = this.findStreamings(movie.getStreamings());
            Movie updateMovie = byId.get();
            updateMovie.setTitle(movie.getTitle());
            updateMovie.setDescription(movie.getDescription());
            updateMovie.setReleaseDate(movie.getReleaseDate());
            updateMovie.setRating(movie.getRating());
            updateMovie.getCategories().clear();
            updateMovie.getCategories().addAll(categories);
            updateMovie.getStreamings().clear();
            updateMovie.getStreamings().addAll(streamings);
            movieRepository.save(updateMovie);
            return Optional.of(updateMovie);
        }
        return Optional.empty();
    }

    public List<Category> findCategories(List<Category> categories){
        List<Category> categoryList = new ArrayList<>();
        categories.forEach(
                category -> {
                    categoryService.findCategoryById(category.getId()).ifPresent(categoryList::add);
                });
        return categoryList;
    }

    public List<Streaming> findStreamings(List<Streaming> streamings){
        List<Streaming> streamingList = new ArrayList<>();
        streamings.forEach(streaming -> {
            streamingService.findStreamingById(streaming.getId()).ifPresent(streamingList::add);
        });
        return streamingList;
    }

    public void deleteMovie(Long id){
        movieRepository.deleteById(id);
    }

}
