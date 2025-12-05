package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class MovieDaoImpl implements MovieDao {

    @Override
    public void addMovie(MovieEntity movieEntity) {

        System.out.println("Adding movie");
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(movieEntity);

        transaction.commit();
        session.close();

        System.out.println("Session closed");
    }
    @Override
    public MovieEntity getMovie(Long movieId){
        System.out.println("Finding movie by id : " + movieId);

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class, movieId);
//        System.out.println(movieEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
        return movieEntity;
    }
    @Override
    public void updateMovie(Long movieId){
        System.out.println("Updating movie by id : " + movieId);

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class, movieId);
        movieEntity.setTitle("Movie-1A");

        session.merge(movieEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }
    @Override
    public void deleteMovie(Long movieId){
        System.out.println("Deleting movie by id : " + movieId);

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class, movieId);
        session.remove(movieEntity);

        transaction.commit();
        session.close();
        System.out.println("Session closed");
    }

    @Override
    public List<MovieEntity> getAllMovies() {
        System.out.println("Finding All Movies");

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        List<MovieEntity> movieEntities = session.createQuery("from MovieEntity").list();

        transaction.commit();
        session.close();
        System.out.println("Session closed");
        return movieEntities;
    }

    @Override
    public List<MovieEntity> getMovieByStatus(MovieStatus movieStatus) {
        System.out.println("Finding Movies by status : " + movieStatus);

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        String getMovieByStatus = "FROM MovieEntity movie WHERE movie.status = :status";

        Query<MovieEntity> query = session.createQuery(getMovieByStatus,MovieEntity.class);
        query.setParameter("status", movieStatus);
        List<MovieEntity> movieList = query.getResultList();

        transaction.commit();
        session.close();
        System.out.println("Session closed");

        return  movieList;
    }

    @Override
    public MovieEntity getMovieByTitle(String title) {
        System.out.println("Finding Movies by title : " + title);

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        String getMovieByTitle = "FROM MovieEntity movie WHERE movie.title = :title";
        Query<MovieEntity> query = session.createQuery(getMovieByTitle,MovieEntity.class);
        query.setParameter("title", title);

        MovieEntity movieEntity = query.uniqueResult();

        transaction.commit();
        session.close();
        System.out.println("Session closed");

        return movieEntity;
    }
}
