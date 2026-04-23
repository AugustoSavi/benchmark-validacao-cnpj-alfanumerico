# Benchmark de Maneiras de Validação de CNPJ Alfanumérico em Java

Para mais detalhes [Blog Post](https://augustosavi.com/posts/comparacoes-regex/)

``` Processamento de 1 Milhão de registros```

-  Tempo de execução inciando a jvm

![Tempo de Execução](.github/assets/tempo.png)

- Uso de memoria inicando a jvm

![Uso de Memória](.github/assets/memoria.png)

- Tempo de execução só do loop

![Tempo só do loop](.github/assets/tempo_interno.png)


Este projeto realiza um benchmark de diferentes estratégias para validação de CNPJs em Java, incluindo o novo padrão de **CNPJ Alfanumérico**. O objetivo é comparar o desempenho em termos de tempo de execução e uso de memória entre abordagens baseadas em Expressões Regulares (Regex) e implementações manuais.

## Estratégias Comparadas

1.  **Sem Compilar (Regex)**: Utiliza a classe `Pattern` de forma ad-hoc ou métodos como `String.matches()`, onde a expressão regular é compilada a cada validação.
2.  **Compilado (Regex)**: Utiliza instâncias estáticas e pré-compiladas de `Pattern` (`static final Pattern`), evitando o overhead de recompilação.
3.  **Sem Regex (Manual)**: Implementação lógica manual utilizando loops e verificações de caracteres, sem o uso do motor de Regex do Java.
4.  **Sem Regex com Otimização**: Implementação manual otimizada.

## Resultados

Os gráficos de desempenho são gerados após a execução dos testes e podem ser encontrados em:
- [Tempo de Execução](.github/assets/tempo.png)
- [Uso de Memória](.github/assets/memoria.png)

## Como Executar

### Pré-requisitos
- Java 21 ou superior (preferencialmente com suporte a *Unnamed Classes*)
- Python 3 e `venv` (para geração de gráficos)
- `/usr/bin/time` (disponível em sistemas Linux)

### Passo a Passo

1.  **Executar o benchmark:**
    O script `test.sh` executará cada estratégia 100 vezes, coletando métricas de tempo e memória:
    ```bash
    chmod +x test.sh
    ./test.sh
    ```

2.  **Visualizar os resultados:**
    O script `test.sh` já aciona o `plot.py` ao final, que gera os gráficos na pasta `.github/assets/`.


## Ambiente de Teste

O benchmark foi executado no seguinte ambiente:

```text
OS: Ubuntu 24.04.3 LTS x86_64                                                                          
Kernel: 6.17 0-20-generic
Shell: bash 5.2.21
CPU: Intel i5-7200U (4) @ 2.500GHz
GPU: Intel HD Graphics 620
Memory: 19876MiB
```
