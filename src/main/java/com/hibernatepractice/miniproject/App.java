package com.hibernatepractice.miniproject;


import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entity.Author;
import com.hibernate.entity.Books;

public class App {

    public static void main(String[] args) {

        System.out.println("Project Started!!");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter author id: ");
        int aid = sc.nextInt();

        // Fetch author using user input
        Author author = session.get(Author.class, aid);

        if (author != null) {
            System.out.println("Author Name: " + author.getAname());

            System.out.println("Books written:");
            for (Books b : author.getBooks()) {
                System.out.println(b.getBid() + " - " + b.getBname()+ " - " + b.getBgenre()+ " - " + b.getBprice());
            }
        } else {
            System.out.println("Author with ID " + aid + " not found.");
        }

        session.close();
        factory.close();
        sc.close();
    }
}
