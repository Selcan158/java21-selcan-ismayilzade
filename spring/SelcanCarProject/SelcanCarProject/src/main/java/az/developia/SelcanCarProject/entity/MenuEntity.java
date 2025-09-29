package az.developia.SelcanCarProject.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "menus")
public class MenuEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String language;

    private String keyData;

    private String valueData;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getKeyData() { return keyData; }
    public void setKeyData(String keyData) { this.keyData = keyData; }

    public String getValueData() { return valueData; }
    public void setValueData(String valueData) { this.valueData = valueData; }
}
