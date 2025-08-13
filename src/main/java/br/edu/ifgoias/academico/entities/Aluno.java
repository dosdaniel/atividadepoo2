package br.edu.ifgoias.academico.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "aluno")
public class Aluno implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idaluno")
    private Integer idaluno;

    @Column(name = "nome", nullable = false, length = 80)
    private String nome;

    @Column(name = "sexo", nullable = false, length = 30)
    private String sexo;

    @Column(name = "dt_nasc", nullable = false)
    private LocalDate dtNasc;

    @ManyToMany(mappedBy = "alunos")
    private List<Curso> cursos = new ArrayList<>();

    public Aluno() {}

    public Aluno(Integer idaluno, String nome, String sexo, LocalDate dtNasc) {
        this.idaluno = idaluno;
        this.nome = nome;
        this.sexo = sexo;
        this.dtNasc = dtNasc;
    }

    public Integer getIdaluno() {
        return idaluno;
    }

    public void setIdaluno(Integer idaluno) {
        this.idaluno = idaluno;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDtNasc() {
        return dtNasc;
    }

    public void setDtNasc(LocalDate dtNasc) {
        this.dtNasc = dtNasc;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void adicionarCurso(Curso curso) {
        if (!cursos.contains(curso)) {
            cursos.add(curso);
            curso.adicionarAluno(this);
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(idaluno, nome, sexo, dtNasc);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aluno aluno = (Aluno) obj;
        return Objects.equals(idaluno, aluno.idaluno) &&
                Objects.equals(nome, aluno.nome) &&
                Objects.equals(sexo, aluno.sexo) &&
                Objects.equals(dtNasc, aluno.dtNasc);
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "idaluno=" + idaluno +
                ", nome='" + nome + '\'' +
                ", sexo='" + sexo + '\'' +
                ", dtNasc=" + dtNasc +
                '}';
    }
}
