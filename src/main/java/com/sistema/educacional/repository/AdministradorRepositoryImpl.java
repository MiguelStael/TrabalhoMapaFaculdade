package com.sistema.educacional.repository;

import com.sistema.educacional.model.AdministradorUsuario;

import java.util.List;

/**
 * Repositório para gerenciar administradores.
 */
public class AdministradorRepositoryImpl {
    private List<AdministradorUsuario> administradores;

    public AdministradorRepositoryImpl(List<AdministradorUsuario> administradores) {
        this.administradores = administradores;
    }

    public void adicionarAdministrador(AdministradorUsuario administrador) {
        if (administrador != null && !administradores.contains(administrador)) {
            administradores.add(administrador);
        }
    }

    public List<AdministradorUsuario> listarAdministradores() {
        return administradores;
    }
}