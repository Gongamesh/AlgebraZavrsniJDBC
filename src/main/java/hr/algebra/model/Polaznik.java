package hr.algebra.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Polaznik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDPolaznik")
    private Long id;

    @Column(name = "Ime")
    private String name;

    @Column(name = "Prezime")
    private String surname;

    @OneToMany(mappedBy = "polaznik")
    private List<Upis> upisi = new ArrayList<>();

    public Polaznik() {}

    public Polaznik(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public Long getId() {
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
