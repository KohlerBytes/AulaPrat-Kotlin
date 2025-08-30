fun main(){
    repeat(10) {
        println("Informe sua idade: ")
        val idade = readln()
        val valor = idade.toInt()

        if (valor <= 17) {
            println("Não pode dirigir")
        } else {
            println("Pode dirigir")
        }
    }
}