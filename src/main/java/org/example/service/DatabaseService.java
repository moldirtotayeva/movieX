package org.example.service;

import org.example.dao.MovieDao;
import org.example.dto.MovieByYear;
import org.example.entity.Movie;

import java.util.List;

public class DatabaseService {
    private InputInformationConsole information = new InputInformationConsole();

    public void start(){
        while (true){
            int action = information.printMenu();
            switch (action){
                case 1 -> printMovie();
                case 2 -> addMovie();
                case 3 -> deleteMovie();
                case 4 -> updateMovie();
                case 5 -> findByTitle();
                case 6 -> findByActorName();
                case 7 -> findByDirectorName();
                case 8 -> findByYear();
                case 9 -> getTop10();
                case 10 -> {
                    return;
                }
                default -> System.out.println("Неизвестый пункт меню");
            }
        }
    }

    private void getTop10(){
        try(MovieDao movieDao = new MovieDao()) {
            List<Movie> movies = movieDao.getTop10();
            information.printMovie(movies);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void findByYear(){
        try(MovieDao movieDao = new MovieDao()){
            int start = information.getStartYear();
            int end = information.getEndYear();
            List<Movie> movies = movieDao.filterByYear(new MovieByYear(start, end));
            information.printMovie(movies);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void findByDirectorName(){
        try(MovieDao movieDao = new MovieDao()){
            String directorName = information.getDirectorName();
            List<Movie> movies = movieDao.filterByDirector(directorName);
            information.printMovie(movies);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void findByActorName(){
        try(MovieDao movieDao = new MovieDao()) {
            String actorName = information.getActorName();
            List<Movie> movies = movieDao.filterByActor(actorName);
            information.printMovie(movies);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void findByTitle(){
        try(MovieDao movieDao = new MovieDao()){
            String nameFilm = information.getFilmName();
            List<Movie> movies = movieDao.getByName(nameFilm);
            information.printMovie(movies);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addMovie(){
        try(MovieDao movieDao = new MovieDao()) {
            Movie movie = information.addMovie();
            movieDao.insert(movie);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateMovie(){
        try(MovieDao movieDao = new MovieDao()) {
            Integer id = information.chooseMovieForUpdate();
            Movie movie = movieDao.getById(id);
            information.updateMovie(movie);
            movieDao.update(movie);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteMovie(){
        try(MovieDao movieDao = new MovieDao()){
            Integer id = information.chooseMovieForDelete();
            Movie movie = movieDao.getById(id);
            movieDao.delete(movie);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void printMovie(){
        try(MovieDao movieDao = new MovieDao()){
            List<Movie> movies = movieDao.getAll();
            information.printMovie(movies);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

