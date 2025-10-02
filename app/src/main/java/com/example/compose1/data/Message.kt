package com.example.compose1.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class Message(
    val title:String,
    val message : String,
    val image : String
)


fun provideMessage(): List<Message>{
    val dummyMessages = listOf(
        Message(
            title = "Welcome!",
            message = "Thanks for joining our platform. We hope you have a great experience!",
            image = "https://picsum.photos/seed/msg1/200/200"
        ),
        Message(
            title = "Update Available",
            message = "A new version of the app is available. Please update to enjoy the latest features.",
            image = "https://picsum.photos/seed/msg2/200/200"
        ),
        Message(
            title = "Reminder",
            message = "Don't forget to complete your profile to get personalized recommendations.",
            image = "https://picsum.photos/seed/msg3/200/200"
        ),
        Message(
            title = "Weekly Digest",
            message = "Here are the top updates and activities from this week on your account.",
            image = "https://picsum.photos/seed/msg4/200/200"
        ),
        Message(
            title = "Security Alert",
            message = "We detected a login from a new device. If this wasn’t you, please change your password immediately.",
            image = "https://picsum.photos/seed/msg5/200/200"
        ),
        Message(
            title = "Special Offer",
            message = "Get 20% off on premium features this week only. Don’t miss out!",
            image = "https://picsum.photos/seed/msg6/200/200"
        ),
        Message(
            title = "Survey Request",
            message = "We value your feedback! Please take a minute to complete our survey.",
            image = "https://picsum.photos/seed/msg7/200/200"
        ),
        Message(
            title = "Event Invitation",
            message = "You are invited to our live webinar this Friday. Register now to reserve your spot!",
            image = "https://picsum.photos/seed/msg8/200/200"
        )
    )

    return dummyMessages
}


data class BottomNavItem(
    val name :String,
    val route : String,
    val image: ImageVector,
    val badgeCount : Int = 0
)

fun provideNavItem(): List<BottomNavItem>{
    val dummyItems = listOf(
        BottomNavItem(
            name = "Home",
            route ="LoginPageScreen" ,
            image = Icons.Default.Home,
            badgeCount = 0
        ),
        BottomNavItem(
            name = "Bookmarks",
            route ="testingUiScreen"  ,
            image = Icons.Default.Bookmark,
            badgeCount = 0
        ),
        BottomNavItem(
            name = "Settings",
            route ="SettingsScreen" ,
            image = Icons.Default.Settings,
            badgeCount = 0
        )
    )
    return dummyItems
}
