package az.developia.SelcanCarProject.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    private String username;

    private String password;

    @Column(columnDefinition = "INT")
    private Boolean enabled;

    private String type;

    @ManyToMany(cascade = CascadeType.DETACH)
    @JoinTable(
            name = "authorities",
            joinColumns = @JoinColumn(name = "username", referencedColumnName = "username"),
            inverseJoinColumns = @JoinColumn(name = "authority", referencedColumnName = "authority"))
    private Set<AuthorityListEntity> authorities = new HashSet<>();

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Boolean getEnabled() { return enabled; }
    public void setEnabled(Boolean enabled) { this.enabled = enabled; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Set<AuthorityListEntity> getAuthorities() { return authorities; }
    public void setAuthorities(Set<AuthorityListEntity> authorities) { this.authorities = authorities; }
}
