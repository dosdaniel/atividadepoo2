package br.edu.ifgoias.academico.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "curso")
public class Curso implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcurso")
    private Integer idcurso;

    @Column(name = "nomecurso", nullable = false, length = 100)
    private String nomecurso;

    @ManyToMany
    @JoinTable(
            name = "aluno_curso",
            joinColumns = @JoinColumn(name = "idcurso"),
            inverseJoinColumns = @JoinColumn(name = "idaluno")
    )
    private List<Aluno> alunos = new ArrayList<>();

    // Getters, Setters, Constructors
    public Curso() {}

    public Curso(Integer idcurso, String nomecurso) {
        this.idcurso = idcurso;
        this.nomecurso = nomecurso;
    }

    public Integer getIdcurso() {
        return idcurso;
    }

    public void setIdcurso(Integer idcurso) {
        this.idcurso = idcurso;
    }

    public String getNomecurso() {
        return nomecurso;
    }

    public void setNomecurso(String nomecurso) {
        this.nomecurso = nomecurso;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
            aluno.adicionarCurso(this);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(idcurso, nomecurso);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Curso curso = (Curso) obj;
        return Objects.equals(idcurso, curso.idcurso) &&
                Objects.equals(nomecurso, curso.nomecurso);
    }

    @Override
    public String toString() {
        return "Curso{" +
                "idcurso=" + idcurso +
                ", nomecurso='" + nomecurso + '\'' +
                '}';
    }
}
