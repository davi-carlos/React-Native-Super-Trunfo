package com.example.exercciosupertrunfofrmula1

data class Pilot(
    val name: String,
    val description: String,
    val team: String,
    val country: String,
    val stars: Int,
    val imageUrl: String
)

val pilots = listOf(
    Pilot(
        name = "Lewis Hamilton",
        description = "Heptacampeão mundial e um dos maiores ícones do esporte.",
        team = "Mercedes",
        country = "Reino Unido",
        stars = 5,
        imageUrl = "https://media.formula1.com/content/dam/fom-website/drivers/L/LEWHAM01_Lewis_Hamilton/lewham01.png"
    ),
    Pilot(
        name = "Max Verstappen",
        description = "Atual campeão mundial, conhecido por sua agressividade e velocidade pura.",
        team = "Red Bull Racing",
        country = "Holanda",
        stars = 5,
        imageUrl = "https://media.formula1.com/content/dam/fom-website/drivers/M/MAXVER01_Max_Verstappen/maxver01.png"
    ),
    Pilot(
        name = "Charles Leclerc",
        description = "O 'Príncipe de Mônaco', esperança da Ferrari para o título.",
        team = "Ferrari",
        country = "Mônaco",
        stars = 4,
        imageUrl = "https://media.formula1.com/content/dam/fom-website/drivers/C/CHALEC01_Charles_Leclerc/chalec01.png"
    ),
    Pilot(
        name = "Fernando Alonso",
        description = "Bicampeão veterano com talento inquestionável e muita experiência.",
        team = "Aston Martin",
        country = "Espanha",
        stars = 4,
        imageUrl = "https://media.formula1.com/content/dam/fom-website/drivers/F/FERALO01_Fernando_Alonso/feralo01.png"
    ),
    Pilot(
        name = "Lando Norris",
        description = "Jovem talento da McLaren, muito rápido e constante.",
        team = "McLaren",
        country = "Reino Unido",
        stars = 4,
        imageUrl = "https://media.formula1.com/content/dam/fom-website/drivers/L/LANNOR01_Lando_Norris/lannor01.png"
    )
)
