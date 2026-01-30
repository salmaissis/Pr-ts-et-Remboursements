package dao;

import java.util.List;
import model.Remboursement;

/**
 *
 * @author isalm
 */
public interface RemboursementDAO extends IDAO<Remboursement> {
    
    List<Remboursement> findByPret(int pretId);
}
