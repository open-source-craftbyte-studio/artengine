package main.kotlin.com.dev.radziu.i18n

val eng = Eng()

class Eng: Lang() {
    init {
        translations["unique"] = mapOf(
            "anastazjaText" to "Hi!",
            "frogText" to "What kind of Monster, crazy?",
            "working" to "Working",
            "working" to "Working",
            "tired" to "I'm tired boss!",
            "brokiee" to "I don't have enough cash!",
        )

        translations["mission"] = mapOf(
            "new" to "New mission added to journal.",
            "done" to "Mission accomplished.",
            "0" to  mapOf(
                "title" to "Go to the roll call of the beginning of the year.",
                "desc" to "Go to school....",
            ),
            "1" to  mapOf(
                "title" to "Buy and drink one monster in Żabka.",
                "desc" to "To the bottom.",
            ),
            "2" to  mapOf(
                "title" to "Help Anastasia.",
                "desc" to "Anastasia has lost her graphics card. It is somewhere in the university. Find it.",
            ),
        )

        translations["dialog"] = mapOf(
            "0" to  mapOf(
                "0" to "You know that we had a supply of Monsters.",
                "1" to "Drinking such a Monster makes you renew some of your energy.",
                "2" to "I have to try.",
            ),
            "1" to  mapOf(
                "0" to "Oh, hi, are you new to graphic design classes? I'm Anastasia, I specialize in graphics for games. And you?",
                "1" to "Hi, I'm Nikodem. Nice to meet you.",
                "2" to "Nikodem can you help me with my project?",
                "3" to "I need to render new models for the game, but I lost my graphics card somewhere at the university.",
                "4" to "Can you find it for me?",
                "5" to "What, how did you lose your graphics card?",
                "6" to "Oops, clumsy me.",
                "7" to "Ok...",
            ),
        )
    }
}