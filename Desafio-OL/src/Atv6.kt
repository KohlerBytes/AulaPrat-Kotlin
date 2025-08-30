fun main() {
    repeat(10){
    println("Digite o nome do produto:")
    val productName = readln()

    println("Digite o preço do produto:")
    val price = readln().toDoubleOrNull() ?: 0.0

    if (productName == "iMac" && price >= 10000) {
        val discount = price * 0.12
        val finalPrice = price - discount
        println("Desconto aplicado de 12%. Total a pagar: R$ $finalPrice")
    } else {
        println("Nenhum desconto aplicado. Total a pagar: R$ $price")
    }
    }
}