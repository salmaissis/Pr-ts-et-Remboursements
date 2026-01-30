package dao;

import java.util.List;
import model.Pret;

/**
 * 
 * @author isalm
 */
public interface PretDAO extends IDAO<Pret> {
    
    List<Pret> findNonRembourses();
    
    double getEncoursClient(int clientId);
}
