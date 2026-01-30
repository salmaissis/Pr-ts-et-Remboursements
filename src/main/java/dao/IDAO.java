package dao;

import java.util.List;

/**
 * 
 * @author isalm
 */
public interface IDAO<T> {
    
    void create(T entity);
  
    T findById(int id);
    
    List<T> findAll();
    
    void update(T entity);
    
    void delete(int id);
}
