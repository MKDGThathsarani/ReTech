package org.example.dao;

import org.example.model.Invoice;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

public class InvoiceDAO {

    public void save(Invoice i) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = s.beginTransaction();
            s.persist(i);
            tx.commit();
        }
    }

    public Invoice findByRepair(String repairId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice where repairId = :r", Invoice.class)
                    .setParameter("r", repairId).uniqueResult();
        }
    }

    public List<Invoice> findAll() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Invoice order by paidAt desc", Invoice.class).list();
        }
    }

    public BigDecimal revenueToday() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            LocalDate today = LocalDate.now(ZoneId.systemDefault());
            BigDecimal sum = s.createQuery(
                    "select coalesce(sum(i.grandTotal), 0) from Invoice i where date(i.paidAt) = :d",
                    BigDecimal.class).setParameter("d", today).uniqueResult();
            return sum == null ? BigDecimal.ZERO : sum;
        }
    }
}