#!/bin/bash

count=1

java src/utils/DocumentoGenerator.java 1000000 > data.txt

rm -rf analises
mkdir -p analises/sem-compilar
mkdir -p analises/compilado
mkdir -p analises/sem-regex
mkdir -p analises/sem-regex-otimizado
mkdir -p analises/resultados

until [ $count -gt 100 ]; do
  echo "Count is $count"

  /usr/bin/time -v java src/SemCompilar.java \
    >> analises/resultados/resultado_sem_compilar.txt 2>> analises/sem-compilar/metric_$count.txt

  /usr/bin/time -v java src/ComCompilar.java \
    >> analises/resultados/resultado_com_compilar.txt 2>> analises/compilado/metric_$count.txt

  /usr/bin/time -v java src/SemRegex.java \
    >> analises/resultados/resultado_sem_regex.txt 2>> analises/sem-regex/metric_$count.txt

  /usr/bin/time -v java src/SemRegexOtimizado.java \
    >> analises/resultados/resultado_sem_regex_otimizado.txt 2>> analises/sem-regex-otimizado/metric_$count.txt

  ((count++))
done

# verifica se já está dentro de um venv
if [[ -n "$VIRTUAL_ENV" ]]; then
  echo "Já está em um ambiente virtual: $VIRTUAL_ENV"
else
  # se não existe .venv, cria
  if [[ ! -d ".venv" ]]; then
    echo "Criando ambiente virtual..."
    python3 -m venv .venv
    pip install matplotlib
  fi

  # ativa o ambiente virtual
  echo "Ativando ambiente virtual..."
  source .venv/bin/activate
fi

# executa o script
echo "Executando plot.py..."
python plot.py
