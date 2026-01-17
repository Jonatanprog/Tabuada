fun main() {
    // Iniciamos um loop que rodará até encontrarmos o número certo
    while (true) {
        val numero = (0..50).random()
        println("Número sorteado foi $numero")

        if (numero in 1..10) { // Usando 'in' para simplificar o intervalo
            println("--- Tabuada do $numero ---")
            
            for (multiplicador in 1..10) {
                val resultado = numero * multiplicador
                val parOuImpar = if (resultado % 2 == 0) "(número par)" else "(número ímpar)"
                
                println("$numero X $multiplicador = $resultado $parOuImpar")
            }
            
            // O comando 'break' interrompe o loop 'while'
            break 
            
        } else {
            println("Número inválido! Tentando novamente...")
            println("------------------------------------")
        }
    }
}
