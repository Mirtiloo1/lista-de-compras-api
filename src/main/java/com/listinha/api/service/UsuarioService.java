package com.listinha.api.service;

import com.listinha.api.dto.LoginDTO;
import com.listinha.api.dto.UsuarioDTO;
import com.listinha.api.dto.UsuarioResponseDTO;
import com.listinha.api.model.Usuario;
import com.listinha.api.repository.UsuarioRepository;
import com.listinha.api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioResponseDTO cadastrar (UsuarioDTO dto) {

        if(usuarioRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new RuntimeException("Este e-mail já está em uso.");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuarioRepository.save(usuario);

        UsuarioResponseDTO response = new UsuarioResponseDTO();
        response.setId(usuario.getId());
        response.setNome(usuario.getNome());
        response.setEmail(usuario.getEmail());
        return response;
    }

    public String buscaNomeUsuario(String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
            return usuario.getNome();
    }

    public String login(LoginDTO dto) {
        Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        if(!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RuntimeException("Senha incorreta");
        }
        return jwtService.gerarToken(usuario.getEmail());
    }
}
