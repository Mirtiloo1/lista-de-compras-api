package com.listinha.api.service;

import com.listinha.api.dto.ItemDTO;
import com.listinha.api.dto.ItemResponseDTO;
import com.listinha.api.model.Item;
import com.listinha.api.model.Lista;
import com.listinha.api.repository.ItemRepository;
import com.listinha.api.repository.ListaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final ListaRepository listaRepository;

    public ItemResponseDTO adicionar(Long listaId, ItemDTO dto) {
        Lista lista = listaRepository.findById(listaId)
                .orElseThrow(() -> new RuntimeException("Lista não encontrada"));

        Item item = new Item();
        item.setNome(dto.getNome());
        item.setQuantidade(dto.getQuantidade() != null ? dto.getQuantidade() : 1);
        item.setPreco(dto.getPreco());
        item.setLista(lista);
        itemRepository.save(item);

        return toResponse(item);
    }

    public ItemResponseDTO editar(Long listaId, Long itemId, ItemDTO dto){
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        item.setNome(dto.getNome());
        item.setQuantidade(dto.getQuantidade() != null ? dto.getQuantidade(): 1);
        item.setPreco(dto.getPreco());
        
        if(!item.getLista().getId().equals(listaId)){
            throw new RuntimeException("Operação negada: Este item não pertence a esta lista");
        }

        itemRepository.save(item);
        return toResponse(item);

    }

    public List<ItemResponseDTO> listar(Long listaId) {
        return itemRepository.findByListaId(listaId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ItemResponseDTO marcarPego(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item não encontrado"));

        item.setPego(!item.getPego());
        itemRepository.save(item);

        return toResponse(item);
    }

    public void deletar(Long itemId) {
        itemRepository.deleteById(itemId);
    }

    private ItemResponseDTO toResponse(Item item) {
        ItemResponseDTO response = new ItemResponseDTO();
        response.setId(item.getId());
        response.setNome(item.getNome());
        response.setQuantidade(item.getQuantidade());
        response.setPreco(item.getPreco());
        response.setPego(item.getPego());
        return response;
    }
}