fun main() {
    repeat(10) {
        println("Digite o dia da semana (SEG, TER, QUA, QUI, SEX, SAB, DOM):")
        val day = readln().uppercase()

        when (day) {
            "SAB", "DOM" -> println("É fim de semana!")
            "SEG", "TER", "QUA", "QUI", "SEX" -> println("É dia útil!")
            else -> println("Erro: Dia inválido! Por favor, insira SEG, TER, QUA, QUI, SEX, SAB ou DOM.")
        }
    }
}