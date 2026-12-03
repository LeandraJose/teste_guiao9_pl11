# Avaliação — Guião 9 (Profiling) — ramo `fc64987`

Este ramo é só teu. Contém um programa Java com 21 classes e 76 funções,
espalhadas por vários pacotes em `src/`. Cada função escreve uma linha no ecrã e chama outras
funções. Quase todas são instantâneas, mas o programa demora cerca de **15 segundos** a
correr: **há funções desnecessariamente lentas**.

O ficheiro **`perfil.svg`** é um FlameGraph do programa, obtido com `perf` e com as ferramentas
FlameGraph, tal como no guião 9. Como na
avaliação não têm acesso a `sudo`, **não precisam de voltar a recolher o perfil**: usem o SVG.

## O que fazer

1. Abram `perfil.svg` e identifiquem as funções onde o programa passa quase todo o
   tempo.
2. Encontrem essas funções no código e **corrijam-nas** para que deixem de ser lentas. Leiam o
   código com atenção, incluindo os comentários. Em alguns casos o problema está na forma como a
   função é chamada, e não na própria função.
3. Confirmem com `./run.sh`: a última linha mostra o tempo total.
4. Façam commit e push do vosso ramo e abram um PR para o
   repositório original, com o ramo `fc64987` como base.

## Regras

- Só podem alterar **os ficheiros que contêm as funções lentas** e, se for preciso, **o ficheiro
  onde essas funções são chamadas**.
- O que o programa escreve no ecrã tem de ficar **exatamente igual** (exceto o tempo). Não apaguem
  chamadas a funções nem linhas `System.out.println`.
- Não mudem nomes de pacotes, classes ou métodos.
- `src/pt/ul/fc/Principal.java` não pode ser alterado.

## Comandos

Compilar e executar (ou simplesmente `./run.sh`):

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -Xmx128m -cp out pt.ul.fc.Principal
```
