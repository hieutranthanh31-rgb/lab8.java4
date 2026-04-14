package com.slide1.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;
import java.io.Serializable; // Nên có Serializable để lưu vào Session an toàn

@Entity
@Table(name = "users")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Id", nullable = false, unique = true)
    private String id;

    @Column(name = "Password", nullable = false)
    private String password;

    @Column(name = "FullName", nullable = false)
    private String fullName;

    @Column(name = "Email", nullable = false)
    private String email;

    @Column(name = "Admin", nullable = false)
    private boolean admin;

    @OneToMany(mappedBy = "user")
    private List<Favorite> favorites;

    // --- CONSTRUCTOR ---
    public User() {
    }

    // --- GETTERS AND SETTERS (Bắt buộc phải chuẩn để JSTL hiểu) ---
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // JSTL gọi ${user.admin} sẽ tìm đến hàm này
    public boolean getAdmin() {
        return admin;
    }

    // Hibernate thường dùng isAdmin cho kiểu boolean
    public boolean isAdmin() {
        return admin;
    }



    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public List<Favorite> getFavorites() {
        return favorites;
    }

    public void setFavorites(List<Favorite> favorites) {
        this.favorites = favorites;
    }
}