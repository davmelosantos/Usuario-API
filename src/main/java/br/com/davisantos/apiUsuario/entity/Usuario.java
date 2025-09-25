package br.com.davisantos.apiUsuario.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "usuarios")
public class Usuario {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @NotBlank(message = "Nome de usuário é obrigatório")
        @Column(name = "nome_usuario", nullable = false, length = 100)
        private String nomeUsuario;

        @NotBlank(message = "CPF é obrigatório")
        @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 dígitos")
        @Column(name = "cpf", nullable = false, unique = true, length = 11)
        private String cpf;

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email deve ter um formato válido")
        @Column(name = "email", nullable = false, length = 150)
        private String email;

        //construtor de Usuario
    public Usuario(String nome, String cpf, String email) {
        this.nomeUsuario = nome;
        this.cpf = cpf;
        this.email = email;
    }

    //construtor default estava sendo pedido pela API
    public Usuario(){}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

