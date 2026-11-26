package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.CherryRed
import com.example.ui.theme.CherryRedContainer
import com.example.ui.theme.CoralPink
import com.example.ui.theme.CoralPinkContainer
import com.example.ui.theme.MintGreen
import com.example.ui.theme.MintGreenContainer
import com.example.ui.theme.PlayfulPurple
import com.example.ui.theme.PlayfulPurpleContainer
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueContainer
import com.example.ui.theme.SunshineYellow
import com.example.ui.theme.SunshineYellowContainer

enum class VideoCategory(
    val id: String,
    val labelTr: String,
    val accentColor: Color,
    val containerColor: Color,
    val icon: ImageVector,
    val assignable: Boolean = true
) {
    ALL(
        id = "ALL",
        labelTr = "Tümü",
        accentColor = CherryRed,
        containerColor = CherryRedContainer,
        icon = Icons.Rounded.Home,
        assignable = false
    ),
    CARTOON(
        id = "CARTOON",
        labelTr = "Çizgi Film",
        accentColor = SkyBlue,
        containerColor = SkyBlueContainer,
        icon = Icons.Rounded.AutoAwesome
    ),
    MUSIC(
        id = "MUSIC",
        labelTr = "Müzik",
        accentColor = SunshineYellow,
        containerColor = SunshineYellowContainer,
        icon = Icons.Rounded.MusicNote
    ),
    EDUCATIONAL(
        id = "EDUCATIONAL",
        labelTr = "Eğitici",
        accentColor = MintGreen,
        containerColor = MintGreenContainer,
        icon = Icons.Rounded.School
    ),
    GAMES(
        id = "GAMES",
        labelTr = "Oyun",
        accentColor = PlayfulPurple,
        containerColor = PlayfulPurpleContainer,
        icon = Icons.Rounded.SportsEsports
    ),
    FAVORITES(
        id = "FAVORITES",
        labelTr = "Favoriler",
        accentColor = CoralPink,
        containerColor = CoralPinkContainer,
        icon = Icons.Rounded.Favorite,
        assignable = false
    );

    companion object {
        fun fromId(id: String): VideoCategory =
            entries.firstOrNull { it.id == id } ?: CARTOON

        val assignableCategories: List<VideoCategory>
            get() = entries.filter { it.assignable }
    }
}
