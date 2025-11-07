package ru.gl.ms_cs.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "app_dirs")
public class AppDir {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "app_id", nullable = false)
    private App app;

    @Column(name = "directory", nullable = false, length = 255)
    private String directory;

    public AppDir() {
    }

    public AppDir(AppDir a) {
        this.id = a.id;
        this.app = a.app;
        this.directory = a.directory;
    }

    public AppDir(Long id, App app, String directory) {
        this.id = id;
        this.app = app;
        this.directory = directory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public App getApp() {
        return app;
    }

    public void setApp(App app) {
        this.app = app;
    }

    public String getDirectory() {
        return directory;
    }

    public void setDirectory(String directory) {
        this.directory = directory;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AppDir appDir = (AppDir) o;
        return Objects.equals(id, appDir.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "AppDir{" +
                "id=" + id +
                ", directory='" + directory + '\'' +
                '}';
    }
}
