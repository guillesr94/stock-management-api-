package com.stock.stock_api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;



    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;




    public Category (Long id,String name){
        this.id=id;
        this.name=name;
    }

    public Category(){}

    public void setId(Long id){
        this.id= id;
    }

    public Long getId(){
        return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }


}
