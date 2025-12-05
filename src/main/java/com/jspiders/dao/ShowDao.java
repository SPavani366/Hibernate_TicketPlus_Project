package com.jspiders.dao;

import com.jspiders.entity.ShowEntity;

public interface ShowDao {
    void  addShow(ShowEntity showEntity);
    ShowEntity getShow(Long showId);
    void updateShow(Long showId);
    void deleteShow(Long showId);
}
