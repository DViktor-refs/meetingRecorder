package com.example.meetingassistant.ui.screens.composables

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

class mutedMicrophoneIcon {

    private var mutedMic: ImageVector? = null

        get() {
            if (mutedMic != null) return mutedMic!!

            mutedMic = ImageVector.Builder(
                name = "MicOff",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveToRelative(2f, 2f)
                    lineToRelative(20f, 20f)
                    moveToRelative(-3.11f, -8.77f)
                    arcTo(7f, 7f, 0f, false, false, 19f, 12f)
                    verticalLineToRelative(-2f)
                    moveTo(5f, 10f)
                    verticalLineToRelative(2f)
                    arcToRelative(7f, 7f, 0f, false, false, 12f, 5f)
                    moveToRelative(-2f, -7.66f)
                    verticalLineTo(5f)
                    arcToRelative(3f, 3f, 0f, false, false, -5.68f, -1.33f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(9f, 9f)
                    verticalLineToRelative(3f)
                    arcToRelative(3f, 3f, 0f, false, false, 5.12f, 2.12f)
                    moveTo(12f, 19f)
                    verticalLineToRelative(3f)
                }
            }.build()

            return mutedMic!!
        }


}