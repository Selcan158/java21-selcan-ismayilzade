package az.developia.ecommers_Selcan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "authorities")
public class AuthorityEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false) 
    private UserEntity user;

    @Column(nullable = false, length = 50)
    private String authority;
    public AuthorityEntity() {
    }

    public AuthorityEntity(Long id, UserEntity user, String authority) {
        this.id = id;
        this.user = user;
        this.authority = authority;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UserEntity getUser() { return user; }
    public void setUser(UserEntity user) { this.user = user; }

    public String getAuthority() { return authority; }
    public void setAuthority(String authority) { this.authority = authority; }
}
