package com.jspiders.dao;

import com.jspiders.config.DBConfig;
//import com.jspiders.dto.MovieDto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Scanner;

public class MovieDaoImpl implements MovieDao {
    @Override
    public void addMovie(MovieEntity movieEntity)//create
    {
        System.out.println("Adding Movie");

        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        session.persist(movieEntity);

        transaction.commit();

        session.close();
    }

    @Override
    public List<MovieEntity> getMovieByStatus(MovieStatus status) {
       System.out.println("get the status:"+status);
       Session session=DBConfig.getSession();
       Transaction transaction= session.beginTransaction();
        Scanner sc =new Scanner(System.in);

        String findByStatusHQL = "FROM MovieEntity WHERE status=:status";
        Query<MovieEntity> query = session.createQuery(findByStatusHQL, MovieEntity.class);
        System.out.println("Enter Movie status");
        String movieStatus = sc.next();
        query.setParameter("status", MovieStatus.valueOf(movieStatus));
        List<MovieEntity> resultList = query.getResultList();

        transaction.commit();
        session.close();
        return resultList;

    }

    public MovieEntity getMovie(Long movieId)//read
    {
        System.out.println("Finding Movie by id : "+movieId);

        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class,movieId);

        transaction.commit();

        session.close();

        return movieEntity;
    }

    public void updateMovie(Long movieId)//update
    {
        System.out.println("Updating Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    public void deleteMovie(Long movieId)//delete
    {
        System.out.println("Deleting Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }


}