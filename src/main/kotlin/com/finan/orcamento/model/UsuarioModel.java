package com.finan.orcamento.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Entity
@Table(name="usuario")
public class UsuarioModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name="nome_usuario")
    private String nomeUsuario;

    @NotBlank
    @Column(name="nome_mae")
    private String nomeMae;

    @NotBlank
    @Column(name="rg")
    private String rg;

    @NotBlank
    @Column(name="cpf")
    private String cpf;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<OrcamentoModel> orcamentos = new ArrayList<>();



    public UsuarioModel(Long id, String nomeUsuario, String nomeMae, String rg, String cpf, List<OrcamentoModel> orcamentos) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.nomeMae = nomeMae;
        this.rg = rg;
        this.cpf = cpf;
        this.orcamentos = orcamentos;
    }

    public UsuarioModel(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getNomeMae() {
        return nomeMae;
    }

    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public List<OrcamentoModel> getOrcamentos() {
        return orcamentos;
    }

    public void setOrcamentos(List<OrcamentoModel> orcamentos) {
        this.orcamentos = orcamentos;
    }
}
