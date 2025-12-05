package com.jspiders.service;

import com.jspiders.dao.ShowDaoImpl;
import com.jspiders.dto.ShowDto;
import com.jspiders.entity.AuditoriumEntity;
import com.jspiders.entity.MovieEntity;
import com.jspiders.entity.ShowEntity;

public class ShowServiceImpl implements ShowService {
    ShowDaoImpl showDao = new ShowDaoImpl();
    @Override
    public void addShow(Long audiId, Long movieId, ShowDto showDto) {
        ShowEntity showEntity = new ShowEntity();

        showEntity.setStatus(showDto.getShowStatus());
        showEntity.setShowTime(showDto.getShowTime());
        showEntity.setEndTime(showDto.getShowTime());

        AuditoriumEntity auditoriumEntity = new AuditoriumEntity();
        auditoriumEntity.setId(audiId);
        MovieEntity movieEntity = new MovieEntity();
        movieEntity.setId(movieId);

        showEntity.setAuditorium(auditoriumEntity);
        showEntity.setMovie(movieEntity);

        showDao.addShow(showEntity);
//        System.out.println(showEntity);
    }
}
