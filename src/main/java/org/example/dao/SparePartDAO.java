package org.example.dao;

import org.example.model.SparePart;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class SparePartDAO {

    public void save(SparePart p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(p);
            tx.commit();
        }
    }

    public void update(SparePart p) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.merge(p);
            tx.commit();
        }
    }

    public void delete(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            SparePart p = s.get(SparePart.class, id);
            if (p != null) s.remove(p);
            tx.commit();
        }
    }

    public SparePart findById(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(SparePart.class, id);
        }
    }

    public List<SparePart> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from SparePart order by name", SparePart.class).list();
        }
    }

    // ⬇️ අලුතෙන් එකතු කළා (Reports සඳහා)
    public List<SparePart> findLowStock() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                    "from SparePart where stockQty <= reorderLevel", SparePart.class).list();
        }
    }
}