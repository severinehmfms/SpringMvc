package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Cart;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findById(double id);


}
