for (numero in 1..50) {

    if (numero % 3 == 0 || numero % 5 == 0) {
        continue
    }

    println(numero)
}