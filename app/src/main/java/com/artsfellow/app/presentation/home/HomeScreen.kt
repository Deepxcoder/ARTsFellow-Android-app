package com.artsfellow.app.presentation.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.automirrored.filled.AssignmentReturn
import androidx.compose.material3.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import coil.compose.AsyncImage
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.artsfellow.app.R
import com.artsfellow.app.presentation.components.*
import com.artsfellow.app.presentation.theme.*
import com.artsfellow.app.presentation.navigation.Screen

@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        AuroraGlow(
            color = SecondaryCyan,
            modifier = Modifier.align(Alignment.TopStart).offset(x = (-100).dp, y = (-50).dp)
        )
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            HomeHeader(navController)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Search Hero Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Discover\nExcellence",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 44.sp,
                        lineHeight = 52.sp,
                        letterSpacing = (-1).sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Premium Search Bar
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .clickable { navController.navigate(Screen.Explore.route) },
                    shape = RoundedCornerShape(32.dp),
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f))
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Search, null, tint = SecondaryCyan)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            "Search masterpieces...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(56.dp))
            
            FestivalCuratedSection(navController)
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Festival Sale Banner
            FestivalSaleBanner(navController)
            
            Spacer(modifier = Modifier.height(56.dp))
            
            CommissionBanner(navController)
            
            Spacer(modifier = Modifier.height(64.dp))
            
            TrendingMasterpiecesSection(navController)
            
            Spacer(modifier = Modifier.height(72.dp))
            
            LatestUploadsSection(navController)
            
            Spacer(modifier = Modifier.height(80.dp))
            
            LeadingVisionariesSection(navController)
            
            Spacer(modifier = Modifier.height(80.dp))
            
            // Value Propositions Section
            ValuePropSection()
            
            Spacer(modifier = Modifier.height(80.dp))
            
            // Footer Section
            AppFooter()
            
            Spacer(modifier = Modifier.height(120.dp)) // Extra space for floating nav
        }

        // Floating Glass Bottom Navigation Bar
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            BottomNavigationBar(navController)
        }
    }
}
@Composable
fun HomeHeader(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        BrandLogo(modifier = Modifier.scale(0.8f))
        
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            IconButton(
                onClick = { navController.navigate("wishlist") },
                modifier = Modifier.size(44.dp).background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f), CircleShape)
            ) {
                Icon(Icons.Default.FavoriteBorder, null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(20.dp))
            }
            IconButton(
                onClick = { navController.navigate("cart") },
                modifier = Modifier.size(44.dp).background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f), CircleShape)
            ) {
                Icon(Icons.Default.ShoppingCart, null, tint = MaterialTheme.colorScheme.onBackground, modifier = Modifier.size(20.dp))
            }
        }
    }
}

data class ArtSummary(
    val id: String,
    val title: String,
    val artist: String,
    val price: String,
    val imageUrl: String = "",
    val imageRes: Int
)

@Composable
fun FestivalCuratedSection(navController: NavController) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "SPRING 2026 COLLECTION",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp),
                color = FigmaTeal
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Curated for Akshaya Tritiya",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontStyle = FontStyle.Italic
                    ),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Icon(Icons.Default.AutoAwesome, null, tint = GildedGold, modifier = Modifier.size(20.dp))
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(curatedArtworks) { art ->
                MasterpieceCard(art, modifier = Modifier.width(220.dp), navController = navController)
            }
        }
    }
}

@Composable
fun CommissionBanner(navController: NavController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .height(320.dp),
        shape = RoundedCornerShape(32.dp),
        color = Color(0xFF0F1115) // Deep Charcoal
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Row(modifier = Modifier.fillMaxSize()) {
                // Image with Before/After badge
                Box(
                    modifier = Modifier
                        .weight(1.1f)
                        .fillMaxHeight()
                        .padding(24.dp)
                        .clip(RoundedCornerShape(24.dp))
                ) {
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=600",
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                        placeholder = painterResource(id = R.drawable.classical_art),
                        error = painterResource(id = R.drawable.classical_art)
                    )
                    Surface(
                        modifier = Modifier.padding(12.dp).align(Alignment.TopStart),
                        color = Color.White.copy(alpha = 0.9f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            "BEFORE → AFTER",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, fontWeight = FontWeight.Bold),
                            color = Color.Black
                        )
                    }
                }
                
                // Text Content
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(vertical = 32.dp, horizontal = 16.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "CUSTOM COMMISSIONS",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.5.sp),
                        color = FigmaTeal.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Bring Your\nVision to Life",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Our artists transform your imagination into tangible art — tailored exclusively for you.",
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 16.sp),
                        color = Color.White.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        CommissionStat("500+", "ARTISTS")
                        CommissionStat("2.5k", "MASTERPIECES")
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { navController.navigate(Screen.Commission.route) },
                            modifier = Modifier.height(36.dp).weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.9f)),
                            contentPadding = PaddingValues(0.dp),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("COMMISSION ME", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.Black)
                        }
                    }
                }
            }
            
            // Floating Badge - Correctly aligned inside Box
            Surface(
                modifier = Modifier.align(Alignment.BottomStart).padding(32.dp),
                color = GildedGold,
                shape = RoundedCornerShape(24.dp),
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Timer, null, tint = Color.Black, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "LIMITED TIME SALE",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 9.sp),
                        color = Color.Black
                    )
                }
            }
        }
    }
}

