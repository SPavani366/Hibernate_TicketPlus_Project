package com.jspiders.service;

import com.jspiders.dto.ShowDto;

public interface ShowService {
    void addShow(Long audiId, Long movieId, ShowDto showDto);
}
