package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

@Entity
//@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Collection de CartItem (ligne de commande ! chacune contient Article, et Quantité
    @ToString.Exclude
    @OneToMany(mappedBy = "cart")
    private Collection<CartItem> items;
}

