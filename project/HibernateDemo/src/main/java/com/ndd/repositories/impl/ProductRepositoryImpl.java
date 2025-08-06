/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndd.repositories.impl;

import com.ndd.HibernateDemo.HibernateUtils;
import com.ndd.pojo.Product;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;

/**
 *
 * @author admin
 */
public class ProductRepositoryImpl {

    private static final int PAGE_SIZE = 6;

    public List<Product> getProducts(Map<String, String> params) {
        try (Session session = HibernateUtils.getFactory().openSession()) {
            CriteriaBuilder b = session.getCriteriaBuilder();
            CriteriaQuery<Product> q = b.createQuery(Product.class);
            Root root = q.from(Product.class);
            q.select(root);

            if (params != null) {

                List<Predicate> predicates = new ArrayList<>();

                String kw = params.get("kw");
                if (kw != null && !kw.isEmpty()) {
                    predicates.add(b.like(root.get("name"), String.format("%%%s%%", kw)));
                }

                String fromPriceStr = params.get("fromPrice");
                if (fromPriceStr != null && !fromPriceStr.isEmpty()) {
                    Double fromPrice = Double.valueOf(fromPriceStr);
                    predicates.add(b.greaterThanOrEqualTo(root.get("price"), fromPrice));
                }

                String toPriceStr = params.get("toPrice");
                if (toPriceStr != null && !toPriceStr.isEmpty()) {
                    Double toPrice = Double.valueOf(toPriceStr);
                    predicates.add(b.lessThanOrEqualTo(root.get("price"), toPrice));
                }

                String cateIdStr = params.get("cateId");
                if (cateIdStr != null && !cateIdStr.isEmpty()) {
                    int cateId = Integer.parseInt(cateIdStr);
                    predicates.add(b.equal(root.get("categoryId").get("id"), cateId));
                }

                q.where(predicates);

                String orderBy = params.get("orderBy");
                if (orderBy != null && !orderBy.isEmpty()) {
                    q.orderBy(b.desc(root.get(orderBy)));
                }

            }

            Query query = session.createQuery(q);

            if (params != null) {
                String pageStr = params.getOrDefault("page", "1");
                int page = Integer.parseInt(pageStr);
                int pageSize = PAGE_SIZE;
                query.setMaxResults(pageSize);
                query.setFirstResult((page - 1) * pageSize);
            }

            return query.getResultList();
        }
    }

    public void addOrUpdate(Product p) {
        try (Session session = HibernateUtils.getFactory().openSession()) {
            session.getTransaction().begin();
            if (p.getId() != null) {
                session.merge(p);
            }
            else {
                session.persist(p);
            }
            session.getTransaction().commit();
        }
    }
}
