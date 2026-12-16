package org.example.dao;

import org.example.model.Customer;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class CustomerDAO {

    public void save(Customer c) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(c);
            tx.commit();
        }
    }

    public void update(Customer c) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.merge(c);
            tx.commit();
        }
    }

    public void delete(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            Customer c = s.get(Customer.class, id);
            if (c != null) s.remove(c);
            tx.commit();
        }
    }

    public Customer findById(String id) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.get(Customer.class, id);
        }
    }

    public List<Customer> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Customer order by customerId", Customer.class).list();
        }
    }

    public List<Customer> search(String keyword) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            String q = "%" + keyword.toLowerCase() + "%";
            return s.createQuery(
                            "from Customer c where lower(c.customerId) like :q " +
                                    "or lower(c.name) like :q or c.phone like :q", Customer.class)
                    .setParameter("q", q).list();
        }
    }

    // ⬇️ අලුතෙන් එකතු කළා
    public long count() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("select count(*) from Customer", Long.class).uniqueResult();
        }
    }
}