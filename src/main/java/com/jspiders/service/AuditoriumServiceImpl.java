package com.jspiders.service;

import com.jspiders.dao.AuditoriumDaoImpl;
import com.jspiders.entity.AuditoriumEntity;

import java.util.List;

public class AuditoriumServiceImpl implements AuditoriumService{
    private AuditoriumDaoImpl auditoriumDao = new AuditoriumDaoImpl();
    @Override
    public List<AuditoriumEntity> getAllAuditoriums() {
        return auditoriumDao.getAllAuditorium();
    }
}
