package org.example.dao;


import org.example.dto.MovieByYear;
import org.example.entity.Movie;

import java.util.List;

public class MovieDao extends EntityDao<Movie>{
    @Override
    public Movie getById(int id) {
        return em.find(Movie.class, id);
    }

    @Override
    public List<Movie> getAll() {
        return em.createQuery("from Movie", Movie.class).getResultList();
    }

    public List<Movie> getTop10(){
        List<Movie> movies = em.createQuery("from Movie m order by m.rating desc", Movie.class)
                .setMaxResults(10)
                .getResultList();
        return movies;
    }

    public List<Movie> filterByDirector(String directorName){
        List<Movie> movies = em
                .createQuery("from Movie m left join fetch m.directors d where d.name = :directorName", Movie.class)
                .setParameter("directorName", directorName)
                .getResultList();
        return movies;
    }

    public List<Movie> filterByActor(String actorName){
        List<Movie> movies = em
                .createQuery("from Movie m left join fetch m.actors a where a.name = :actorName", Movie.class)
                .setParameter("actorName", actorName)
                .getResultList();
        return movies;
    }

    public List<Movie> getByName(String movieName){
        List<Movie> movies = em.createQuery("from Movie m where m.name = :movieName", Movie.class)
                .setParameter("movieName", movieName).getResultList();
        return movies;
    }

    public List<Movie> filterByYear(MovieByYear movieByYear){
        List<Movie> movies = em.createQuery("from Movie m where m.year between :start and :end", Movie.class)
                .setParameter("start", movieByYear.getStartYear())
                .setParameter("end", movieByYear.getEndYear())
                .getResultList();
        return movies;
    }
}

