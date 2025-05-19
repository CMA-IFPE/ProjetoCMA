## Configurando o Git Flow

1. Execute o comando abaixo em seu terminal para verificar se o git flow já está instalando em sua máquina:

```bash
git flow
```

Caso ele ainda não esteja instalado, execute um dos comandos abaixo para instalá-lo:

```bash
# Para usuários Linux:
apt-get install git-flow

# Para usuários Windows:
wget -q -O - --no-check-certificate https://raw.github.com/petervanderdoes/gitflow-avh/develop/contrib/gitflow-installer.sh install stable | bash
# Atenção: Você precisa do wget para instalar o git-flow
```

2. Com o git flow já instalado, clone o repositório Git do projeto utilizando a estrutura de comando a seguir:

```bash
git clone <url_do_projeto>
# git clone https://github.com/CMA-IFPE/ProjetoCMA.git
```

3. Entre na diretório (pasta) do repositório clonado:

```bash
cd nome-do-diretorio-do-projeto
```

4. Baixe as atualizações/referências (branches e tags) do repositório remoto através do comando abaixo:

```bash
git fetch
```

5. Utilize os comandos abaixo para trazer o código das branchs remotas para sua máquina local. Execute um comando por vez:

```bash
git checkout develop
```

6. Inicie as configurações do Git Flow utilizando o comando abaixo:

```bash
git flow init -f
```

7. Algumas perguntas terão que ser respondidas. Para a primeira clique Enter.

```bash
Which branch should be used for bringing forth production releases?
   - develop
   - main
   - staging
Branch name for production releases: [main]
```

8. Para a segunda, digite `develop`:

```bash
Which branch should be used for integration of the "next release"?
   - develop
   - main
Branch name for "next release" development: [develop] develop
``´
```

9. Para o restante das perguntas, apenas tecle enter para cada uma delas:

```bash
How to name your supporting branch prefixes?
Feature branches? [feature/]
Bugfix branches? [bugfix/]
Release branches? [release/]
Hotfix branches? [hotfix/]
Support branches? [support/]
Version tag prefix? []
Hooks and filters directory? [/Users/...]
```

10. Pronto, agora o seu projeto local está configurado para utilizar o Git Flow! Para iniciar a implementação de suas `tasks`, utilize o comando abaixo para criar uma nova `branch` de `feature` baseada na branch `develop`:

```bash
git flow feature start <nome-da-feature>
# git flow feature start get-products
```

A Figura 2 ilustra o processo que é realizado pelo Git Flow ao executar o comando apresentado anteriormente.

11. Ao finalizar a implementação de sua task, execute os comandos abaixo para finalizar a branch. Execute um comando por vez:

```bash
git add ./
git commit -m "insira aqui o que foi implementado"
git flow feature finish <nome-da-feature> # git flow feature finish get-products
git push
```

Os comandos executados em conjunto: gera um novo commit; deleta a branch de feature; realiza o merge na branch develop; e envia as alterações realizadas no código para o servidor remoto.

**Atenção:** Lembre-se de mover a `task` concluída para a coluna de `Sprint Review` em nossa plataforma de gerenciamento de projetos.

Vídeo git flow: https://youtu.be/394mc6PV8t8?si=eyib2kyGtQuE46y7

Artigo git flow: https://medium.com/trainingcenter/utilizando-o-fluxo-git-flow-e63d5e0d5e04

# Padrões de commit

Para manter a consistência e facilitar a compreensão do histórico de alterações, todos os commits devem seguir a estrutura definida abaixo:

## Estrutura do commit

`<tipo>: <descrição>`

## Tipos de commits

Os tipos permitem categorizar o propósito do commit. Utilize um dos seguintes:

- `feat`: Nova funcionalidade ou feature adicionada.
- `fix`: Correção de bug.
- `docs`: Alterações na documentação.
- `perf`: Mudanças que melhoram a performance da aplicação
- `style`: Formatação, espaços em branco, etc. (sem alteração de código funcional).
- `refactor`: Alterações que não corrigem bugs nem adicionam novas funcionalidades.
- `test`: Adição ou modificação de testes.
- `chore`: Tarefas de build, configuração, etc.

## Descrição de commit

- A descrição deve ser clara e concisa, explicando o que foi feito.
- Use a voz imperativa ("Adiciona", "Corrige", "Remove", etc.). A voz imperativa é um modo verbal usado para expressar comandos, ordens, pedidos, conselhos ou instruções diretas.

### Exemplos de commits

```bash
feat: adiciona autenticação via OAuth2

fix: corrige erro de layout no formulário de login

docs: atualiza README com instruções de instalação
```
