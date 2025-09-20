package com.example.product_service.entity;

import com.example.product_service.config.IdGenerator;
import jakarta.persistence.*;
import lombok.*;


import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Category {
    @Id
    private String categoryId;
    private String name;
    private String description;

    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL)
    private List<Product> products;

   @PrePersist
    public void generateId(){
        if(this.categoryId == null){
            this.categoryId ="cat-"+String.format("%05d", IdGenerator.generateCategoryId());
        }
    }


}
