package com.jspiders.dao;

import com.jspiders.entity.AuditoriumEntity;

public interface AuditoriumDao {
    void addAuditorium(AuditoriumEntity auditoriumEntity);
    AuditoriumEntity getAuditorium(Long audiId);
    void updateAuditorium(long audiId);
    void deleteAuditorium(Long audiId);
}
