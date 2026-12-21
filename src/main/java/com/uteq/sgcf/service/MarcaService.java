package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.MarcaRequest;
import com.uteq.sgcf.dto.MarcaResponse;

import java.util.List;

public interface MarcaService {

    List<MarcaResponse> listar();

    MarcaResponse obtenerPorId(Long id);

    MarcaResponse registrar(MarcaRequest request);

    MarcaResponse actualizar(Long id, MarcaRequest request);

    void eliminar(Long id);
}
