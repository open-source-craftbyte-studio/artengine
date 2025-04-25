package main.kotlin.com.dev.radziu.utils

data class Config(
    val initLevel: Int,
    val initSkillPoints: Int,

    val expToLevelUp: Int,
    val incrementExpToLevelUpDivider: Int,

    val initEnergy: Float,
    val incrementEnergyMultiplayer: Int,
    val monsterPrice: Float,

    val initWorkTime: Int,
    val initWorkMinutes: Int,
    val initWorkCash: Float,
    val initWorkCashMultiplayer: Int,
    val initWorkExpMultiplayer: Int,
    val initWorkTimeMultiplayer: Double,
    val workEnergy: Float,
    val initWorkExp: Int,

    val initHour: Int,
    val initMinute: Int,
    val initYear: Int,
    val initMonth: Int,
    val initDay: Int,

    val sleepTillHour: Int,
    val sleepTillMinute: Int,

    val commonLearnMultiplayer: Int,
    val learnExp: Int,

    val pcMission1RequiredLvl: Int,
    val pcMission2RequiredLvl: Int,

    val breakfastPrice: Float,

    val minMaxExamThresholds: List<Pair<Int, Int>>,
    val energyToLearn: Float,

    val hoboPrice: Float,
)

val config = Config(
    initLevel = 1,
    initSkillPoints = 0,

    expToLevelUp = 200,
    incrementExpToLevelUpDivider = 3,

    initEnergy = 100f,
    incrementEnergyMultiplayer = 20,
    monsterPrice = 30f,

    initWorkTime = 6,
    initWorkMinutes = 0,
    initWorkCash = 60f,
    initWorkCashMultiplayer = 10,
    initWorkExpMultiplayer = 10,
    initWorkTimeMultiplayer = 0.99,
    initWorkExp = 200,
    workEnergy = 35f,

    initHour = 7,
    initMinute = 40,
    initMonth = 7,
    initYear = 2024,
    initDay = 1,

    sleepTillHour = 7,
    sleepTillMinute = 0,

    commonLearnMultiplayer = 2,
    learnExp = 200,

    pcMission1RequiredLvl = 7,
    pcMission2RequiredLvl = 13,

    breakfastPrice = 30f,

    minMaxExamThresholds = listOf(
        30 to 50,
        50 to 80,
        80 to 100,
    ),
    energyToLearn = 35f,
    hoboPrice = 10f
)

