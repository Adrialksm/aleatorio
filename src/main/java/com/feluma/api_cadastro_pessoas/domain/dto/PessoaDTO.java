package com.feluma.api_cadastro_pessoas.domain.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.feluma.api_cadastro_pessoas.domain.model.Pessoa;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PessoaDTO {
    private Long id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private String rg;
    private String cpf;
    private Long peso;
    private LocalDateTime criadoEm;
    private Integer criadoPor;
    private LocalDateTime atualizadoEm;
    private Integer atualizadoPor;

    public PessoaDTO(){}

    public PessoaDTO(Pessoa entity){
        this.id=entity.getId();
        this.nome=entity.getNome();
        this.email=entity.getEmail();
        this.dataNascimento=entity.getDataNascimento();
        this.rg=entity.getRg();
        this.cpf=entity.getCpf();
        this.peso=entity.getPeso();
        this.criadoEm=entity.getCriadoEm();
        this.criadoPor=entity.getCriadoPor();
        this.atualizadoEm=entity.getAtualizadoEm();
        this.atualizadoPor=entity.getAtualizadoPor();
    }

}