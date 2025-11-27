package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @Column(name = "long_name", nullable = false, length = 255)
    private String longName;

    @Column(name = "login", nullable = false, length = 50)
    private String login;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Column(name = "is_active")
    private boolean active;

    @Column(name = "push_allowed", nullable = false)
    private Boolean pushAllowed;

    @Column(name = "telegram_allowed", nullable = false)
    private Boolean telegramAllowed;

    @Column(name = "email_allowed", nullable = false)
    private Boolean emailAllowed;

    public User() {
    }

    public User(User u) {
        this.id = u.getId();
        this.role = u.getRole();
        this.longName = u.getLongName();
        this.login = u.getLogin();
        this.password = u.getPassword();
        this.email = u.getEmail();
        this.active = u.isActive();
        this.pushAllowed = u.isPushAllowed();
        this.telegramAllowed = u.isTelegramAllowed();
        this.emailAllowed = u.isEmailAllowed();
    }

    public User(
            Long id,
            Role role,
            String longName,
            String login,
            String password,
            String email,
            boolean active,
            boolean pushAllowed,
            boolean telegramAllowed,
            boolean emailAllowed) {
        this.id = id;
        this.role = role;
        this.longName = longName;
        this.login = login;
        this.password = password;
        this.email = email;
        this.active = active;
        this.pushAllowed = pushAllowed;
        this.telegramAllowed = telegramAllowed;
        this.emailAllowed = emailAllowed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getLongName() {
        return longName;
    }

    public void setLongName(String longName) {
        this.longName = longName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean isPushAllowed() {
        return pushAllowed;
    }

    public void setPushAllowed(Boolean pushAllowed) {
        this.pushAllowed = pushAllowed;
    }

    public Boolean isTelegramAllowed() {
        return telegramAllowed;
    }

    public void setTelegramAllowed(Boolean telegramAllowed) {
        this.telegramAllowed = telegramAllowed;
    }

    public Boolean isEmailAllowed() {
        return emailAllowed;
    }

    public void setEmailAllowed(Boolean emailAllowed) {
        this.emailAllowed = emailAllowed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", longName='" + longName + '\'' +
                ", email='" + email + '\'' +
                ", login='" + login + '\'' +
                '}';
    }
}
