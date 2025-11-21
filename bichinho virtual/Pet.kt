class Pet(val nome: String) {
    var fome = 50
    var energia = 50
    var felicidade = 50

    fun brincar() {
        println("\nComo você quer brincar com $nome?")
        println("a - Correr 🏃")
        println("b - Pular 🤸")

        val escolha = readLine()?.trim()
        when (escolha) {
            "a" -> {
                println("$nome correu bastante pelo mundo 🌍")
                energia -= 10
                felicidade += 15
            }
            "b" -> {
                println("$nome pulou de alegria 🎉")
                energia -= 5
                felicidade += 10
            }
            else -> println("Opção inválida, $nome ficou confuso 🤔")
        }
        mostrarStatus()
    }

    fun alimentar() {
        println("Você alimentou $nome 🍎")
        fome -= 15
        felicidade += 5
        mostrarStatus()
    }

    fun darBanho() {
        println("Você deu banho em $nome 🛁")
        felicidade += 5
        energia -= 5
        mostrarStatus()
    }

    fun dormir() {
        println("Você colocou $nome para dormir 😴")
        energia += 20
        fome += 10
        mostrarStatus()
    }

    fun mostrarStatus() {
        println("Status de $nome → Fome: $fome | Energia: $energia | Felicidade: $felicidade")
    }
}
