/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ndd.HibernateDemo;

import com.ndd.pojo.Category;
import com.ndd.pojo.Comment;
import com.ndd.pojo.OrderDetail;
import com.ndd.pojo.ProdTag;
import com.ndd.pojo.Product;
import com.ndd.pojo.SaleOrder;
import com.ndd.pojo.Tag;
import com.ndd.pojo.User;
import java.util.Properties;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

/**
 *
 * @author admin
 */
public class HibernateUtils {
    private static final SessionFactory FACTORY;
    
    static {
        Configuration configs = new Configuration();
        Properties props = new Properties();
        props.put(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
        props.put(Environment.JAKARTA_JDBC_DRIVER, "com.mysql.cj.jdbc.Driver");
        props.put(Environment.JAKARTA_JDBC_URL, "jdbc:mysql://localhost/saledb");
        props.put(Environment.JAKARTA_JDBC_USER, "root");
        props.put(Environment.JAKARTA_JDBC_PASSWORD, "root");
        props.put(Environment.SHOW_SQL, "true");
        configs.setProperties(props);
        
        configs.addAnnotatedClass(Category.class);
        configs.addAnnotatedClass(Product.class);
        configs.addAnnotatedClass(Comment.class);
        configs.addAnnotatedClass(OrderDetail.class);
        configs.addAnnotatedClass(ProdTag.class);
        configs.addAnnotatedClass(User.class);
        configs.addAnnotatedClass(SaleOrder.class);
        configs.addAnnotatedClass(Tag.class);
        
        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(configs.getProperties()).build();
        FACTORY = configs.buildSessionFactory(serviceRegistry);
        
    }
    
    public static SessionFactory getFactory() {
        return FACTORY;
    }
}