@Composable
fun CommissionStat(value: String, label: String) {
    Column {
        Text(value, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Color.White)
        Text(label, style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp), color = Color.White.copy(alpha = 0.4f))
    }
}

@Composable
fun FestivalSaleBanner(navController: NavController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .height(280.dp)
            .clickable { navController.navigate(Screen.Explore.route) },
        shape = RoundedCornerShape(32.dp),
        color = Color(0xFF4E342E) // Deep earthy brown for Akshaya Tritiya
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background grid/dots
            Canvas(modifier = Modifier.fillMaxSize()) {
                val gridStep = 20.dp.toPx()
                for (x in 0..size.width.toInt() step gridStep.toInt()) {
                    for (y in 0..size.height.toInt() step gridStep.toInt()) {
                        drawCircle(Color.White.copy(alpha = 0.05f), radius = 1.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x.toFloat(), y.toFloat()))
                    }
                }
            }
            
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = GildedGold,
                    modifier = Modifier.size(40.dp)
                )
                Text(
                    text = "ETERNAL WEALTH",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold),
                    color = GildedGold.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Akshaya Tritiya",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold, 
                        fontStyle = FontStyle.Italic,
                        fontSize = 28.sp
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "THE ETERNAL PROSPERITY",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = Color.Black.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    color = GildedGold,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text(
                        text = "SALE",
                        style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Black, letterSpacing = 2.sp),
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                    )
                }
            }
            
            // Decorative icons
            Icon(
                imageVector = Icons.Default.CurrencyExchange,
                contentDescription = null,
                tint = GildedGold,
                modifier = Modifier.align(Alignment.TopStart).padding(24.dp).size(32.dp)
            )
            Icon(
                imageVector = Icons.Default.Savings,
                contentDescription = null,
                tint = GildedGold,
                modifier = Modifier.align(Alignment.TopEnd).padding(24.dp).size(32.dp)
            )
        }
    }
}

@Composable
fun LatestUploadsSection(navController: NavController) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.History, null, tint = FigmaCyan, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "LATEST UPLOADS",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Text(
                text = "FRESH DROPS",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(latestArtworks) { art: ArtSummary ->
                MasterpieceCard(art, modifier = Modifier.width(200.dp), navController = navController)
            }
        }
    }
}

@Composable
fun TrendingMasterpiecesSection(navController: NavController) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.TrendingUp, null, tint = FigmaTeal, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "TRENDING MASTERPIECES",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        val trending = trendingArtworks
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            for (i in trending.indices step 2) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    MasterpieceCard(trending[i], modifier = Modifier.weight(1f), navController = navController)
                    if (i + 1 < trending.size) {
                        MasterpieceCard(trending[i + 1], modifier = Modifier.weight(1f), navController = navController)
                    } else {
                        Box(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun MasterpieceCard(
    art: ArtSummary,
    modifier: Modifier = Modifier,
    navController: NavController
) {
    Card(
        modifier = modifier
            .clickable { navController.navigate("details/${art.id}") },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box {
                AsyncImage(
                    model = if (art.imageUrl.isNotEmpty()) art.imageUrl else art.imageRes,
                    contentDescription = art.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                    placeholder = painterResource(id = art.imageRes),
                    error = painterResource(id = art.imageRes)
                )
                
                Surface(
                    modifier = Modifier.padding(12.dp).align(Alignment.TopEnd),
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = CircleShape
                ) {
                    Icon(
                        Icons.Default.FavoriteBorder,
                        null,
                        tint = Color.White,
                        modifier = Modifier.padding(6.dp).size(16.dp)
                    )
                }
            }
            
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = art.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = art.artist,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = art.price,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Black),
                        color = FigmaTeal
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { /* Add to cart */ },
                        modifier = Modifier.weight(1f).height(36.dp),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = FigmaTeal.copy(alpha = 0.1f), contentColor = FigmaTeal)
                    ) {
                        Text("CART", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { navController.navigate(Screen.Checkout.route) },
                        modifier = Modifier.weight(1f).height(36.dp),
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = FigmaTeal)
                    ) {
                        Text("BUY NOW", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun LeadingVisionariesSection(navController: NavController) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Palette, null, tint = GildedGold, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "LEADING VISIONARIES",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black, letterSpacing = 1.sp),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(leadingArtists) { artist: ArtistSummary ->
                ArtistHomeCard(artist, navController)
            }
        }
    }
}

