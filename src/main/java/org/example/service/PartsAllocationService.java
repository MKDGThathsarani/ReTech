package org.example.service;

import org.example.model.RepairPart;
import org.example.model.SparePart;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.util.List;

public class PartsAllocationService {

    public void confirmAllocation(List<RepairPart> allocations) {
        if (allocations == null || allocations.isEmpty()) {
            throw new IllegalArgumentException("No parts to allocate");
        }

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            for (RepairPart rp : allocations) {
                SparePart p = session.get(SparePart.class, rp.getPartId());
                if (p == null) {
                    throw new IllegalArgumentException("Part not found: " + rp.getPartId());
                }
                if (p.getStockQty() < rp.getQty()) {
                    throw new IllegalStateException("Insufficient stock for " + p.getName());
                }

                p.setStockQty(p.getStockQty() - rp.getQty());
                session.merge(p);
                session.persist(rp);
            }

            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public BigDecimal calculateTotal(List<RepairPart> allocations) {
        return allocations.stream()
                .map(RepairPart::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}