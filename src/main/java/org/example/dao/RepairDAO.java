package org.example.dao;

import org.example.model.Repair;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class RepairDAO {

    public void save(Repair r) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(r);
            tx.commit();
        }
    }

    public void update(Repair r) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(r);
            tx.commit();
        }
    }

    public List<Repair> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Repair order by receivedDate desc", Repair.class).list();
        }
    }

    // ⬇️ අලුතෙන් එකතු කළා (Reports සඳහා)
    public long countByStatus(String status) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select count(*) from Repair where status = :st", Long.class)
                    .setParameter("st", status).uniqueResult();
        }
    }
}