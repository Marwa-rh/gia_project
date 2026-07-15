package com.gia.modele;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 500) private String message;
    private LocalDateTime dateCreation;
    private boolean lu;

    private Long destinataireUserId;
    @Enumerated(EnumType.STRING) private Role destinataireRole;
    @Enumerated(EnumType.STRING) private Specialite destinataireSpecialite;

    public Notification() {}

    public Long getId() { return id; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime d) { this.dateCreation = d; }
    public boolean isLu() { return lu; }
    public void setLu(boolean lu) { this.lu = lu; }
    public Long getDestinataireUserId() { return destinataireUserId; }
    public void setDestinataireUserId(Long v) { this.destinataireUserId = v; }
    public Role getDestinataireRole() { return destinataireRole; }
    public void setDestinataireRole(Role v) { this.destinataireRole = v; }
    public Specialite getDestinataireSpecialite() { return destinataireSpecialite; }
    public void setDestinataireSpecialite(Specialite v) { this.destinataireSpecialite = v; }
}
