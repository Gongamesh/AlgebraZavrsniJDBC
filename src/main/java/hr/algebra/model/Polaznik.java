package hr.algebra.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Polaznik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPolaznik")
    private Integer id;

    @Column(name = "Ime", length = 100)
    private String name;

    @Column(name = "Prezime", length = 100)
    private String surname;

    @OneToMany(mappedBy = "polaznik")
    private List<Upis> upisi = new ArrayList<>();

    public Polaznik() {}

    public Polaznik(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public Integer getId() {
        return this.id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public List<Upis> getUpisi() {
        return this.upisi;
    }
}
