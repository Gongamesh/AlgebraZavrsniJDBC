package hr.algebra.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ProgramObrazovanja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProgramObrazovanjaID")
    private Integer id;

    @Column(name = "Naziv", length = 100)
    private String name;

    @Column(name = "CSVET")
    private Integer csvet;

    @OneToMany(mappedBy = "programObrazovanja")
    private List<Upis> upisi = new ArrayList<>();

    public ProgramObrazovanja() {}

    public ProgramObrazovanja(String name, Integer csvet) {
        this.name = name;
        this.csvet = csvet;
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

    public Integer getCsvet() {
        return csvet;
    }

    public void setCsvet(Integer csvet) {
        this.csvet = csvet;
    }

    public List<Upis> getUpisi() {
        return this.upisi;
    }
}
