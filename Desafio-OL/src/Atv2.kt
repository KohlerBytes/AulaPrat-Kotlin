fun main(){
    repeat(10) {
        println("Informe sua idade: ")
        val idade = readln()
        val valor = idade.toInt()

        if (valor >= 18) {
            println("Pode dirigir")
        } else {
            println("Não pode dirigir")
        }
    }
}
