package com.fag.lucasmartins.arquitetura_software.application.ports.in;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public interface CadastrarPessoaUseCase {
    PessoaBO cadastrar(PessoaBO pessoa);
}