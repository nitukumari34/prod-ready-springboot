package com.springboot.nitu.prod_ready_feature.prod_ready_feature.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "posts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class PostEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @PrePersist
    public void beforeSave() {
    }

    @PreUpdate
    public void beforeUpdate() {
    }

    @PreRemove
    public void beforeDelete() {
    }
}