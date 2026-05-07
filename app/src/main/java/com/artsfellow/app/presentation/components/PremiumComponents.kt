package com.artsfellow.app.presentation.components

import com.artsfellow.app.R

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.PhoneIphone
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import com.artsfellow.app.presentation.navigation.Screen
import com.artsfellow.app.presentation.theme.*

@Composable
fun BrandLogo(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        // Palette Icon
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.size(28.dp)) {
                val w = size.width
                val h = size.height
                
                // Palette base
                drawPath(
                    path = androidx.compose.ui.graphics.Path().apply {
                        moveTo(w * 0.5f, h * 0.1f)
                        cubicTo(w * 0.9f, h * 0.1f, w * 0.95f, h * 0.5f, w * 0.8f, h * 0.8f)
                        cubicTo(w * 0.6f, h * 1.0f, w * 0.2f, h * 0.9f, w * 0.1f, h * 0.6f)
                        cubicTo(w * 0.0f, h * 0.3f, w * 0.2f, h * 0.1f, w * 0.5f, h * 0.1f)
                        close()
                    },
                    color = Color(0xFFD4E4E6)
                )
                // Outline
                drawPath(
                    path = androidx.compose.ui.graphics.Path().apply {
                        moveTo(w * 0.5f, h * 0.1f)
                        cubicTo(w * 0.9f, h * 0.1f, w * 0.95f, h * 0.5f, w * 0.8f, h * 0.8f)
                        cubicTo(w * 0.6f, h * 1.0f, w * 0.2f, h * 0.9f, w * 0.1f, h * 0.6f)
                        cubicTo(w * 0.0f, h * 0.3f, w * 0.2f, h * 0.1f, w * 0.5f, h * 0.1f)
                        close()
                    },
                    color = Color(0xFF5A9191),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.06f)
                )
                // Thumb hole
                drawCircle(
                    color = Color(0xFF5A9191),
                    radius = w * 0.1f,
                    center = androidx.compose.ui.geometry.Offset(w * 0.3f, h * 0.65f),
                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.06f)
                )
                // Red paint
                drawCircle(
                    color = Color(0xFFE86A58),
                    radius = w * 0.07f,
                    center = androidx.compose.ui.geometry.Offset(w * 0.35f, h * 0.4f)
                )
                // Green paint
                drawCircle(
                    color = Color(0xFF7CB342),
                    radius = w * 0.06f,
                    center = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.3f)
                )
                // Yellow paint
                drawCircle(
                    color = Color(0xFFFDD835),
                    radius = w * 0.07f,
                    center = androidx.compose.ui.geometry.Offset(w * 0.6f, h * 0.5f)
                )
                // Brush handle
                drawLine(
                    color = Color(0xFF2C3539),
                    start = androidx.compose.ui.geometry.Offset(w * 0.4f, h * 0.85f),
                    end = androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.2f),
                    strokeWidth = w * 0.1f,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                // Brush tip
                drawLine(
                    color = Color(0xFF5A9191),
                    start = androidx.compose.ui.geometry.Offset(w * 0.85f, h * 0.2f),
                    end = androidx.compose.ui.geometry.Offset(w * 0.95f, h * 0.05f),
                    strokeWidth = w * 0.1f,
                    cap = androidx.compose.ui.graphics.StrokeCap.Round
                )
            }
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        // ARTsFellow Text
        Row {
            Text(
                text = "ART",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
                color = MidnightArtisticAccent
            )
            Text(
                text = "s",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
                color = FigmaRed
            )
            val isDark = LocalThemeMode.current.value
            Text(
                text = "Fellow",
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp, fontWeight = FontWeight.Bold),
                color = if (isDark) Color.White else TextDark
            )
        }
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    alpha: Float = 0.05f,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .glassEffect(cornerRadius, alpha)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            content = content
        )
    }
}

@Composable
fun AuroraGlow(
    color: Color = SecondaryCyan,
    modifier: Modifier = Modifier
) {
    val isDark = LocalThemeMode.current.value
    Box(
        modifier = modifier
            .size(400.dp)
            .then(
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                    Modifier.graphicsLayer {
                        renderEffect = android.graphics.RenderEffect.createBlurEffect(
                            120f, 120f, android.graphics.Shader.TileMode.CLAMP
                        ).asComposeRenderEffect()
                    }
                } else Modifier
            )
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        color.copy(alpha = if (isDark) 0.08f else 0.12f),
                        Color.Transparent
                    )
                )
            )
    )
}

