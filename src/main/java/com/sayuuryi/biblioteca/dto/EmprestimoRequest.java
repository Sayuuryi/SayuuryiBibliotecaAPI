package com.sayuuryi.biblioteca.dto;

import jakarta.validation.constraints.NotNull;

public class EmprestimoRequest {

    @NotNull
    private Long livroId;

    @NotNull
    private Long membroId;

    public Long getLivroId() {
        return livroId;
    }

    public void setLivroId(Long livroId) {
        this.livroId = livroId;
    }

    public Long getMembroId() {
        return membroId;
    }

    public void setMembroId(Long membroId) {
        this.membroId = membroId;
    }
}
