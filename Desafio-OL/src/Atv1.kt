
    fun main() {
        repeat(10) {
            println("Informe uma palavra: ")
            val EntradaA = readln()
            println("Informe outra palavra")
            val EntradaB = readln()

            if (EntradaA == EntradaB) {
                println("As variáveis são iguas")
            } else {
                println("As variaveis são diferentes")
            }
        }
    }
