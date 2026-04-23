package re.homework.service;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import re.homework.model.Book;

import java.util.List;

public class BookService {
SessionFactory getSessionFactory;
    public void save(Book book) {
        Session session = getSessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            session.merge(book);

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public List<Book> getAll() {
        Session session = getSessionFactory.openSession();
        try {
            return session.createQuery("from Book", Book.class).list();
        } finally {
            session.close();
        }
    }

    public Book getById(String isbn) {
        Session session = getSessionFactory.openSession();
        try {
            return session.find(Book.class, isbn);
        } finally {
            session.close();
        }
    }

    public void update(Book book) {
        Session session = getSessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            session.merge(book);

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public void delete(String isbn) {
        Session session = getSessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Book book = session.find(Book.class, isbn);
            if (book != null) {
                session.refresh(book);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}
