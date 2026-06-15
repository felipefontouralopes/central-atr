package com.atrcentral.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name="sucata")
public class Sucata implements Serializable  {

    private static final long serialVersionUID = 1L;

    public enum OrigemComponente {DIGICON, CLIENTE}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_componente", nullable = false)
    private String codigoComp;

    @Column(nullable = false)
    private Integer quantidade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrigemComponente origem;

    @CreationTimestamp
    @Column(name = "data_suc", nullable = false, updatable = false)
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime dataSuc;


    // Construtores
    public Sucata() {}

    public Sucata(String codigoComp, int quantidade, OrigemComponente origem) {
        this.codigoComp = codigoComp;
        this.quantidade = quantidade;
        this.origem = origem;
    }

    //Getter e Setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getcodigoComp() {return codigoComp;}
    public void setcodigoComp(String codigoComp) {this.codigoComp = codigoComp;}

    public Integer getQuantidade() {return quantidade;}
    public void setQuantidade(Integer quantidade) {this.quantidade = quantidade;}

    public OrigemComponente getOrigem() {return origem;}
    public void setOrigem(OrigemComponente origem) {this.origem = origem;}

    public LocalDateTime getDataSuc() { return dataSuc; }

    // Equals e HashCode

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Sucata sucata)) return false;
        return Objects.equals(getId(), sucata.getId()) && Objects.equals(codigoComp, sucata.codigoComp) && Objects.equals(getQuantidade(), sucata.getQuantidade()) && getOrigem() == sucata.getOrigem() && Objects.equals(getDataSuc(), sucata.getDataSuc());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), codigoComp, getQuantidade(), getOrigem(), getDataSuc());
    }
}
