/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndd.repositories.impl;

import com.ndd.HibernateDemo.HibernateUtils;
import com.ndd.pojo.Category;
import jakarta.persistence.Query;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author admin
 */
public class CategoryRepositoryImpl {
    public List<Category> getCategories() {
        try(Session session = HibernateUtils.getFactory().openSession()) {
            Query q = session.createQuery("FROM Category", Category.class);
            return q.getResultList();
        }
    }
    
    public Category getCategoryById(int id) {
        try(Session session = HibernateUtils.getFactory().openSession()) {
            return session.find(Category.class, id);
        }
    }
}
