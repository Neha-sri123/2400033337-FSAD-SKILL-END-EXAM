package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import java.time.LocalDate;

public class ClientDemo {

    public static void main(String[] args) {

        // Build SessionFactory from hibernate.cfg.xml
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        Session insertSession = sessionFactory.openSession();
        Transaction insertTx = insertSession.beginTransaction();

        Shipment shipment = new Shipment();
        shipment.setName("Express Cargo A1");
        shipment.setShipmentDate(LocalDate.of(2024, 6, 15));
        shipment.setStatus("In Transit");
        shipment.setOrigin("Hyderabad");
        shipment.setDestination("Mumbai");

        insertSession.persist(shipment);
        insertTx.commit();
        insertSession.close();

        System.out.println("Shipment Record Inserted Successfully. ID = " + shipment.getId());

      
        int shipmentIdToDelete = shipment.getId();

        Session deleteSession = sessionFactory.openSession();
        Transaction deleteTx = deleteSession.beginTransaction();

        String hql = "delete from Shipment where id = :sid";
        MutationQuery deleteQuery = deleteSession.createMutationQuery(hql);
        deleteQuery.setParameter("sid", shipmentIdToDelete);
        int rowsDeleted = deleteQuery.executeUpdate();

        deleteTx.commit();
        deleteSession.close();

        if (rowsDeleted > 0) {
            System.out.println("Shipment Record Deleted Successfully. Rows Affected = " + rowsDeleted);
        } else {
            System.out.println("No Shipment Record Found with ID = " + shipmentIdToDelete);
        }

      
        sessionFactory.close();
    }
}
