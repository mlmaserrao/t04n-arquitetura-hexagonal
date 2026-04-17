package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.CadastrarPessoaUseCase;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaRequestDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaResponseDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaControllerAdapter {

    private final CadastrarPessoaUseCase service;

    public PessoaControllerAdapter(CadastrarPessoaUseCase service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> cadastrar(@RequestBody PessoaRequestDTO dto) {

        PessoaBO pessoa = PessoaMapper.toBO(dto);

        PessoaBO salvo = service.cadastrar(pessoa);

        PessoaResponseDTO response = PessoaMapper.toResponse(salvo);

        return ResponseEntity.ok(response);
    }
}