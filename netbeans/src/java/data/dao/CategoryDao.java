package data.dao;

import model.Category;
import java.util.List;

public interface CategoryDao {

    public List<Category> findAll();

    public void insert(String name);

    public void delete(int id);

    public void update(int id, String newName);

    public Category find(int id);

    public Category findBySlug(String slug);
}
