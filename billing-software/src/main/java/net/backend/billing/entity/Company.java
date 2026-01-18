package net.backend.billing.entity;
import java.sql.Timestamp;
import java.util.List;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Company")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "company_id", nullable = false, updatable = false)
    private Long companyId;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

     @Column(name = "name", nullable = false,length = 200)
    private String name;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Column(name = "gst_number", length = 50)
    private String gstNumber;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Timestamp createdAt;

    // /* 
     @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Client> clients;
    
    // Constructor for mapping from DTO
    public Company(Long companyId, String name, String address, String gstNumber, String phone, String email, User user) {
        this.companyId = companyId;
        this.name = name;
        this.address = address;
        this.gstNumber = gstNumber;
        this.phone = phone;
        this.email = email;
        this.user = user;
    }
    
    // */
    
}
