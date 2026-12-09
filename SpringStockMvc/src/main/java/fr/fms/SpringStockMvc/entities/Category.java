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
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ToString.Exclude
    @OneToMany(mappedBy = "category")
    private Collection<Article> articles;   //Une catégorie est liée à plusieurs articles
}
