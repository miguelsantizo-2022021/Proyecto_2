package com.Metro.org.service;

import com.Metro.org.entity.Personal;
import java.util.List;
import java.util.Optional;

public interface PersonalService {
    List<Personal> getAllPersonal();
    Personal getPersonalById(Integer id);
    Personal savePersonal(Personal personal);
    Personal updatePersonal(Integer id, Personal personal);
    void deletePersonal(Integer id);
    Optional<Personal> findByEmail(String email);
}