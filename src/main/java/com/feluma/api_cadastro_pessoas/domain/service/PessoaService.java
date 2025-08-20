package com.feluma.api_cadastro_pessoas.domain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feluma.api_cadastro_pessoas.domain.dto.PessoaDTO;
import com.feluma.api_cadastro_pessoas.domain.model.Pessoa;
import com.feluma.api_cadastro_pessoas.domain.repository.PessoaRepository;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public PessoaDTO salvar(PessoaDTO dto) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(dto.getNome());
        pessoa.setEmail(dto.getEmail());
        pessoa.setDataNascimento(dto.getDataNascimento());
        pessoa.setRg(dto.getRg());
        pessoa.setCpf(dto.getCpf());
        pessoa.setPeso(dto.getPeso());
        pessoa.setCriadoEm(dto.getCriadoEm());
        pessoa.setCriadoPor(dto.getCriadoPor());
        pessoa.setAtualizadoEm(dto.getAtualizadoEm());
        pessoa.setAtualizadoPor(dto.getAtualizadoPor());

        Pessoa salva = pessoaRepository.save(pessoa);
        return new PessoaDTO(salva);
    }

    public List<PessoaDTO> listarTodos() {
        return pessoaRepository.findAll().stream()
                .map(PessoaDTO::new)
                .collect(Collectors.toList());
    }

    public PessoaDTO atualizar(Long id, PessoaDTO dto) {
        Pessoa pessoa=pessoaRepository.findById(id).orElseThrow(()-> new RuntimeException("Erro ao tentar buscar"));
        pessoa.setNome(dto.getNome());
        pessoa.setEmail(dto.getEmail());
        pessoa.setDataNascimento(dto.getDataNascimento());
        pessoa.setRg(dto.getRg());
        pessoa.setCpf(dto.getCpf());
        pessoa.setPeso(dto.getPeso());
        pessoa.setCriadoEm(dto.getCriadoEm());
        pessoa.setCriadoPor(dto.getCriadoPor());
        pessoa.setAtualizadoEm(dto.getAtualizadoEm());
        pessoa.setAtualizadoPor(dto.getAtualizadoPor());
        Pessoa savedPessoa=pessoaRepository.save(pessoa);
        return new PessoaDTO(savedPessoa);

    }

    public void deletar(Long id) {
        if (!pessoaRepository.existsById(id)) {
            throw new RuntimeException("Pessoa não encontrado.");
        }
        pessoaRepository.deleteById(id);
    }

    public PessoaDTO buscarPorId(Long id) {
        Pessoa pessoa=pessoaRepository.findById(id).orElseThrow(()-> new RuntimeException("Erro ao tentar buscar"));
        return new PessoaDTO(pessoa);
    }
}
