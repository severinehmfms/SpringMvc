package fr.fms.SpringStockMvc.dao;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findById(double id);

    List<Category> findAllByOrderByIdAsc();

    List<Category> findAllByOrderByNameAsc();

    List<Category> findAllByOrderByNameDesc();


}
