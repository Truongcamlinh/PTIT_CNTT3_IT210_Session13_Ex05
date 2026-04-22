package com.session13.ex05.dao;

import com.session13.ex05.model.Medicine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class MedicineRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {

        String hql = "FROM Medicine m WHERE m.expiryDate < :currentDate";

        return entityManager.createQuery(hql, Medicine.class)
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}