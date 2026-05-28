package hr.algebra.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ProgramObrazovanja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProgramObrazovanjaID")
    private Long id;

    @Column(name = "Naziv")
    private String name;

    @Column(name = "CSVET")
    private Long csvet;

    @OneToMany(mappedBy = "programObrazovanja")
    private List<Upis> upisi = new ArrayList<>();

    public ProgramObrazovanja() {}

    public ProgramObrazovanja(String name, Long csvet) {
        this.name = name;
        this.csvet = csvet;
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

    public Long getCsvet() {
        return csvet;
    }

    public void setCsvet(Long csvet) {
        this.csvet = csvet;
    }

    public List<Upis> getUpisi() {
        return this.upisi;
    }
}
