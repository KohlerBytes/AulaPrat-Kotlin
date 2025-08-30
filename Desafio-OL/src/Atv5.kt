fun main(){
    repeat(10){
        val Resp1 = 1
        val Resp2 = 2

        println("Você é um motorista?(Digite 1 - para sim ou 2 - para sim ou 2)")
        val Resp = readln()
        val RespInt = Resp.toInt()

        if(RespInt == Resp1){
            println("Você é um motorista, Obrigado!")
        }else{
            println("Você não é um motorista, Obrigado!")
        }

        println("Informe a sua idade:")
        val idade = readln()
        val Numero = idade.toInt()

        if(Numero >= 30){
            println("Você tem 30 anos ou mais Obrigado!")
        }else{
            println("Voc~e tem menos de 30 anos.Obrigado!")
        }

    }
}