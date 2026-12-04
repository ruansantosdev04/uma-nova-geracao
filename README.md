<img width="3600" height="1792" alt="capa (4)" src="https://github.com/user-attachments/assets/9d6cadaf-bddb-48bd-b1d3-dd32ab560649" />
<img width="2800" height="1796" alt="regras-do-jogo" src="https://github.com/user-attachments/assets/df3f208e-9bae-4e84-8038-14bb496f1df7" />
﻿
```markdown
# Uma Nova Geração 🐾

Simulador de bichinho virtual que roda no terminal, feito em **Kotlin**. Você dá um nome ao seu pet e precisa cuidar dele: alimentar, brincar e deixar descansar. O objetivo é que ele chegue aos 50 anos sem morrer de fome, de tristeza ou de cansaço.

![Capa](./docs/capa.png)

## 🎮 Como jogar

A cada rodada, escolha uma ação no menu:

| Ação | Efeito |
|------|--------|
| 1. Alimentar | fome −10 |
| 2. Brincar | felicidade +10, cansaço +10 |
| 3. Descansar | cansaço −10 |
| 4. Verificar status | mostra idade, fome, felicidade e cansaço |
| 5. Sair | encerra o jogo |

Depois de cada ação, o tempo passa: fome +3, felicidade −3, cansaço +1 e idade +1.

- 🏆 **Vitória:** o pet chega aos 50 anos.
- 💀 **Derrota:** a felicidade chega a 0, a fome chega a 100 ou o cansaço chega a 100.

![Regras do jogo](./docs/regras-do-jogo.png)

## 🛠️ Tecnologias

- Kotlin (JVM)
- Gradle (Kotlin JVM plugin)
- Programação orientada a objetos

## ▶️ Como rodar

Abra o projeto no IntelliJ IDEA e execute a função `main` em `src/main/kotlin/Main.kt`.

## 📁 Estrutura

    src/main/kotlin/
    ├── Main.kt              # menu e laço principal do jogo
    └── BichinhoVirtual.kt   # classe com o estado e as ações do pet
```

---

**Uma Nova Geração — Bichinho virtual em Kotlin**

Jogo de terminal em que o jogador cuida de um animal de estimação virtual até ele completar 50 anos. Modelei o pet como uma classe Kotlin (`BichinhoVirtual`) com quatro atributos de estado (fome, felicidade, cansaço e idade) e métodos para cada ação. O programa principal roda um laço de jogo com menu interativo, lê a entrada com `readln()` e usa `when` para escolher a ação. A cada rodada, o método `passarTempo()` atualiza os atributos e verifica as condições de vitória e derrota. O projeto usa Gradle e foi desenvolvido no IntelliJ IDEA.

**Stack:** Kotlin · Gradle · JVM · Orientação a Objetos

---

Lembra do Tamagotchi? 🐣 Fiz a minha versão em Kotlin!

"Uma Nova Geração" é um bichinho virtual que roda no terminal. Você escolhe o nome do pet e precisa equilibrar fome, felicidade e cansaço até ele completar 50 anos. Se descuidar, ele morre de fome, de tristeza ou de fadiga.

O que pratiquei:
✅ Classes, atributos e métodos em Kotlin
✅ Laço de jogo com menu interativo
✅ Leitura de entrada com readln() e decisões com when
✅ Regras de vitória e derrota

Código no GitHub: github.com/ruansantosdev04/uma-nova-geracao

#Kotlin #ProgramacaoOrientadaAObjetos #JVM #Estudos #DesenvolvimentoDeSoftware

---

Bichinho virtual de terminal em Kotlin: cuide da fome, da felicidade e do cansaço do pet até ele chegar aos 50 anos.

---

Esse projeto é basicamente um Tamagotchi de terminal. Quando o programa começa, você dá um nome para o seu bichinho e, a partir daí, tem que cuidar dele: dar comida, brincar e deixar descansar. O desafio é manter tudo equilibrado, porque cada escolha tem um preço. Brincar deixa o pet mais feliz, mas também mais cansado. E o tempo passa a cada rodada: ele fica com mais fome e um pouco menos feliz, mesmo que você não faça nada.

Se ele chegar aos 50 anos, você ganha. Se a fome ou o cansaço chegarem a 100, ou se a felicidade zerar, ele morre e o jogo acaba. Testando, percebi que não dá para só brincar o tempo todo: com uns dez "brincar" seguidos, o bichinho morre de fadiga.

Foi um projeto pequeno, mas bom para entender orientação a objetos na prática, porque o pet é literalmente um objeto, com estado e comportamentos próprios.

### Tecnologias que usei

- **Kotlin:** a linguagem do projeto inteiro. Usei `val` para o que não muda (o nome do pet) e `var` para o que muda durante o jogo (fome, felicidade, cansaço e idade). As mensagens usam string templates (`"$nome está brincando..."`), o que deixa o texto bem mais limpo.

- **Orientação a objetos:** criei a classe `BichinhoVirtual`, que recebe o nome no construtor primário e guarda os quatro níveis como propriedades com valores iniciais. Cada ação é um método: `alimentar()`, `brincar()`, `descansar()`, `verificarStatus()` e `passarTempo()`. Assim, as regras do pet ficam todas dentro da classe e o `main` só cuida do menu.

- **Laço do jogo e entrada do usuário:** no `Main.kt`, o jogo roda dentro de um `while (true)`. A cada volta, o programa mostra o menu, lê a escolha com `readln()` e converte para número com `toInt()`. Um `when` chama o método certo (com um `else` para opção inválida), e a opção 5 encerra o jogo com `return`.

- **Regras e condições de fim:** o método `passarTempo()` roda depois de cada ação. Ele atualiza os níveis e usa `if` para verificar se o pet morreu ou se chegou aos 50 anos. Quando o jogo termina, uso `System.exit(0)` para fechar o programa.

- **Gradle:** o projeto foi criado no IntelliJ IDEA com Gradle e o plugin Kotlin JVM, que cuidam da compilação e das dependências.
