fun main(){
    repeat(10) {
        val Resp1 = 1
        val Resp2 = 2



        println("Você já é um motorista habilitado?(1 - para sim ou 2 - para não)")
        val Resp = readln()
        val RespInt = Resp.toInt()

        if (RespInt == Resp1) {
            println("Você já é habilitado e possui permição para dirigir")
        } else {
            println("Quantos anos você tem?")
            val idade = readln()
            val valor = idade.toInt()
            if (valor <= 17) {
                println("Não autorizado a tirar a CNH")
            } else {
                println("Autorizado a tirar a CNH")
            }


        }
    }
}