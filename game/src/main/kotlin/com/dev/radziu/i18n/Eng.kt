package main.kotlin.com.dev.radziu.i18n

val eng = Eng()

class Eng: Lang() {
    init {
        translations["unique"] = mapOf(
            "anastazjaText" to "Hi!",
            "alexText" to "Hi!",
            "dorianText" to "Hi!",
            "frogText" to "What kind of Monster, crazy?",
            "working" to "Working",
            "working" to "Working",
            "tired" to "I'm tired boss!",
            "brokiee" to "I don't have enough cash!",
            "sleeping" to "Sleeping",
            "pressFToReturn" to "Press F to return to the city",
            "enterBursa" to "Press F to enter bursa",
            "enterSchool" to "Press F to enter school",
            "enterShop" to "Press F to enter shop",
            "noMonsters" to "I don't have Monsters anymore, bro!",
            "lvlGain" to "I have been promoted to level ",
            "cardText" to "Press F to pick",
            "armorText" to "Press F to pick",
        )

        translations["days"] = mapOf(
            "0" to "Monday",
            "1" to "Tuesday",
            "2" to "Wednesday",
            "3" to "Thursday",
            "4" to "Friday",
            "5" to "Saturday",
            "6" to "Sunday",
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
                "title" to "Help Anastazja 1.",
                "desc" to "Anastazja has lost her graphics card. It is somewhere in the university. Find it.",
            ),
            "3" to  mapOf(
                "title" to "Help Anastazja 2.",
                "desc" to "Anastasia is tired, and needs to drink an energizer. Buy a can and bring it to her.",
            ),
            "4" to  mapOf(
                "title" to "Help Anastazja 3.",
                "desc" to "Anastasia has lost her venality, model for her as a knight. You will find the outfit in the dormitory.",
            ),
        )

        translations["dialog"] = mapOf(
            "0" to  mapOf(
                "0" to "You know that we had a supply of Monsters.",
                "1" to "Drinking such a Monster makes you renew some of your energy.",
                "2" to "I have to try.",
            ),
            "1" to  mapOf(
                "0" to "Oh, hi, are you new to graphic design classes? I'm Anastazja, I specialize in graphics for games. And you?",
                "1" to "Hi, I'm Nikodem. Nice to meet you.",
                "2" to "Nikodem can you help me with my project?",
                "3" to "I need to render new models for the game, but I lost my graphics card somewhere at the university.",
                "4" to "Can you find it for me?",
                "5" to "What, how did you lose your graphics card?",
                "6" to "Oops, clumsy me.",
                "7" to "Ok...",
            ),
            "2" to  mapOf(
                "0" to "Hey I found your card!",
                "1" to "Hooray, now I can finish rendering the models.",
                "2" to "But I'm exhausted now.... Can you bring me an energizer?",
                "3" to "OK",
            ),
            "3" to  mapOf(
                "0" to "Hey I have an energizer for you!",
                "1" to "Ooo, thank you!",
                "2" to "*gulp*, *gulp* aaa!",
                "3" to "Now, I'm ready!",
                "4" to "OK",
                "5" to "Wait, I've lost the urge. You can dress up as a knight and model for me?",
                "6" to "I think I have such a costume in the dormitory wait I will bring it",
            ),
            "4" to  mapOf(
                "0" to "Hey I'm back. How do you like it?",
                "1" to "That's what it was all about, hold still.",
                "2" to "*hmm*, *hmmm*. Ready!",
                "3" to "Thanks for you're help.",
                "4" to "No problem! See you later!",
            ),
        )
    }
}