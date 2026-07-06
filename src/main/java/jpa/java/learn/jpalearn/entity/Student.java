package jpa.java.learn.jpalearn.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Student {

    @Id
    @OneToOne
    int id;

    String name;

    @ManyToMany
    List<Proffessor> proffessorList;

    @ManyToMany
    List<Subjects> subjectsList;
}
