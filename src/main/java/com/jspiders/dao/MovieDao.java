package com.jspiders.dao;

import com.jspiders.dto.MovieDto;
import com.jspiders.entity.MovieEntity;
import com.jspiders.enums.MovieStatus;

import java.util.List;


public interface MovieDao {

   public  void addMovie(MovieEntity movieEntity);
   List<MovieEntity> getMovieByStatus(MovieStatus status);




}
