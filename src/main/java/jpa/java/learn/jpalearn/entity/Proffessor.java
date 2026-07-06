package jpa.java.learn.jpalearn.entity;

import jakarta.persistence.*;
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
public class Proffessor {

    @Id
    int profid;

    String title;


    @OneToMany
    List<Subjects> subjectsList;

    @ManyToMany
    List<Student> studentList;

}
