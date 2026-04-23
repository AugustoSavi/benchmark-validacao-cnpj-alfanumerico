import os
import re
import matplotlib.pyplot as plt

BASE_DIR = "./analises"
RESULTADOS_DIR = os.path.join(BASE_DIR, "resultados")

CATEGORIES = ["compilado", "sem-compilar", "sem-regex", "sem-regex-otimizado"]

# Regex para extrair métricas
ELAPSED_PATTERN = re.compile(r"Elapsed.*: (\d+):([\d\.]+)")
MEMORY_PATTERN = re.compile(r"Maximum resident set size.*: (\d+)")
INTERNAL_TIME_PATTERN = re.compile(r"Tempo de execução: ([\d\.]+) ms")


def parse_file(filepath):
    print(f"Parsing file: {filepath}")
    elapsed = None
    memory = None

    with open(filepath, "r") as f:
        for line in f:
            if elapsed is None:
                m = ELAPSED_PATTERN.search(line)
                if m:
                    minutes = int(m.group(1))
                    seconds = float(m.group(2))
                    elapsed = minutes * 60 + seconds

            if memory is None:
                m = MEMORY_PATTERN.search(line)
                if m:
                    memory = int(m.group(1)) / 1024  # MB

    return elapsed, memory


def load_category(category):
    path = os.path.join(BASE_DIR, category)

    times = []
    memories = []

    for i in range(1, 101):
        file = os.path.join(path, f"metric_{i}.txt")
        t, m = parse_file(file)

        if t is not None:
            times.append(t)
        if m is not None:
            memories.append(m)

    return times, memories


def plot_metric(data, title, ylabel, filename):
    plt.figure(figsize=(14, 6))

    for category, values in data.items():
        plt.plot(range(1, len(values)+1), values, label=category)

    plt.title(title)
    plt.xlabel("Execução")
    plt.ylabel(ylabel)
    plt.legend()
    plt.grid()

    plt.savefig(filename)
    plt.close()


def load_internal_results():
    data = {}
    mapping = {
        "compilado": "resultado_com_compilar.txt",
        "sem-compilar": "resultado_sem_compilar.txt",
        "sem-regex": "resultado_sem_regex.txt",
        "sem-regex-otimizado": "resultado_sem_regex_otimizado.txt"
    }

    for category, filename in mapping.items():
        filepath = os.path.join(RESULTADOS_DIR, filename)
        if not os.path.exists(filepath):
            print(f"File not found: {filepath}")
            continue

        times = []
        with open(filepath, "r") as f:
            for line in f:
                m = INTERNAL_TIME_PATTERN.search(line)
                if m:
                    times.append(float(m.group(1)))
        data[category] = times
    return data


def main():
    time_data = {}
    memory_data = {}

    for category in CATEGORIES:
        times, memories = load_category(category)
        time_data[category] = times
        memory_data[category] = memories

    plot_metric(time_data, "Tempo de Execução (s) - OS", "Segundos", ".github/assets/tempo.png")
    plot_metric(memory_data, "Uso de Memória (MB)", "MB", ".github/assets/memoria.png")

    internal_time_data = load_internal_results()
    if internal_time_data:
        plot_metric(internal_time_data, "Tempo de Execução Interno (ms) - JVM", "Milissegundos", ".github/assets/tempo_interno.png")


if __name__ == "__main__":
    main()
