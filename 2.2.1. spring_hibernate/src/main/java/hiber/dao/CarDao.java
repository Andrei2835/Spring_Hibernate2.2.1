package hiber.dao;

import hiber.model.Car;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public abstract class CarDao {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Car car) {
        sessionFactory.getCurrentSession().save(car);
    }

    public List<Car> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Car", Car.class)
                .list();
    }

    public Car findById(Long id) {
        return sessionFactory.getCurrentSession().get(Car.class, id);
    }

    public void update(Car car) {
        sessionFactory.getCurrentSession().update(car);
    }

    public void delete(Car car) {
        sessionFactory.getCurrentSession().delete(car);
    }

    public abstract void add(Car car);

    @SuppressWarnings("unchecked")
    public abstract List<Car> listCars();

    public SessionFactory getSessionFactory() {
        return null;
    }
}