package com.example.dto;

public class JwtDto {

    private String token;
    private String type = "Bearer";
    private String nombreUsuario;
    private String rol;

    public JwtDto(String token, String nombreUsuario, String rol) {
        this.token = token;
        this.nombreUsuario = nombreUsuario;
        this.rol = rol;
    }

    public String getToken() {
        return token;
    }

    public String getType() {
        return type;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getRol() {
        return rol;
    }

}