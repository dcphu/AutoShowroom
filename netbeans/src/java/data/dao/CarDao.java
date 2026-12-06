package data.dao;

import model.Car;
import java.util.List;

public interface CarDao {

    public List<Car> findAll();

    public Car find(int id);

    public List<Car> filter(String category, String keyword);

    public int countFilter(String category, String keyword);

    public List<Car> filterPaged(String category, String keyword, int page, int pageSize);

    public boolean insert(Car car);

    public boolean update(Car car);

    public boolean delete(int id);
}
