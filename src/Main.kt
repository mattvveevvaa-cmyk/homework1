//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    print("Введите время (Например: 13:00)")
    val time = readLine()

    val actionTime = when (time){
        "7:00" -> println ("Подъём")
        "7:30" -> println ("Душ")
        "8:00" -> println ("Завтрак")
        "9:00" -> println ("Работа")
        "13:00" -> println ("Обед")
        "20:00" -> println ("Ужин")
        "22:00" -> println ("Cон")
        else -> println ("Нет действия")
    }




    print("Введите температуру (Например: 15)")
    val temp = readLine()?.toIntOrNull()

    val actionTemp = when (temp){
        in 0..7 -> println("Надень тёплую куртку")
        in 8..15 -> println("Сгодится лёгкая куртка")
        in 16..25 -> println("Можно уже и без куртки")
        in 26..30 -> println("А тут уже жарковато")
        else -> println ("Нет действия")
    }
}