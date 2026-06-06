package com.cezar.agenciaViagens.service;

import com.cezar.agenciaViagens.model.Destino;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DestinoService {

    private final List<Destino> destinos = new ArrayList<>();

    public Destino cadastrar(Destino destino){
        destinos.add(destino);
        return destino;
    }

    public List<Destino> listarTodos(){
        return destinos;
    }

    public Destino buscarPorId(Long id){
        return destinos.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Destino> pesquisar(String termo){
        return destinos.stream()
            .filter(d -> d.getNome().toLowerCase().contains(termo.toLowerCase())
            || d.getLocalizacao().toLowerCase().contains(termo.toLowerCase()))
            .toList();
    }

    public Destino avaliar(Long id, Integer nota){
        Destino d = buscarPorId(id);
        if(d == null) return null;

        double soma = d.getNotaMedia() * d.getQuantidadeAvaliacoes();
        d.setQuantidadeAvaliacoes(d.getQuantidadeAvaliacoes()+1);
        d.setNotaMedia((soma + nota) / d.getQuantidadeAvaliacoes());

        return d;
    }

    public Destino atualizar(Long id, Destino destinoAtualizado) {

        Destino destino = buscarPorId(id);

        if (destino == null) {
            return null;
        }

        destino.setNome(destinoAtualizado.getNome());
        destino.setLocalizacao(destinoAtualizado.getLocalizacao());
        destino.setDescricao(destinoAtualizado.getDescricao());

        return destino;
    }

    public void excluir(Long id){
        destinos.removeIf(d -> d.getId().equals(id));
    }
}
