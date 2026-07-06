package jpa.java.learn.jpalearn.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Subjects {

    @Id
    int subid ;

    String subname;


    Proffessor proffessor;

    @ManyToMany
    List<Student> studentList;

}
