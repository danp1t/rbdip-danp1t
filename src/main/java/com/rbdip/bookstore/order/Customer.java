package com.rbdip.bookstore.order;

import jakarta.persistence.*;
import org.hibernate.annotations.BatchSize;

import static com.rbdip.bookstore.order.PriceNumberConstants.BATCH_SIZE;

@Entity
@Table(name = "customers")
@BatchSize(size = BATCH_SIZE)
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "customer_address")
    private String customerAddress;

    @Column(name = "customer_phone")
    private String customerPhone;

    public Customer(String firstName, String lastName, String customerAddress, String customerPhone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.customerAddress = customerAddress;
        this.customerPhone = customerPhone;
    }

    protected Customer() {
        // for JPA
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getFirstName() {return firstName;}

    public String getLastName() {return lastName;}
}
