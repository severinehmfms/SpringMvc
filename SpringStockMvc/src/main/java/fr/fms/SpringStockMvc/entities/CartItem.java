package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
//@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Panier
    @ManyToOne
    private Cart cart;      //plusieurs cartitems sont liés à une seule cart

    //Article
    @ManyToOne
    private Article article;    //plusieurs cartitems sont liés à un seul article

    //Quantité de l'article
    @Positive(message = "La quantité doit être positive")
    private int quantity;



}
