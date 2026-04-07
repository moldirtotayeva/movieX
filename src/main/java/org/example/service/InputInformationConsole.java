package org.example.service;

import org.example.dto.MovieByYear;
import org.example.entity.Actor;
import org.example.entity.Director;
import org.example.entity.Movie;

import java.util.List;
import java.util.Scanner;

public class InputInformationConsole {
    Scanner scanner;

    public InputInformationConsole() {
        scanner = new Scanner(System.in);
    }

    public int printMenu(){
        System.out.println("1. Вывести фильмы на печать");
        System.out.println("2. Добавить новый фильм");
        System.out.println("3. Удалить фильм");
        System.out.println("4. Обновить данные о фильме");
        System.out.println("5. Поиск по названию");
        System.out.println("6. Поиск по имени актера");
        System.out.println("7. Поиск по имени режиссера");
        System.out.println("8. Поиск по годам");
        System.out.println("9. Вывести топ-10 фильмов");
        System.out.println("10. Выход");

        int option = Integer.parseInt(scanner.nextLine());
        return option;
    }

    public void printMovie(List<Movie> movies){
        for (Movie movie:movies){
            System.out.println(movie);
        }
    }

    public String getDirectorName(){
        System.out.println("Введите имя режиссера:");
        return scanner.nextLine();
    }

    public String getActorName(){
        System.out.println("Введите имя актера:");
        return scanner.nextLine();
    }

    public String getFilmName(){
        System.out.println("Введите имя актера:");
        return scanner.nextLine();
    }

    public MovieByYear getYears(){
        MovieByYear movieByYear = new MovieByYear();

        System.out.println("Введите начальный год:");
        int startYear = Integer.parseInt(scanner.nextLine());
        movieByYear.setStartYear(startYear);

        System.out.println("Введите конечный год:");
        int endYear = Integer.parseInt(scanner.nextLine());
        movieByYear.setEndYear(endYear);
        return movieByYear;
    }

    public Integer chooseMovieForDelete(){
        System.out.println("Введите ID фильма для удаления:");
        return Integer.parseInt(scanner.nextLine());
    }

    public Movie addMovie(){
        Movie movie = new Movie();
        getInformationAboutMovie(movie);
        getNewActorAndDirector(movie);
        return movie;
    }

    private void getInformationAboutMovie(Movie movie){
        System.out.println("Введите имя для фильма:");
        movie.setName(scanner.nextLine());
        System.out.println("Введите год фильма:");
        movie.setYear(Integer.parseInt(scanner.nextLine()));
        System.out.println("Введите рейтинг фильма:");
        movie.setRating(Double.parseDouble(scanner.nextLine()));
        System.out.println("Введите количество на складе:");
        movie.setCount(Integer.parseInt(scanner.nextLine()));
    }

    private void getNewActorAndDirector(Movie movie){
        while (true){
            System.out.println("Введите имя и фамилию режиссера или end для завершения ввода:");
            String input = scanner.nextLine();
            if (input.equals("end")){
                break;
            }
            String[] data = input.split(" ");
            Director director = new Director();
            director.setName(data[0]);
            director.setSurname(data[1]);
            director.setMovie(movie);
            movie.getDirectors().add(director);
        }

        while (true){
            System.out.println("Введите имя и фамилию актера или end для завершения ввода:");
            String input = scanner.nextLine();
            if (input.equals("end")){
                break;
            }
            String[] data = input.split(" ");
            Actor actor = new Actor();
            actor.setName(data[0]);
            actor.setSurname(data[1]);
            actor.setMovie(movie);
            movie.getActors().add(actor);
        }
    }

    public Integer chooseMovieForUpdate(){
        System.out.println("Введите ID фильма для редактирования:");
        return Integer.parseInt(scanner.nextLine());
    }

    public void updateMovie(Movie movie){
        getInformationAboutMovie(movie);
        editExistingActorAndDirector(movie);
    }

    private void editExistingActorAndDirector(Movie movie){
        for (Actor actor : movie.getActors()){
            System.out.println("Введите новое имя и фамилию актера:");
            String input = scanner.nextLine();
            String[] data = input.split(" ");
            actor.setName(data[0]);
            actor.setSurname(data[1]);
        }
        for (Director director : movie.getDirectors()){
            System.out.println("Введите новое имя и фамилию режиссера:");
            String input = scanner.nextLine();
            String[] data = input.split(" ");
            director.setName(data[0]);
            director.setSurname(data[1]);
        }
    }
}

