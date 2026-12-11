package org.example.service;

import org.example.model.RepairPart;
import org.example.model.SparePart;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PartsAllocationService {

    public void confirmAllocation(List<RepairPart> allocations) {
        if (allocations == null || allocations.isEmpty()) return;

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            for (RepairPart rp : allocations) {
                SparePart p = session.get(SparePart.class, rp.getPartId());
                if (p == null) throw new RuntimeException("Part not found: " + rp.getPartId());
                if (p.getStockQty() < rp.getQty())
                    throw new RuntimeException("Insufficient stock for " + p.getName());

                // Stock එක අඩු කිරීම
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
}