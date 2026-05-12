package com.jatre.nammapride.data

import com.jatre.nammapride.model.CulturalStory
import com.jatre.nammapride.model.LostFoundItem
import com.jatre.nammapride.model.ParkingZone
import com.jatre.nammapride.model.ScheduleEvent

object MockDataRepository {

    fun getScheduleEvents(): List<ScheduleEvent> = listOf(
        ScheduleEvent(
            id = "1",
            title = "Rathotsava – Chariot Procession",
            description = "The grand chariot of the deity is pulled through the main street by devotees. A sacred and spectacular event.",
            time = "6:00 AM – 9:00 AM",
            location = "Main Temple Street",
            category = "Religious",
            isOngoing = false
        ),
        ScheduleEvent(
            id = "2",
            title = "Puja & Aarti",
            description = "Morning prayers and aarti at the main temple. All devotees are welcome.",
            time = "9:30 AM – 11:00 AM",
            location = "Gram Devata Temple",
            category = "Religious",
            isOngoing = false
        ),
        ScheduleEvent(
            id = "3",
            title = "Cattle Fair – Judging",
            description = "Best cattle from across the region compete. Prizes awarded for finest bull and cow.",
            time = "10:00 AM – 1:00 PM",
            location = "East Ground",
            category = "Fair",
            isOngoing = true
        ),
        ScheduleEvent(
            id = "4",
            title = "Folk Drama – Yakshagana",
            description = "Traditional Karnataka Yakshagana performance depicting mythological stories.",
            time = "2:00 PM – 4:00 PM",
            location = "Open Stage, West Ground",
            category = "Cultural",
            isOngoing = false
        ),
        ScheduleEvent(
            id = "5",
            title = "Wrestling (Kushti) Championship",
            description = "Traditional mud wrestling competition between champions from neighboring villages.",
            time = "4:30 PM – 6:30 PM",
            location = "Akhada Ground, North End",
            category = "Sports",
            isOngoing = false
        ),
        ScheduleEvent(
            id = "6",
            title = "Evening Aarti & Deepotsava",
            description = "Thousands of lamps lit simultaneously around the temple. A breathtaking sight.",
            time = "7:00 PM – 8:00 PM",
            location = "Main Temple",
            category = "Religious",
            isOngoing = false
        ),
        ScheduleEvent(
            id = "7",
            title = "Cultural Music Night",
            description = "Local folk artists perform Dollu Kunitha, Veeragase, and Suggi Kunitha dances.",
            time = "8:30 PM – 11:00 PM",
            location = "Open Stage, West Ground",
            category = "Cultural",
            isOngoing = false
        )
    )

    fun getLostFoundItems(): List<LostFoundItem> = listOf(
        LostFoundItem(
            id = "1",
            title = "Lost: Young Boy, ~8 years",
            description = "Wearing blue shirt and white dhoti. Last seen near the sweet stalls at the main entrance.",
            contactNumber = "9876543210",
            type = "Lost",
            postedAt = "Today, 11:30 AM",
            isResolved = false,
            location = "Near Main Entrance"
        ),
        LostFoundItem(
            id = "2",
            title = "Found: Gold Earring",
            description = "Found a gold jhumka earring near the Rathotsava route. Please describe to claim.",
            contactNumber = "9845012345",
            type = "Found",
            postedAt = "Today, 8:15 AM",
            isResolved = false,
            location = "Rathotsava Route, Near Temple"
        ),
        LostFoundItem(
            id = "3",
            title = "Lost: Black Wallet",
            description = "Black leather wallet with Aadhar card and some cash. Lost near the cattle fair area.",
            contactNumber = "9731234567",
            type = "Lost",
            postedAt = "Today, 10:45 AM",
            isResolved = true,
            location = "East Ground – Cattle Fair"
        ),
        LostFoundItem(
            id = "4",
            title = "Lost: Elderly Woman",
            description = "My grandmother, ~70 years, wearing green saree and red bangles. Does not speak Kannada well.",
            contactNumber = "9900112233",
            type = "Lost",
            postedAt = "Today, 12:00 PM",
            isResolved = false,
            location = "Near Food Stalls"
        ),
        LostFoundItem(
            id = "5",
            title = "Found: Mobile Phone",
            description = "Found a Samsung phone (blue cover) near the wrestling ground. Screen locked.",
            contactNumber = "9123456780",
            type = "Found",
            postedAt = "Today, 5:10 PM",
            isResolved = false,
            location = "Akhada Ground, North End"
        )
    )

