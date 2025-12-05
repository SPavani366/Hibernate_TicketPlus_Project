package com.jspiders.users;

import com.jspiders.dao.MovieDaoImpl;
import com.jspiders.dto.MovieDto;
import com.jspiders.dto.ShowDto;
import com.jspiders.entity.AuditoriumEntity;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import com.jspiders.enums.ShowStatus;
import com.jspiders.service.AuditoriumServiceImpl;
import com.jspiders.service.MovieServiceImpl;
import com.jspiders.service.ShowServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AdminServiceImpl implements AdminService {
    private Scanner sc1 = new Scanner(System.in);
    @Override
    public void createMovie() {
        System.out.println("Admin ADD Movie");

        try{
            MovieServiceImpl movieService = new MovieServiceImpl();

            MovieDto movieDto = new MovieDto();

            System.out.println("Enter Movie title");
            String title = sc1.next();
            movieDto.setTitle(title);

            System.out.println("Enter Movie certification");
            String certification = sc1.next();
            movieDto.setCertification(certification);

            System.out.println("Enter Movie duration");
            Integer duration = sc1.nextInt();
            movieDto.setDuration(duration);

            System.out.println("Enter Movie language");
            String language = sc1.next();
            movieDto.setLanguage(language);

            //default AVAILABLE on first time adding movie
            movieDto.setStatus(MovieStatus.AVAILABLE);

            movieDto.setCreatedBy(301l);

            System.out.println();
            System.out.println("*********Verify movie details*********");
            System.out.println(movieDto);
            System.out.println("*********Verify movie details*********");
            System.out.println();

            movieService.addMovie(movieDto);

            System.out.println("Movie created successfully");
        }
        catch(Exception e){
            System.err.println("ERROR!! while creating movie");
            e.printStackTrace();
        }
    }

    @Override
    public void createShow() {
        System.out.println("Admin ADD Show");
        try {
            AuditoriumServiceImpl auditoriumService = new AuditoriumServiceImpl();
            MovieServiceImpl movieService = new MovieServiceImpl();

            ShowServiceImpl showService = new ShowServiceImpl();

            ShowDto showDto = new ShowDto();

            List<AuditoriumEntity> auditoriumsList = auditoriumService.getAllAuditoriums();
            for(int i = 0; i < auditoriumsList.size(); i++){
                AuditoriumEntity auditoriumEntity = auditoriumsList.get(i);
                System.out.println(auditoriumEntity);
            }

            System.out.println("Select auditorium id");
            Long audiId =  sc1.nextLong();

            List<MovieEntity> moviesList = movieService.getAllMovies();
            for(int i = 0; i < moviesList.size(); i++){
                MovieEntity movieEntity = moviesList.get(i);
                System.out.println(movieEntity);
            }

            System.out.println("Select movie id");
            Long movieId =  sc1.nextLong();

            showDto.setShowStatus(ShowStatus.OPEN);
            showDto.setShowTime(LocalDate.now());
            showDto.setEndDate(LocalDate.now());

            showService.addShow(audiId, movieId, showDto);
        }
        catch (Exception e){
            System.err.println("ERROR!! while creating show");
            e.printStackTrace();
        }
    }
}
