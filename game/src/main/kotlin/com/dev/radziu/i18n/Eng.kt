package main.kotlin.com.dev.radziu.i18n

val eng = Eng()

class Eng: Lang() {
    init {
        translations["ui"] = mapOf(
            "exit" to "Exit",
            "return" to "Return",
            "settings" to "Settings",
            "lang" to "Change language to PL",
            "load" to "Load",
            "start" to "Start",
            "save_1" to "Save 1",
            "save_2" to "Save 2",
            "save_3" to "Save 3",
            "free_sp" to "Free SP:",
            "exp" to "EXP:",
            "lvl" to "LVL:",
            "energy_lvl" to "Energy:",
            "learning_lvl" to "Learning:",
            "programming_lvl" to "Programming LVL:",
            "graphics_lvl" to "Graphics LVL:",
            "game_design_lvl" to "Game Design LVL:",
            "work_lvl" to "Hardworking:",
            "energy" to "Energy:",
            "money" to "Money:",
            "monster" to "Monster:",
        )

        translations["unique"] = mapOf(
            "anastazjaText" to "Hi!",
            "alexText" to "Hi!",
            "dorianText" to "Hi!",
            "frogText" to "What kind of Monster, crazy?",
            "working" to "Working",
            "tired" to "I'm tired boss!",
            "brokiee" to "I don't have enough cash!",
            "sleeping" to "Sleeping",
            "pressFToReturn" to "Press F to return to the city",
            "pressFToEnter" to "Press F to enter",
            "enterBursa" to "Press F to enter bursa",
            "enterSchool" to "Press F to enter school",
            "enterShop" to "Press F to enter shop",
            "noMonsters" to "I don't have Monsters anymore, bro!",
            "lvlGain" to "You have been promoted to level ",
            "cardText" to "Press F to pick",
            "bookText" to "Press F to pick",
            "designBoardText" to "Press F to pick",
            "pc_create_shaders" to "Press F to create shaders",
            "pc_create_riggs" to "Press F to create riggs",
            "pc_req_lvl_13" to "You require level 13 to create shaders",
            "pc_req_lvl_7" to "You require level 7 to create riggs",
            "pcp_create_ai" to "Press F to develop AI",
            "pcp_debug" to "Press F to debug code",
            "pcp_req_lvl_13" to "You require level 13 to develop AI",
            "pcp_req_lvl_7" to "You require level 7 to debug code",
            "pcd_create_gdo" to "Press F to create GDO",
            "pcd_dialogs" to "Press F to create dialogs",
            "pcd_req_lvl_13" to "You require level 13 to create GDO",
            "pcd_req_lvl_7" to "You require level 7 to create dialogs",
            "hoboText" to "Manager...",
            "belferProgrammingText" to "Hi!",
            "belferGraphicText" to "Hi!",
            "belferDesignText" to "Hi!",
            "rectorText" to "Press F to finish game",
            "learning" to "learns",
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
            "1" to mapOf(
                "title" to "Help Anastazja 1.",
                "desc" to "Anastazja has lost her graphics card. It is somewhere in the university. Find it.",
            ),
            "2" to mapOf(
                "title" to "Help Anastazja 2.",
                "desc" to "Anastazja is struggling with rigging a character. Reach level 7 in graphics and help her.",
            ),
            "3" to mapOf(
                "title" to "Help Anastazja 3.",
                "desc" to "Anastazja needs a shader for a lighting effect but is completely stuck. Reach level 13 in graphics and assist her.",
            ),
            "4" to mapOf(
                "title" to "Help Dorian 1.",
                "desc" to "Dorian ordered a book on design patterns, but someone borrowed it before he could read it. Find the book.",
            ),
            "5" to mapOf(
                "title" to "Help Dorian 2.",
                "desc" to "Dorian's state machine is not working properly. Reach level 7 in programming and debug it.",
            ),
            "6" to mapOf(
                "title" to "Help Dorian 3.",
                "desc" to "Dorian is developing enemy AI, but it's unpredictable. Reach level 13 in programming and improve it.",
            ),
            "7" to mapOf(
                "title" to "Help Alex 1.",
                "desc" to "Alex lost his prototype board with level design notes. It should be somewhere in the classroom. Find it.",
            ),
            "8" to mapOf(
                "title" to "Help Alex 2.",
                "desc" to "Alex needs help writing an epic mission-ending dialogue. Reach level 7 in game design and assist him.",
            ),
            "9" to mapOf(
                "title" to "Help Alex 3.",
                "desc" to "Alex has to complete the Game Design Overview but needs help. Reach level 13 in game design and support him.",
            ),
            "10" to  mapOf(
                "title" to "Buy and drink one monster in Żabka.",
                "desc" to "To the bottom.",
            ),
            "11" to mapOf(
                "title" to "Graphics Exam 1.",
                "desc" to "Pass the first graphics exam.",
            ),
            "12" to mapOf(
                "title" to "Programming Exam 1.",
                "desc" to "Pass the first programming exam.",
            ),
            "13" to mapOf(
                "title" to "Game Design Exam 1.",
                "desc" to "Pass the first game design exam.",
            ),
            "14" to mapOf(
                "title" to "Graphics Exam 2.",
                "desc" to "Pass the second graphics exam.",
            ),
            "15" to mapOf(
                "title" to "Programming Exam 2.",
                "desc" to "Pass the second programming exam.",
            ),
            "16" to mapOf(
                "title" to "Game Design Exam 2.",
                "desc" to "Pass the second game design exam.",
            ),
            "17" to mapOf(
                "title" to "Graphics Exam 3.",
                "desc" to "Pass the third graphics exam.",
            ),
            "18" to mapOf(
                "title" to "Programming Exam 3.",
                "desc" to "Pass the third programming exam.",
            ),
            "19" to mapOf(
                "title" to "Game Design Exam 3.",
                "desc" to "Pass the third game design exam.",
            ),
            "20" to mapOf(
                "title" to "Return to the rector to complete the school year.",
                "desc" to "When you have completed all exams return to the rector to complete the game.",
            ),
            "21" to mapOf(
                "title" to "Operation 'Drink of the Gods'.",
                "desc" to "Buy a drink for Mietek that meets his criteria: flavor, price, and volume. Maybe Programming Teacher has some recommendation?",
            ),
            "22" to mapOf(
                "title" to "Artifact of Lost Times.",
                "desc" to "Find Mietek's lost bottle cap – apparently, it was unique, but it got misplaced somewhere. It will be in the dormitory.",
            ),
            "23" to mapOf(
                "title" to "Discount Code.",
                "desc" to "According to Mietek, every Żabka has a 'secret code' that grants a discount or a free product. Your task? Ask the cashier if such a thing exists and how it works!",
            ),
        )

        translations["note"] = mapOf(
            "welcome" to "Welcome, Nikodem.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "A new academic year at CDV begins.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Basic controls: ${" ".repeat(100)}" +
                    "Movement: WASD${" ".repeat(100)}" +
                    "Sprint: Shift${" ".repeat(100)}" +
                    "Quest panel: J${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "The rector should be waiting for you at the university.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Good luck!",
            "dormitory_note" to "Welcome to the dormitory.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Here you'll find a bed that lets you rest and sleep until the next day.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "At the desk, you can study material needed for classes.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Manage your energy and knowledge – you'll need both.",
            "shop_note" to "This is the local Żabka.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "You can work the register – press P near the cashier.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "To buy a Monster, press F near the cashier.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Drink it with I to restore your energy.",
            "school_note" to "This is the university building.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Most of your actions grant you experience.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Gain enough EXP to level up.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Each level gives you a point to spend in the skill tree.${" ".repeat(100) + "\n" + " ".repeat(100)}" +
                    "Open the skill tree with O.",
            )

        translations["dialog"] = mapOf(
            "0" to  mapOf(
                "0" to "You know that we had a supply of Monsters.",
                "1" to "Drinking such a Monster makes you renew some of your energy.",
                "2" to "I have to try.",
            ),
            "anastazja_1" to  mapOf(
                "0" to "Oh! Hey, wait! Who are you? I don’t think we’ve met!",
                "1" to "Uh, I’m Nikodem. I'm new student.",
                "2" to "No way! New one? Finally!",
                "3" to "I was starting to feel like the only one who actually cares about graphics around here!",
                "4" to "I'm Anastazja, graphics student. I do texturing, animations, shaders—basically, I make things pretty!",
                "5" to "Well... when things don’t randomly break, which happens a lot.",
                "6" to "Sounds chaotic.",
                "7" to "Oh, you have no idea. Speaking of chaos, I, uh… kinda need help with something.",
                "8" to "Since we’re both in game dev, maybe you could give me a hand?",
                "9" to "I'm listening.",
                "10" to "Okay, so here’s the deal—I lost my graphics card.",
                "11" to "Again.",
                "12" to "And I can’t render anything without it! Last time I saw it, I was working in the lab, but now it's just... gone.",
                "13" to "You lost your graphics card? How do you even—wait, never mind.",
                "14" to "Where should I start looking?",
                "15" to "I think I left it somewhere in the lab.",
                "16" to "Or maybe in the common area?",
                "17" to "Or... uh... could be in my backpack? Ugh, this is bad. Can you help me find it?",
                "18" to "Alright, I’ll take a look.",
            ),
            "anastazja_2" to  mapOf(
                "0" to "Found it. It was under a pile of papers on your desk.",
                "1" to "WHAT?!",
                "2" to "Oh, wow. Okay, that makes sense... kinda.",
                "3" to "You’re a lifesaver, seriously! I was this close to having a breakdown.",
                "4" to "Now I can finally work again!",
                "5" to "No problem!",
                "6" to "....",
                "7" to "Ummm... Nikodem? You ever tried rigging a character?",
                "8" to "Nope. But I assume it’s complicated?",
                "9" to "Oh, you have no idea.",
                "10" to "I swear, rigging is like playing Jenga, but if one thing goes wrong, the whole model collapses into an eldritch horror.",
                "11" to "I need to get this done, but my brain is fried.",
                "12" to "Once you reach level 7 at graphic design, could you help me out?",
                "13" to "Sure, I’ll let you know when I’m ready.",
            ),
            "anastazja_3" to  mapOf(
                "0" to "Okay, I think I got it.",
                "1" to "The weights were all messed up, but I fixed them.",
                "2" to "Oh my god, YES!",
                "3" to "But... that project still needs a shader...",
                "4" to "A shader? For what?",
                "5" to "A lighting effect for a scene.",
                "6" to "I thought I could do it myself, but after two hours of staring at GLSL, I think my brain turned to soup.",
                "7" to "If you hit level 13 at graphic design, please, PLEASE help me before I completely lose it!",
                "8" to "Alright, I’ll see what I can do when I get there.",
            ),
            "anastazja_4" to  mapOf(
                "0" to "Alright, here’s the shader. It should work with your scene now.",
                "1" to "No way—this is PERFECT!",
                "2" to "The lighting looks amazing! How do you even do this stuff?!",
                "3" to "You’re officially my shader wizard. No take-backs!",
            ),
            "dorian_1" to mapOf(
                "0" to "Oh, hey. You’re Nikodem, right?",
                "1" to "Yeah, that’s me. And you are?",
                "2" to "Dorian. Programming student. I mess with code, break it, fix it, and repeat.",
                "3" to "Sounds... fun?",
                "4" to "It is, when things actually work. Speaking of which, I need your help.",
                "5" to "What’s the issue?",
                "6" to "I ordered a book on design patterns, but before I could even open it, someone ‘borrowed’ it.",
                "7" to "I think it might still be in the library or the lounge. Could you track it down for me?",
                "8" to "Alright, I’ll go take a look."
            ),
            "dorian_2" to mapOf(
                "0" to "Here, found your book.",
                "1" to "Oh, nice. Finally, I can read it in peace.",
                "2" to "No problem. What’s so special about it, anyway?",
                "3" to "It’s a collection of the best programming patterns. You know, like Singleton, Factory, Observer...",
                "4" to "Oh yeah, I’ve heard of those.",
                "5" to "Yeah, they save lives. Speaking of saving things... my state machine is NOT working properly.",
                "6" to "State machine? Sounds complicated?",
                "7" to "Yea. It works until it doesn’t. If you hit level 7 in programming, I could really use your help debugging it.",
                "8" to "Sounds like a challenge. I’ll be back when I’m ready."
            ),
            "dorian_3" to mapOf(
                "0" to "Alright, I looked at your state machine. Found the issue.",
                "1" to "Yeah? What was it?",
                "2" to "A transition condition was always true, so it was skipping states randomly.",
                "3" to "Ugh. Classic. I knew something felt off.",
                "4" to "Should be working now.",
                "5" to "Let’s test it... Yeah, this is much better. Good catch, Nikodem.",
                "6" to "Told you I’d figure it out.",
                "7" to "Alright, since you’re on a roll... I have one last thing.",
                "8" to "Oh no. What now?",
                "9" to "AI. Enemy AI. My first attempt is... unpredictable.",
                "10" to "Unpredictable how?",
                "11" to "Like, sometimes it just stands still. Other times, it sprints at you like a horror game monster.",
                "12" to "Okay, yeah, that’s a problem.",
                "13" to "Exactly. If you hit level 13, I could use your help making it actually *smart*.",
                "14" to "Alright, I’ll be back when I’m there."
            ),
            "dorian_4" to mapOf(
                "0" to "Okay, AI fixed. It now follows logic instead of being possessed.",
                "1" to "Let’s see... Whoa, this actually works.",
                "2" to "It reacts properly, moves as expected... Yeah, this is way better.",
                "3" to "Told you I got it.",
                "4" to "Damn, Nikodem. You really know your stuff.",
                "5" to "Not bad for a first year student, huh?",
                "6" to "Yeah, I think I’ll keep you around. Might even let you touch my code again someday.",
                "7" to "Gee, what an honor.",
                "8" to "Alright, alright. Thanks for the help."
            ),
            "alex_1" to mapOf(
                "0" to "Hey, hey! You must be Nikodem, right?",
                "1" to "Yeah, that’s me. And you are?",
                "2" to "Alex! Game design student, king of post-it notes, and unofficial coffee addict.",
                "3" to "Game design, huh? So, you make the rules?",
                "4" to "Exactly! Without me, it’s just a bunch of code and assets floating in chaos.",
                "5" to "Right... so, what do you need?",
                "6" to "I lost something super important—my prototype board with notes.",
                "7" to "You mean like... a physical board?",
                "8" to "Yeah! I had all my level design sketches on it, but now it’s gone. Probably still somewhere in the classroom.",
                "9" to "Could you help me find it?",
                "10" to "Alright, I’ll take a look."
            ),
            "alex_2" to mapOf(
                "0" to "Found your board.",
                "1" to "YES! You’re a hero, Nikodem!",
                "2" to "So, what’s on this thing, anyway?",
                "3" to "Only the most genius level design concepts ever created! Or at least, that’s what I tell myself.",
                "4" to "Right...",
                "5" to "Speaking of genius, I have another favor.",
                "6" to "Of course you do.",
                "7" to "I need help writing dialogue for the end of a mission. But not just *any* dialogue... it needs to feel *epic!*",
                "8" to "I can help, but why me?",
                "9" to "Because you’re a student! And because I totally don’t want to do it alone. But you must first have level 7 in game design.",
                "10" to "Fine, I’ll be back when I’m ready."
            ),
            "alex_3" to mapOf(
                "0" to "Alright, here’s the dialogue.",
                "1" to "Let me see... Oh! This is *so* good!",
                "2" to "Told you I got this.",
                "3" to "Okay, okay, I officially trust your writing skills now.",
                "4" to "That’s a dangerous amount of power to give me.",
                "5" to "Eh, I’ll risk it. Speaking of writing...",
                "6" to "Here it comes...",
                "7" to "I need help with the Game Design Overview. The BIG one.",
                "8" to "The full GDO? That’s serious stuff.",
                "9" to "Yeah, and it’s a lot. If you hit level 13, I’d really appreciate some backup.",
                "10" to "Alright, I’ll let you know when I’m there."
            ),
            "alex_4" to mapOf(
                "0" to "Okay, GDO done. That was intense.",
                "1" to "No kidding. But look at it! It’s beautiful!",
                "2" to "You’re way too excited about this.",
                "3" to "Come on, this is the blueprint of our game! This is history in the making!",
                "4" to "If you say so...",
                "5" to "I *do* say so. And also... thanks, Nikodem. Seriously.",
                "6" to "No problem. Now, are we finally done?",
                "7" to "For now! But don’t get too comfortable, I might need you again.",
                "8" to "Yeah, I figured."
            ),
            "rector_1" to mapOf(
                "0" to "Nikodem, right? Welcome to the university. Well, you've taken the first step – you came.",
                "1" to "You'll see, this place draws you in faster than the best game.",
                "2" to "Maybe everything seems a bit overwhelming now – new faces, new rules, new challenges.",
                "3" to "But let me tell you one thing: this course is not just about exams and grades.",
                "4" to "It’s mainly about the people you’ll meet and the projects you’ll create together.",
                "5" to "Of course, formalities are unavoidable – to move forward, you need to pass your courses.",
                "6" to "From theory to practice. But what you build beyond grades is just as important.",
                "7" to "Game development is not a sprint, it’s a marathon – full of mistakes, fixes, and surprises.",
                "8" to "In a few years, you might be an expert in coding, design, or graphics.",
                "9" to "But if you’re the one who can collaborate and whom others want on their team – ",
                "10" to "then you have a real advantage.",
                "11" to "And now – take a look around. The hall isn’t where the real magic happens.",
                "12" to "The graphic studio, the labs – that’s where your journey begins.",
                "13" to "Good luck, Nikodem. We’ll be watching your progress."
            ),
            "rector_2" to mapOf(
                "0" to "Well, well... Nikodem. You look different than at the start of the year.",
                "1" to "You know, it’s interesting how a person changes after facing the fire of the first year.",
                "2" to "I remember when you stood here for the first time. Maybe a bit lost,",
                "3" to "maybe wondering if you were in the right place. And now? Now you know.",
                "4" to "You know what real learning is. You know that theory is one thing, but practice…",
                "5" to "practice is a whole different beast. I saw you working on projects,",
                "6" to "fighting bugs, sometimes cursing under your breath when something didn’t work.",
                "7" to "But I also saw you learning from mistakes, becoming part of this community.",
                "8" to "Congratulations, Nikodem. You’ve cleared another level of your life.",
                "9" to "Now it’s time for the next one."
            ),
            "hobo_1" to mapOf(
                "0" to "Hey, Mietek, what’s up?",
                "1" to "Ah, finally, someone useful! Listen, I need a drink, but not just any drink...",
                "2" to "What kind of drink are we talking about?",
                "3" to "It has to be just right: the perfect flavor, the right price, and of course, a good size. But I can’t be bothered to choose...",
                "4" to "So you want me to do your shopping for you?",
                "5" to "Exactly! But don’t screw it up. Ask the Programming Teacher, he knows a thing or two about drinks. And then, hit the store!",
            ),
            "hobo_2" to mapOf(
                "0" to "Here’s your drink. Happy now?",
                "1" to "Hmm... Not bad! You might be useful after all. But I have another task for you.",
                "2" to "Oh no... What now?",
                "3" to "I lost something very valuable—a bottle cap. But not just any cap, it’s special. I need you to find it.",
                "4" to "A... bottle cap? Seriously?",
                "5" to "Dead serious. It should be somewhere in the dormitory. Now go!",
            ),
            "hobo_3" to mapOf(
                "0" to "Found your bottle cap. It was in the dormitory.",
                "1" to "You have no idea how much this means to me... Anyway, there’s one more thing.",
                "2" to "Of course there is.",
                "3" to "There’s a secret code in Żabka that gets you discounts or free stuff. At least, that’s what I’ve heard...",
                "4" to "And you want me to test this urban legend?",
                "5" to "Exactly! Go talk to a cashier and figure it out!",
            ),
            "hobo_4" to mapOf(
                "0" to "Alright, I asked the cashier. There's no secret code.",
                "1" to "WHAT?! That’s impossible! My whole life has been a lie...",
                "2" to "Yeah, sorry to break it to you. Anyway, that’s all, right?",
                "3" to "Yeah... I guess I owe you one. Thanks, Nikodem.",
                "4" to "No problem. Just... no more wild theories, okay?",
            )
        )
    }
}