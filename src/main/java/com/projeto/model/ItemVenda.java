package com.projeto.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "itens_venda")
public class ItemVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venda_id", nullable = false)
    private Venda venda;

    // Identificador do Livro (Regra SKILL.md: Strings não podem ser vazias ou nulas)
    @Column(nullable = false)
    private String livroId; 

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precoUnitario;

    public ItemVenda() {}

    public ItemVenda(String livroId, Integer quantidade, BigDecimal precoUnitario) {
        setLivroId(livroId);
        setQuantidade(quantidade);
        setPrecoUnitario(precoUnitario);
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public String getLivroId() {
        return livroId;
    }

    // Regra do SKILL.md: Strings não podem ser vazias ou nulas
    public void setLivroId(String livroId) {
        if (livroId == null || livroId.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do livro não pode ser vazio ou nulo.");
        }
        this.livroId = livroId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    // Regra do SKILL.md: Números não podem ser zero ou negativos
    public void setQuantidade(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade do item deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    // Regra do SKILL.md: Números não podem ser zero ou negativos
    public void setPrecoUnitario(BigDecimal precoUnitario) {
        if (precoUnitario == null || precoUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço unitário deve ser maior que zero.");
        }
        this.precoUnitario = precoUnitario;
    }

    // Método utilitário de cálculo interno do item
    public BigDecimal getPrecoTotal() {
        if (this.precoUnitario == null || this.quantidade == null) {
            return BigDecimal.ZERO;
        }
        return this.precoUnitario.multiply(BigDecimal.valueOf(this.quantidade));
    }
}
