package ru.gl.ms_cs.dto.user;

public class UserDto {
    private Long id;
    private String login;
    private String longName;
    private String email;
    private String password;
    private boolean active;
    private String roleName; // только имя роли

    public UserDto() {
    }

    public UserDto(Long id, String login, String longName, String email, String password, boolean active, String roleName) {
        this.id = id;
        this.login = login;
        this.longName = longName;
        this.email = email;
        this.password = password;
        this.active = active;
        this.roleName = roleName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
