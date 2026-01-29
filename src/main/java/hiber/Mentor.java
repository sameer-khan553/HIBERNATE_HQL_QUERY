package hiber;

import javax.persistence.*;

@Entity
@Table
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;


    String name;
    int age;
    String gender;
    String subject;
    int experience;

    @Override
    public String toString() {
        return "Mentor{" +
                "age=" + age +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", subject='" + subject + '\'' +
                ", experience=" + experience +
                '}';
    }
}
