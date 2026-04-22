package com.session13.ex05.dao;

import com.session13.ex05.model.Prescription;
import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PrescriptionDAO {
    @Autowired
    private SessionFactory sessionFactory;

    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription", Prescription.class)
                .list();
    }

    public List<Prescription> findByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Prescription p WHERE p.patientCode = :code", Prescription.class)
                .setParameter("code", code)
                .list();
    }

    public void save(Prescription p) {
        sessionFactory.getCurrentSession().merge(p);
    }
}