package com.listinha.api.service;

import com.listinha.api.dto.ListaDTO;
import com.listinha.api.dto.ListaResponseDTO;
import com.listinha.api.model.Lista;
import com.listinha.api.model.Usuario;
import com.listinha.api.repository.ItemRepository;
import com.listinha.api.repository.ListaRepository;
import com.listinha.api.repository.UsuarioRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListaService {

    private final ListaRepository listaRepository;
    private final ItemRepository itemRepository;
    private final UsuarioRepository usuarioRepository;

    public ListaResponseDTO criar (ListaDTO dto, String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Lista lista = new Lista();
        lista.setNome(dto.getNome());
        lista.setUsuario(usuario);
        listaRepository.save(lista);

        return toResponse(lista);
    }

    public ListaResponseDTO pegarNome (Long id){
        Lista lista = listaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lista não encontrada"));
            return toResponse(lista);
    }

    public List<ListaResponseDTO> listar (String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return listaRepository.findByUsuarioId(usuario.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }
    @Transactional
    public void deletar (Long id, String email){
        Lista lista = listaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lista não encontrada"));

        if (!lista.getUsuario().getEmail().equals(email)) {
            throw new RuntimeException("Sem permissão");
        }
        itemRepository.deleteByListaId(id);
        listaRepository.delete(lista);
    }
    private ListaResponseDTO toResponse(Lista lista) {
        ListaResponseDTO response = new ListaResponseDTO();
        response.setId(lista.getId());
        response.setNome(lista.getNome());
        response.setCriadoEm(lista.getCriadoEm());
        return response;
    }
}
