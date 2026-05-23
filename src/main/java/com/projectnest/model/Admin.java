package com.projectnest.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin_table")
public class Admin {

    @Id
    @Column(name = "admin_username", length = 50)
    private String username;

    @Column(name = "admin_password", length = 225, nullable = false)
    private String password;

    // --- Getters and Setters ---
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
   @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Admin)) return false;
    Admin admin = (Admin) o;
    return username != null && username.equals(admin.username);
}

@Override
public int hashCode() {
    return username != null ? username.hashCode() : 0;
}


}
