class BichinhoVirtual(val nome: String) {

    var nivelDeFome = 50
    var nivelFelicidade = 50
    var nivelDeCansaco = 0
    var idade = 0

    fun alimentar() {
        nivelDeFome -= 10
        println("$nome foi alimentado. O nível de fome diminuiu.")
    }

    fun brincar() {
        nivelFelicidade += 10
        println("$nome está brincando e se sentindo mais feliz.")
        nivelDeCansaco += 10
    }

    fun descansar() {
        if(nivelDeCansaco <= 0) {
            println("O pet já está descansado.")
        } else {
            println("$nome está descansando.")
            nivelDeCansaco -= 10
        }
    }

    fun verificarStatus() {
        println("Status atual de $nome:")
        println("Idade: $idade")
        println("Nível de fome: $nivelDeFome")
        println("Nível de felicidade: $nivelFelicidade")
        println("Nível de cansaço: $nivelDeCansaco")
    }

    fun passarTempo() {
        nivelDeFome += 3
        nivelFelicidade -= 3
        nivelDeCansaco += 1
        idade += 1
        if(nivelFelicidade <= 0) {
            println("$nome morreu de infelicidade. Você perdeu.")
            System.exit(0)
        }
        println("$nome está ficando mais faminto com o passar do tempo.")
        if(nivelDeFome >= 100) {
            println("$nome morreu de fome. Você perdeu.")
            System.exit(0)
        }
        if(idade == 50) {
            println("Parabéns! $nome atingiu 50 anos de idade, você venceu!")
            System.exit(0)
        }
        if(nivelDeCansaco >= 100) {
            println("$nome morreu de fadiga. Você perdeu.")
            System.exit(0)
        }
    }
}