@Composable
fun ArtistHomeCard(artist: ArtistSummary, navController: NavController) {
    Surface(
        modifier = Modifier
            .width(160.dp)
            .clickable { navController.navigate(Screen.Artists.route) },
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier.size(80.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f)
            ) {
                AsyncImage(
                    model = if (artist.imageUrl.isNotEmpty()) artist.imageUrl else artist.imageRes,
                    contentDescription = artist.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    placeholder = painterResource(id = artist.imageRes),
                    error = painterResource(id = artist.imageRes)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = artist.name,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center
            )
            Text(
                text = artist.style,
                style = MaterialTheme.typography.labelSmall,
                color = FigmaTeal,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ValuePropSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.onBackground.copy(alpha = 0.02f))
            .padding(vertical = 48.dp, horizontal = 24.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ValuePropCard(Icons.Default.LocalShipping, "Worldwide\nShipping", modifier = Modifier.weight(1f))
            ValuePropCard(Icons.Default.SupportAgent, "24/7 Artist\nSupport", modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ValuePropCard(Icons.Default.VerifiedUser, "Secured\nPayments", modifier = Modifier.weight(1f))
            ValuePropCard(Icons.AutoMirrored.Filled.AssignmentReturn, "Easy\nReturns", modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun ValuePropCard(icon: ImageVector, text: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(alpha = 0.05f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Icon(icon, null, tint = FigmaTeal, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, lineHeight = 16.sp),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
fun AppFooter() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF0A0C10)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            BrandLogo(modifier = Modifier.scale(0.8f))
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "Digital sanctuary for artists and collectors.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(32.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "© 2026 ARTsFellow Platform. All Rights Reserved.",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.3f)
            )
        }
    }
}




data class ArtistSummary(val name: String, val style: String, val imageUrl: String = "", val imageRes: Int)

val curatedArtworks = listOf(
    ArtSummary("sacred_cranes", "SACRED CRANES", "H. Zhang", "₹24,500", "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=600", R.drawable.gallery_art_1),
    ArtSummary("lunar_citadel", "LUNAR CITADEL", "V. Drake", "₹32,000", "https://images.unsplash.com/photo-1614728263952-84ea256f9679?q=80&w=600", R.drawable.gallery_art_2),
    ArtSummary("golden_coastline", "GOLDEN COASTLINE", "C. Lorraine", "₹18,500", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=600", R.drawable.gallery_art_3),
    ArtSummary("floral_synergy", "FLORAL SYNERGY", "J. Nakamura", "₹3,400", "https://images.unsplash.com/photo-1490750967868-88aa4486c946?q=80&w=600", R.drawable.floral_art)
)

val trendingArtworks = listOf(
    ArtSummary("abstract_depth", "ABSTRACT DEPTH", "K. Mal", "₹15,000", "https://images.unsplash.com/photo-1541963463532-d68292c34b19?q=80&w=600", R.drawable.gallery_art_1),
    ArtSummary("pink_sanctuary", "PINK SANCTUARY", "L. Rose", "₹42,000", "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=600", R.drawable.gallery_art_2),
    ArtSummary("charcoal_soul", "CHARCOAL SOUL", "A. Ray", "₹9,800", "https://images.unsplash.com/photo-1549490349-8643362247b5?q=80&w=600", R.drawable.gallery_art_1),
    ArtSummary("vr_vision", "VR VISION", "M. Tech", "₹12,000", "https://images.unsplash.com/photo-1614728263952-84ea256f9679?q=80&w=600", R.drawable.gallery_art_2)
)

val latestArtworks = listOf(
    ArtSummary("ethereal_echo", "ETHEREAL ECHO", "S. Nova", "₹12,000", "https://images.unsplash.com/photo-1541701494587-cb58502866ab?q=80&w=600", R.drawable.classical_art),
    ArtSummary("sacred_folk", "SACRED FOLK", "B. Devi", "₹24,500", "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=600", R.drawable.gallery_art_1),
    ArtSummary("textile_narrative", "TEXTILE NARRATIVE", "R. Khan", "₹3,400", "https://images.unsplash.com/photo-1490750967868-88aa4486c946?q=80&w=600", R.drawable.gallery_art_2),
    ArtSummary("monumental_scale", "MONUMENTAL SCALE", "T. Singh", "₹32,000", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=600", R.drawable.gallery_art_3)
)

val leadingArtists = listOf(
    ArtistSummary("Elena V.", "OIL PAINTING", "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?q=80&w=400", R.drawable.gallery_art_1),
    ArtistSummary("Marcus D.", "CHARCOAL", "https://images.unsplash.com/photo-1582555172866-f73bb12a2ab3?q=80&w=400", R.drawable.gallery_art_2),
    ArtistSummary("Anya V.", "WATERCOLOR", "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?q=80&w=400", R.drawable.classical_art),
    ArtistSummary("Zion X.", "SCULPTURE", "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?q=80&w=400", R.drawable.gallery_art_3)
)
