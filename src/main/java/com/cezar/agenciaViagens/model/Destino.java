package com.cezar.agenciaViagens.model;

public class Destino {
    private Long id;
    private String nome;
    private String localizacao;
    private String descricao;
    private Double notaMedia = 0.0;
    private Integer quantidadeAvaliacoes = 0;

    public Destino() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Double getNotaMedia() { return notaMedia; }
    public void setNotaMedia(Double notaMedia) { this.notaMedia = notaMedia; }

    public Integer getQuantidadeAvaliacoes() { return quantidadeAvaliacoes; }
    public void setQuantidadeAvaliacoes(Integer quantidadeAvaliacoes) { this.quantidadeAvaliacoes = quantidadeAvaliacoes; }
}
