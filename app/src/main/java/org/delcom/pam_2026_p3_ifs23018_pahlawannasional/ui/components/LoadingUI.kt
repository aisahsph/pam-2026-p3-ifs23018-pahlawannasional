package org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.R
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.theme.DelcomTheme

@Composable
fun RippleLoading(
    modifier: Modifier = Modifier,
    // Menggunakan warna Primary (Merah) dari tema secara default
    color: Color = MaterialTheme.colorScheme.primary,
    imageSize: Dp = 80.dp,
    circleSize: Dp = 40.dp,
    maxSize: Dp = 160.dp,
    animationDuration: Int = 2000 // Sedikit lebih lambat agar terasa lebih dramatis/khidmat
) {
    val density = LocalDensity.current
    val circleSizePx = with(density) { circleSize.toPx() }
    val maxSizePx = with(density) { maxSize.toPx() }

    Box(
        modifier = modifier.size(maxSize + 40.dp),
        contentAlignment = Alignment.Center
    ) {
        // Logo Tengah (Gunakan icon aplikasi pahlawanmu)
        Image(
            painter = painterResource(R.drawable.img_icon),
            contentDescription = "Logo Loading",
            modifier = Modifier.size(imageSize)
        )

        // Membuat 3 riak lingkaran (Ripple)
        repeat(3) { index -> // Ditingkatkan menjadi 3 riak agar lebih halus
            val infiniteTransition = rememberInfiniteTransition(label = "ripple")

            // Animasi Ukuran
            val size by infiniteTransition.animateFloat(
                initialValue = circleSizePx,
                targetValue = maxSizePx,
                animationSpec = infiniteRepeatable(
                    animation = tween(
                        durationMillis = animationDuration,
                        easing = LinearEasing
                    ),
                    initialStartOffset = StartOffset((animationDuration / 3 * index))
                ),
                label = "size"
            )

            // Animasi Transparansi (Alpha)
            val alpha by infiniteTransition.animateFloat(
                initialValue = 0.6f,
                targetValue = 0f,
                animationSpec = infiniteRepeatable(
                    animation = keyframes {
                        durationMillis = animationDuration
                        0.6f at 0
                        0.3f at (animationDuration / 2)
                        0f at animationDuration
                    },
                    initialStartOffset = StartOffset((animationDuration / 3 * index))
                ),
                label = "alpha"
            )

            Box(
                modifier = Modifier
                    .size(size.toDp())
                    .border(
                        width = 2.dp,
                        color = color.copy(alpha = alpha),
                        shape = CircleShape
                    )
            )
        }
    }
}

@Composable
private fun Float.toDp(): Dp = with(LocalDensity.current) { this@toDp.toDp() }

@Composable
fun LoadingUI() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        RippleLoading()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLoadingUI() {
    DelcomTheme { // Gunakan tema agar warna merahnya muncul
        LoadingUI()
    }
}