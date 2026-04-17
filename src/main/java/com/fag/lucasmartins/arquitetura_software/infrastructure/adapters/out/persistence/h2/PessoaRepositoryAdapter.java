package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper.PessoaPersistenceMapper;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository.PessoaJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PessoaRepositoryAdapter implements PessoaRepositoryPort {

    private final PessoaJpaRepository repository;

    public PessoaRepositoryAdapter(PessoaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PessoaBO salvar(PessoaBO pessoa) {

        PessoaEntity entity = PessoaPersistenceMapper.toEntity(pessoa);

        PessoaEntity saved = repository.save(entity);

        return PessoaPersistenceMapper.toBO(saved);
    }
}