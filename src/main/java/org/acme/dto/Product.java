package org.acme.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Product {

    public Long id;

    @NotBlank(message = "O label do produto não pode ser vazio")
    public String label;

    @NotBlank(message = "A descrição do produto não pode ser vazia")
    public String description;

    @Min(message = "A quantidade deve ser maior que zero", value = 1)
    public Integer quantity;

    @Min(message = "O preço deve ser maior que zero", value = 1)
    public Double price;
}
