fun main() {
    println("🌍 Bem-vindo ao Bicho World!")
    println("Digite o nome do seu bichinho:")

    val nomeBichinho = readLine()?.trim() ?: "SemNome"
    val pet = Pet(nomeBichinho)

    println("Legal! Seu bichinho se chama ${pet.nome} 🐾")

    while (true) {
        println("\nO que você deseja fazer com ${pet.nome}?")
        println("1 - Brincar")
        println("2 - Alimentar")
        println("3 - Dar banho")
        println("4 - Colocar para dormir")
        println("0 - Sair do jogo")

        val escolha = readLine()?.trim()
        when (escolha) {
            "1" -> pet.brincar()
            "2" -> pet.alimentar()
            "3" -> pet.darBanho()
            "4" -> pet.dormir()
            "0" -> {
                println("Até logo! ${pet.nome} vai sentir sua falta 💔")
                break
            }
            else -> println("Opção inválida, tente novamente!")
        }
    }
}