@Composable
fun EditorialHeader(
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium.copy(
                letterSpacing = (-0.5).sp
            ),
            color = MaterialTheme.colorScheme.onBackground,
            lineHeight = 44.sp
        )
        if (subtitle != null) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = TertiaryGold.copy(alpha = 0.8f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun PremiumButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isSecondary: Boolean = false,
    isLoading: Boolean = false
) {
    val isDark = LocalThemeMode.current.value
    
    if (isSecondary) {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier
                .height(56.dp)
                .fillMaxWidth()
                .bounceClick(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = SecondaryCyan
            ),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)),
            shape = RoundedCornerShape(8.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = SecondaryCyan,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    } else {
        Button(
            onClick = onClick,
            modifier = modifier
                .height(56.dp)
                .fillMaxWidth()
                .bounceClick()
                .hoverHighlight()
                .keyboardFocus()
                .border(
                    width = 1.dp,
                    color = SecondaryCyan.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(8.dp)
                ),
            colors = ButtonDefaults.buttonColors(
                containerColor = SecondaryCyan,
                contentColor = if (isDark) DeepBlack else PureWhite
            ),
            shape = RoundedCornerShape(8.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = if (isDark) DeepBlack else PureWhite,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
fun PremiumTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    leadingIcon: ImageVector? = null,
    isPassword: Boolean = false,
    singleLine: Boolean = true,
    imeAction: androidx.compose.ui.text.input.ImeAction = androidx.compose.ui.text.input.ImeAction.Done,
    onImeAction: () -> Unit = {}
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = TertiaryGold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().keyboardFocus(),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onBackground),
            placeholder = { Text(placeholder, style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f))) },
            leadingIcon = leadingIcon?.let { { Icon(it, contentDescription = null, tint = SecondaryCyan) } },
            singleLine = singleLine,
            visualTransformation = if (isPassword) androidx.compose.ui.text.input.PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(imeAction = imeAction),
            keyboardActions = androidx.compose.foundation.text.KeyboardActions(onAny = { onImeAction() }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = SecondaryCyan,
                unfocusedBorderColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f),
                cursorColor = SecondaryCyan,
                focusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.03f),
                unfocusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.03f)
            ),
            shape = RoundedCornerShape(8.dp)
        )
    }
}

@Composable
fun ArtisticLoginTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf(
        Icons.Default.Email to "Email",
        Icons.Default.PhoneIphone to "OTP",
        Icons.Default.QrCodeScanner to "QR code"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), RoundedCornerShape(28.dp))
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabs.forEachIndexed { index, pair ->
                val (icon, label) = pair
                val isSelected = selectedTab == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(28.dp))
                        .background(if (isSelected) TabSelectedBg else Color.Transparent)
                        .hoverHighlight()
                        .keyboardFocus()
                        .clickable { onTabSelected(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (isSelected) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.size(20.dp)
                        )
                        if (isSelected) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.background,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PremiumRoleSelection(
    selectedRole: String,
    onRoleSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val roles = listOf("COLLECTOR", "ARTIST", "ADMIN")
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        roles.forEach { role ->
            val isSelected = selectedRole == role
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) SecondaryCyan else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
                    .hoverHighlight()
                    .keyboardFocus()
                    .clickable { onRoleSelected(role) }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = role,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSelected) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun BlueprintItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .border(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
            .padding(16.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = TertiaryGold.copy(alpha = 0.6f),
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
@Composable
fun LandscapeArtCard(
    title: String,
    artist: String,
    price: String,
    imageRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(280.dp)
            .height(380.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(Color.White.copy(alpha = 0.03f))
            .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(32.dp))
            .hoverHighlight()
            .keyboardFocus()
            .clickable { onClick() }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        
        // Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                        startY = 400f
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "by $artist",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TertiaryGold.copy(alpha = 0.7f)
                    )
                    Text(
                        text = price,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = SecondaryCyan
                    )
                }
            }
        }
    }
}

@Composable
fun ArtistPopupMenu(onDismiss: () -> Unit, navController: NavController) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
                .then(
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
                        Modifier.graphicsLayer {
                            renderEffect = android.graphics.RenderEffect.createBlurEffect(
                                16f, 16f, android.graphics.Shader.TileMode.CLAMP
                            ).asComposeRenderEffect()
                        }
                    } else Modifier
                )
                .clickable { onDismiss() }
        )
        
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            // Artistic Background Card (Smaller size)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .aspectRatio(0.85f)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.DarkGray)
                    .clickable(enabled = false) { }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.classical_art),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.4f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(32.dp)
                    ) {
                        MenuItem("Overview") { 
                            onDismiss()
                            navController.navigate(Screen.ArtistDashboard.route) {
                                popUpTo(Screen.ArtistDashboard.route) { inclusive = true }
                            }
                        }
                        MenuItem("My Artwork") { 
                            onDismiss()
                            navController.navigate(Screen.MyArtwork.route)
                        }
                        MenuItem("List Artwork") { 
                            onDismiss()
                            navController.navigate(Screen.CreateListing.route)
                        }
                        MenuItem("Orders") { 
                            onDismiss()
                            navController.navigate(Screen.ArtistOrders.route)
                        }
                        MenuItem("Messages") { 
                            onDismiss()
                            navController.navigate(Screen.ArtistMessages.route)
                        }
                        MenuItem("Request") { 
                            onDismiss()
                            navController.navigate(Screen.ArtistSupport.route)
                        }
                        MenuItem("Settings") { 
                            onDismiss()
                            navController.navigate(Screen.Settings.route)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MenuItem(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.displayMedium.copy(
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        ),
        modifier = Modifier
            .hoverHighlight()
            .keyboardFocus()
            .clickable { onClick() }
    )
}
