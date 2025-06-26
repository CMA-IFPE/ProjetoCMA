export function completarCombinacoes<T extends { [key: string]: string }>(
  base: T
): T {
  // usa Record para escrita segura
  const novaTabela: Record<string, string> = { ...base };

  const estilosExistentes = Object.keys(base);

  for (const chave of estilosExistentes) {
    const estilos = chave.split('-');
    if (estilos.length === 1) continue;

    const permutacoes = gerarPermutacoes(estilos);
    for (const permutacao of permutacoes) {
      const novaChave = permutacao.join('-');
      if (!novaTabela[novaChave]) {
        novaTabela[novaChave] = base[chave];
      }
    }
  }

  return novaTabela as T;
}

function gerarPermutacoes(arr: string[]): string[][] {
  if (arr.length <= 1) return [arr];

  const resultado: string[][] = [];

  for (let i = 0; i < arr.length; i++) {
    const atual = arr[i];
    const restantes = arr.slice(0, i).concat(arr.slice(i + 1));
    const subPermutacoes = gerarPermutacoes(restantes);
    for (const perm of subPermutacoes) {
      resultado.push([atual, ...perm]);
    }
  }

  return resultado;
}