    fun getParkingZones(): List<ParkingZone> = listOf(
        ParkingZone(
            id = "1",
            name = "Zone A – Main Parking",
            description = "Primary parking near the main entrance. Suitable for cars and SUVs.",
            capacity = "~200 vehicles",
            type = "Parking",
            isAvailable = true
        ),
        ParkingZone(
            id = "2",
            name = "Zone B – Two-Wheeler Parking",
            description = "Dedicated space for motorcycles and scooters. Near the East Gate.",
            capacity = "~500 vehicles",
            type = "Parking",
            isAvailable = true
        ),
        ParkingZone(
            id = "3",
            name = "Zone C – Bus & Auto Stand",
            description = "Drop-off and pick-up zone for buses, autos, and taxis. 5 min walk to temple.",
            capacity = "~50 buses",
            type = "Parking",
            isAvailable = false
        ),
        ParkingZone(
            id = "4",
            name = "First-Aid Post – Main",
            description = "24-hour first-aid with trained volunteers. Medicines and bandages available.",
            capacity = "Medical Staff: 6",
            type = "FirstAid",
            isAvailable = true
        ),
        ParkingZone(
            id = "5",
            name = "First-Aid Post – East Ground",
            description = "Emergency first-aid near the cattle fair and wrestling ground.",
            capacity = "Medical Staff: 4",
            type = "FirstAid",
            isAvailable = true
        ),
        ParkingZone(
            id = "6",
            name = "Main Entry Gate",
            description = "Primary entry point. Carry valid ID. No vehicles beyond this point.",
            capacity = "Entry from 5:00 AM",
            type = "Entry",
            isAvailable = true
        ),
        ParkingZone(
            id = "7",
            name = "Emergency Exit – North",
            description = "Emergency exit near the wrestling ground. Keep clear at all times.",
            capacity = "Exit Only",
            type = "Exit",
            isAvailable = true
        )
    )

    fun getCulturalStories(): List<CulturalStory> = listOf(
        CulturalStory(
            id = "1",
            title = "The Legend of the Village Jatre",
            story = "Hundreds of years ago, the founding families of this village made a sacred vow to their Gram Devata (Village Deity) after a great drought ended with miraculous rains. As gratitude, they promised to hold a grand celebration every year in the deity's honor.",
            legend = "The deity, pleased with their devotion, blessed the village with prosperity. The tradition has been carried unbroken for over 300 years, passed from generation to generation.",
            imageEmoji = "🛕"
        ),
        CulturalStory(
            id = "2",
            title = "Rathotsava – The Sacred Chariot",
            story = "The Rathotsava (Chariot Festival) is the centerpiece of the Jatre. The massive wooden chariot, hand-carved by local artisans, is pulled by hundreds of devotees through the village streets.",
            legend = "Legend says the chariot once moved on its own when pulled by a single elderly devotee who had immense faith. The route it takes is believed to bless every home along the path for the entire year.",
            imageEmoji = "🎪"
        ),
        CulturalStory(
            id = "3",
            title = "Yakshagana – Dance of the Gods",
            story = "Yakshagana is a traditional theatre form from Karnataka that combines dance, music, dialogue, costume, and stage techniques. The stories are drawn from the Mahabharata, Ramayana, and Puranas.",
            legend = "It is said that watching a Yakshagana performance on Jatre night brings the same blessings as reading the Puranas aloud. The performers fast and pray before the show, believing they embody the divine characters.",
            imageEmoji = "🎭"
        ),
        CulturalStory(
            id = "4",
            title = "Kushti – The Warrior's Sport",
            story = "Kushti (traditional wrestling) has been part of the Jatre for as long as anyone can remember. Champions from neighboring villages travel weeks in advance to compete. The winner receives a silk shawl from the village elders.",
            legend = "The wrestling ground is considered sacred soil. It is said that a wrestler who wins here with honesty and skill will never face defeat in life. Losers are honored equally, for courage matters more than victory.",
            imageEmoji = "🤼"
        ),
        CulturalStory(
            id = "5",
            title = "Deepotsava – Festival of Lamps",
            story = "As dusk falls on the final day of Jatre, thousands of oil lamps are lit simultaneously around the temple and along every street. The village glows as if touched by starlight.",
            legend = "Each lamp lit during Deepotsava is said to represent one prayer answered. Families write their wishes on small pieces of paper and place them under the lamps, believing the rising flame carries the wish to the deity.",
            imageEmoji = "🪔"
        )
    )
}
