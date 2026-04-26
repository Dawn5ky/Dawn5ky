package best.dawn.dawn5ky

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.paint
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.onPointerEvent
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import best.dawn.dawn5ky.vectors.BootstrapGithub
import best.dawn.dawn5ky.vectors.FluentuiSystemIconsHexagonThree
import dawn5ky.composeapp.generated.resources.Res
import dawn5ky.composeapp.generated.resources.bariol
import dawn5ky.composeapp.generated.resources.flower
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import kotlin.random.Random

@Composable
@OptIn(ExperimentalComposeUiApi::class)
fun App() {
    val uriHandler = LocalUriHandler.current
    val fontBariol = FontFamily(Font(Res.font.bariol, FontWeight.Normal, FontStyle.Normal))
    var mousePosition by remember { mutableStateOf(Offset.Zero) }

    MaterialTheme {
        BoxWithConstraints(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .background(Color(10, 10, 10))
                .onPointerEvent(PointerEventType.Move) {
                    mousePosition = it.changes.first().position
                }
        ) {
            var currentSize by remember { mutableStateOf(IntSize(0, 0)) }
            val mouseDeltaX = (mousePosition.x.dp - maxWidth / 2) / (maxWidth / 2)
            val mouseDeltaY = (mousePosition.y.dp - maxHeight / 2) / (maxHeight / 2)

            Box(
                modifier = Modifier
                    .width(maxWidth * 0.82f)
                    .height(maxHeight * 0.82f)
                    .align(Alignment.BottomEnd)
                    .onSizeChanged { currentSize = it }
                    .absoluteOffset(currentSize.width.dp / 4 + animatedFloat(mouseDeltaX.dp * 8), currentSize.height.dp / 4 + animatedFloat(mouseDeltaY.dp * 8))
                    .paint(
                        painter = painterResource(Res.drawable.flower),
                        colorFilter = ColorFilter.tint(Color(255, 179, 167))
                    )
            )

            Box(
                modifier = Modifier
                    .width(maxWidth * 0.81f)
                    .height(maxHeight * 0.81f)
                    .align(Alignment.BottomEnd)
                    .absoluteOffset(currentSize.width.dp / 4 + animatedFloat(mouseDeltaX.dp * 6), currentSize.height.dp / 4 + animatedFloat(mouseDeltaY.dp * 6))
                    .paint(
                        painter = painterResource(Res.drawable.flower),
                        colorFilter = ColorFilter.tint(Color(255, 150, 150))
                    )
            )

            BoxWithConstraints(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .width(600.dp.coerceAtMost(maxWidth * 0.5f))
                    .height(400.dp.coerceAtMost(maxHeight * 0.5f))
                    .background(
                        color = Color(16, 18, 25),
                    )
            ) {
                val maxHeight = maxHeight

                Column(modifier = Modifier.absoluteOffset(0.dp, 10.dp)) {
                    var mouseHovering by remember { mutableStateOf(0) }

                    Box(modifier = Modifier.absoluteOffset(0.dp, -maxHeight * 0.1f)) {
                        val glitchTimer by rememberInfiniteTransition(label = "glitch").animateFloat(
                            initialValue = 0f,
                            targetValue = 1f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(1000, easing = LinearEasing),
                                repeatMode = RepeatMode.Restart
                            ), label = "time"
                        )
                        val isGlitching = glitchTimer > 0.9f
                        val sliceY = if (isGlitching) Random.nextFloat() else  0.5f
                        val glitchOffset = if (isGlitching) Random.nextInt(-5, 5) else 0

                        arrayOf(-1, 1).forEach {
                            Text(
                                text = "Dawn5ky",
                                color = Color.White,
                                fontFamily = fontBariol,
                                fontSize = 60.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .absoluteOffset { IntOffset(glitchOffset * it, 0) }
                                    .drawWithContent {
                                        if (it == 1) clipRect(bottom = size.height * sliceY + 0.5f) { this@drawWithContent.drawContent() }
                                        else clipRect(top = size.height * sliceY) { this@drawWithContent.drawContent() }
                                    }
                            )
                        }

                        if (isGlitching) {
                            Text(
                                text = "Dawn5ky",
                                color = Color.Red.copy(alpha = 0.6f),
                                fontFamily = fontBariol,
                                fontSize = 60.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .absoluteOffset { IntOffset(glitchOffset * 2, Random.nextInt(-2, 2)) }
                                    .drawWithContent {
                                        clipRect(top = size.height * sliceY) {
                                            this@drawWithContent.drawContent()
                                        }
                                    }
                            )
                        }
                    }

                    Row {
                        Icon(
                            imageVector = BootstrapGithub,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .size(50.dp)
                                .clickable {
                                    uriHandler.openUri("https://github.com/Dawn5ky")
                                }
                                .pointerInput(Unit) {
                                    awaitPointerEventScope {
                                        while (true) {
                                            val event = awaitPointerEvent()
                                            when (event.type) {
                                                PointerEventType.Enter -> mouseHovering = 1
                                                PointerEventType.Exit -> mouseHovering = 0
                                            }
                                        }
                                    }
                                }
                        )

                        Icon(
                            imageVector = FluentuiSystemIconsHexagonThree,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .absoluteOffset(125.dp, 0.dp)
                                .size(50.dp)
                                .clickable {
                                    uriHandler.openUri("https://map.iedon.net/#4242420660")
                                }
                                .pointerInput(Unit) {
                                    awaitPointerEventScope {
                                        while (true) {
                                            val event = awaitPointerEvent()
                                            when (event.type) {
                                                PointerEventType.Enter -> mouseHovering = 2
                                                PointerEventType.Exit -> mouseHovering = 0
                                            }
                                        }
                                    }
                                }
                        )
                    }

                    Text(
                        text = when (mouseHovering) {
                            1 -> "GitHub: Dawn5ky"
                            2 -> "DN42: DAWN-MNT"
                            else -> ""
                        },
                        color = Color.White,
                        fontFamily = fontBariol,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.absoluteOffset(y = 20.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .width(600.dp.coerceAtMost(maxWidth * 0.5f))
                    .height(3.dp)
                    .absoluteOffset(y = 400.dp.coerceAtMost(maxHeight * 0.5f) / -2 - 3.dp)
                    .shadow(
                        30.dp,
                        RoundedCornerShape(20.dp),
                        ambientColor = Color.Transparent,
                        spotColor = Color(240, 86, 84)
                    )
                    .background(
                        color = Color(240, 86, 84)
                    )
            )

            Box(
                modifier = Modifier
                    .width(maxWidth * 0.8f)
                    .height(maxHeight * 0.8f)
                    .align(Alignment.BottomEnd)
                    .absoluteOffset(currentSize.width.dp / 4 + animatedFloat(mouseDeltaX.dp * 4), currentSize.height.dp / 4 + animatedFloat(mouseDeltaY.dp * 4))
                    .paint(painter = painterResource(Res.drawable.flower))
            )
        }
    }
}

@Composable
fun animatedFloat(dp: Dp): Dp {
    return animateFloatAsState(
        targetValue = dp.value,
        animationSpec = tween(durationMillis = 500, easing = EaseOutQuart),
        label = "animatedFloat"
    ).value.dp
}