package com.example.meetingassistant.ui.screens.composables

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

class MicrophoneIcon {

    private var mic: ImageVector? = null

    val microphoneIcon: ImageVector
        get() {
            if (mic != null) return mic!!

            mic = ImageVector.Builder(
                name = "Mic",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Companion.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Companion.Round,
                    strokeLineJoin = StrokeJoin.Companion.Round
                ) {
                    moveTo(12f, 2f)
                    arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                    verticalLineToRelative(7f)
                    arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                    verticalLineTo(5f)
                    arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                }
                path(
                    stroke = SolidColor(Color.Companion.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Companion.Round,
                    strokeLineJoin = StrokeJoin.Companion.Round
                ) {
                    moveTo(19f, 10f)
                    verticalLineToRelative(2f)
                    arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                    verticalLineToRelative(-2f)
                    moveToRelative(7f, 9f)
                    verticalLineToRelative(3f)
                }
            }.build()

            return mic!!
        }
}