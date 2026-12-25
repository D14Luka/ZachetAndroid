package com.example.quizapp.data

data class Question(
    val text: String,
    val options: List<String>,
    val correctIndex: Int
)

data class Topic(
    val id: String,
    val title: String,
    val description: String,
    val questions: List<Question>
)

object QuizData {

    val topics = listOf(

        Topic(
            id = "general",
            title = "Общие знания",
            description = "Космос, история, природа и наука — проверьте, как хорошо вы знаете мир.",
            questions = listOf(
                Question(
                    text = "Столица России?",
                    options = listOf("Санкт-Петербург", "Москва", "Казань", "Новосибирск"),
                    correctIndex = 1
                ),
                Question(
                    text = "Сколько континентов на Земле?",
                    options = listOf("5", "6", "7", "8"),
                    correctIndex = 2
                ),
                Question(
                    text = "В каком году была принята Конституция Российской Федерации?",
                    options = listOf("1990", "1992", "1993", "1995"),
                    correctIndex = 2
                ),
                Question(
                    text = "Какая самая крупная река в мире по объёму воды?",
                    options = listOf("Нил", "Конго", "Амазонка", "Миссисипи"),
                    correctIndex = 2
                ),
                Question(
                    text = "Сколько часов в сутках?",
                    options = listOf("20", "22", "24", "26"),
                    correctIndex = 2
                ),
                Question(
                    text = "Почему небо голубое?",
                    options = listOf(
                        "Потому что отражается вода",
                        "Потому что свет рассеивается в атмосфере",
                        "Потому что лучи солнца фиолетовый",
                        "Потому что облака окрашивают небо"
                    ),
                    correctIndex = 1
                )
            )
        ),

        Topic(
            id = "math",
            title = "Математика",
            description = "Вычисления, геометрия и логика — ответьте на простые и не очень вопросы.",
            questions = listOf(
                Question(
                    text = "12 × 8 = ?",
                    options = listOf("84", "96", "108", "112"),
                    correctIndex = 1
                ),
                Question(
                    text = "Корень квадратный из 144 равен?",
                    options = listOf("10", "12", "14", "16"),
                    correctIndex = 1
                ),
                Question(
                    text = "15% от 200 равно?",
                    options = listOf("20", "25", "30", "35"),
                    correctIndex = 2
                ),
                Question(
                    text = "Сумма углов треугольника равна?",
                    options = listOf("90°", "120°", "180°", "270°"),
                    correctIndex = 2
                ),
                Question(
                    text = "2¹⁰ равно?",
                    options = listOf("512", "1024", "2048", "4096"),
                    correctIndex = 1
                ),
                Question(
                    text = "Сколько сторон у правильного восьмиугольника?",
                    options = listOf("6", "7", "8", "9"),
                    correctIndex = 2
                )
            )
        ),

        Topic(
            id = "russian",
            title = "Русский язык",
            description = "Орфография, грамматика и пунктуация — проверьте свои знания родного языка.",
            questions = listOf(
                Question(
                    text = "Сколько букв в русском алфавите?",
                    options = listOf("32", "33", "34", "35"),
                    correctIndex = 1
                ),
                Question(
                    text = "Сколько букв обозначают гласные звуки?",
                    options = listOf("9", "10", "11", "12"),
                    correctIndex = 1
                ),
                Question(
                    text = "Слово «стол» — это какая часть речи?",
                    options = listOf("Прилагательное", "Глагол", "Существительное", "Местоимение"),
                    correctIndex = 2
                ),
                Question(
                    text = "Какое слово является глаголом?",
                    options = listOf("Чтение", "Читать", "Читающий", "Читающе"),
                    correctIndex = 1
                ),
                Question(
                    text = "Какая часть речи обозначает признак предмета?",
                    options = listOf("Существительное", "Глагол", "Прилагательное", "Наречие"),
                    correctIndex = 2
                ),
                Question(
                    text = "Какая из букв — гласная?",
                    options = listOf("Б", "Д", "Е", "З"),
                    correctIndex = 2
                )
            )
        ),

        Topic(
            id = "informatics",
            title = "Информатика",
            description = "Компьютеры, память и сеть — быстрая проверка базовых знаний.",
            questions = listOf(
                Question(
                    text = "Сколько бит в байте?",
                    options = listOf("4", "8", "16", "32"),
                    correctIndex = 1
                ),
                Question(
                    text = "Что такое RAM?",
                    options = listOf("Постоянная память", "Оперативная память", "Процессор", "Накопитель"),
                    correctIndex = 1
                ),
                Question(
                    text = "Какое устройство предназначено для вывода информации?",
                    options = listOf("Монитор", "Клавиатура", "Микрофон", "Сканер"),
                    correctIndex = 0
                ),
                Question(
                    text = "Что делает процессор?",
                    options = listOf(
                        "Хранит программы",
                        "Отображает изображение",
                        "Обрабатывает команды",
                        "Выводит звук"
                    ),
                    correctIndex = 2
                ),
                Question(
                    text = "Что такое программное обеспечение?",
                    options = listOf("Процессор", "Совокупность программ", "Клавиатура", "Монитор"),
                    correctIndex = 1
                ),
                Question(
                    text = "Что означает аббревиатура CPU?",
                    options = listOf("Графический процессор", "Оперативная память", "Центральное процессорное устройство", "Накопитель"),
                    correctIndex = 2
                )
            )
        )
    )
}
