package com.nutrii_formulas.services;

import java.time.LocalDate;
import java.util.Arrays;

import com.nutrii_formulas.models.usuario.Cliente;
import com.nutrii_formulas.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutrii_formulas.models.Categoria;
import com.nutrii_formulas.models.Produto;
import com.nutrii_formulas.repositories.CategoriaRepository;
import com.nutrii_formulas.repositories.ProdutoRepository;

@Service
public class DbService {

        @Autowired
        private ProdutoRepository produtoRepository;
        @Autowired
        private CategoriaRepository categoriaRepository;
        @Autowired
        private ClienteRepository clienteRepository;

        public void inicializaDb() {

                Categoria cat1 = new Categoria("Pediatria", "CAT_PED__CAT_PED__CAT_PED__CAT_PED");
                Categoria cat2 = new Categoria("Adulto", "CAT_ADUL__CAT_ADUL__CAT_ADUL__CAT_ADUL");
                Categoria cat3 = new Categoria("Suplementação", "MUSCULAÇÃO_MUSCULAÇÃO_MUSCULAÇÃO");

                Produto prod_01 = new Produto(
                                "Progomin",
                                "ExemploExemploExemploExemploExemploExemplo",
                                "111111111111",
                                true,
                                cat1,
                                70.0,
                                155.0,
                                1,
                                400.0,
                                "Nestle",
                                LocalDate.of(2027, 2, 1),
                                "sem especificação");

                Produto prod_02 = new Produto(
                                "Alfaré",
                                "ExemploExemploExemploExemploExemploExemplo",
                                "22222222222222",
                                true,
                                cat1,
                                70.0,
                                155.0,
                                1,
                                400.0,
                                "Nestle",
                                LocalDate.of(2027, 2, 1),
                                "sem especificação");

                Produto prod_03 = new Produto(
                                "Aptamil",
                                "Exemp3Exemp3Exemp3Exemp3Exemp3Exemp3",
                                "3333333333333333",
                                true,
                                cat1,
                                30.0,
                                120.0,
                                2,
                                400.0,
                                "??????",
                                LocalDate.of(2027, 12, 1),
                                "sem especificação");

                Produto prod_04 = new Produto(
                                "ALDUL_SOYA",
                                "Exemp444Exempo444Exemp444Exempo444",
                                "4444444444444441",
                                true,
                                cat2,
                                10.0,
                                22.0,
                                1,
                                400.0,
                                "Nestle",
                                LocalDate.of(2028, 12, 1),
                                "sem especificação");

                Produto prod_05 = new Produto(
                                "ALDUL_FIBRA",
                                "Exemp555Exempo555Exemp555Exempo555",
                                "5555555555555555",
                                true,
                                cat2,
                                10.0,
                                23.0,
                                2,
                                400.0,
                                "Nestle",
                                LocalDate.of(2028, 12, 1),
                                "sem especificação");

                Produto prod_06 = new Produto(
                                "ALDUL_PROTEICO",
                                "Exemp616xempo616Exemp616Exempo616",
                                "66666666666666666",
                                true,
                                cat2,
                                10.0,
                                24.0,
                                1,
                                400.0,
                                "Nestle",
                                LocalDate.of(2028, 12, 1),
                                "sem especificação");
                Cliente cliente01 = new Cliente(
                                "Maria Silva", "12345678900", "mariasilva@gmail.com", "123123", "77777777777", true,
                                LocalDate.of(2024, 1, 15),
                                "Brasil", "São Paulo", "São Paulo", "Centro", "01000-000", "Rua A", "100", "Apto 101",
                                null);

                // Relacionando produtos às categorias
                cat1.getProdutos().addAll(Arrays.asList(prod_01, prod_02, prod_03));
                cat2.getProdutos().addAll(Arrays.asList(prod_04, prod_05, prod_06));

                // Salvando no banco
                categoriaRepository.saveAll(Arrays.asList(cat1, cat2, cat3));
                produtoRepository.saveAll(Arrays.asList(prod_01, prod_02, prod_03, prod_04, prod_05, prod_06));
                clienteRepository.save(cliente01);

        }

}
