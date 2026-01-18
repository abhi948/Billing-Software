package net.backend.billing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id", nullable = false, updatable = false)
    private Long clientId;

    @Column(name = "company_id", nullable = false)
    private Integer companyId;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "gst_number", length = 50)
    private String gstNumber;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Timestamp createdAt;

    // /*  
     @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    // Constructor for mapping from DTO
    public Client(Long clientId, String name, String address, String gstNumber, String email, String phone, Company company) {
        this.clientId = clientId;
        this.name = name;
        this.address = address;
        this.gstNumber = gstNumber;
        this.email = email;
        this.phone = phone;
        this.company = company;
    }
    // */

}
