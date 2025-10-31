package az.developia.ecommers_Selcan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "authorities")
public class AuthorityEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String authority;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getAuthority() {return authority;}
    public void setAuthority(String authority) {this.authority = authority;}
    public UserEntity getUser() {return user;}
    public void setUser(UserEntity user) {this.user = user;}
}
