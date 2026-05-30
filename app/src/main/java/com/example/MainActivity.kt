package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.Admission
import com.example.ui.MainViewModel
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

// Global Launch Helpers for Dialing and WhatsApp integration
fun launchDialer(context: Context, phoneNumber: String) {
    try {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Could not open dialer.", Toast.LENGTH_SHORT).show()
    }
}

fun launchWhatsApp(context: Context, phoneNumber: String, message: String) {
    try {
        val url = "https://api.whatsapp.com/send?phone=91$phoneNumber&text=${Uri.encode(message)}"
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
        }
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Could not open WhatsApp. Opening standard dialer...", Toast.LENGTH_SHORT).show()
        launchDialer(context, phoneNumber)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    val admissionsList by viewModel.admissions.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "OM SHRI",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = "CLASSES",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { launchDialer(context, "7575030865") },
                        modifier = Modifier.testTag("action_call_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Call Institute",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { launchWhatsApp(context, "7575030865", "Hello, I want information about Om Shri Classes.") },
                        modifier = Modifier.testTag("action_whatsapp_button")
                    ) {
                        Canvas(modifier = Modifier.size(24.dp)) {
                            // Render custom WhatsApp icon highlight color
                            drawCircle(color = Color(0xFF25D366))
                        }
                        Icon(
                            imageVector = Icons.Default.Chat,
                            contentDescription = "WhatsApp Chat",
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    scrolledContainerColor = Color.White
                ),
                modifier = Modifier.shadow(2.dp)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .testTag("bottom_nav_bar")
            ) {
                NavigationBarItem(
                    selected = viewModel.currentTab == "home",
                    onClick = { viewModel.currentTab = "home" },
                    label = { Text("Home", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_item_home")
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == "courses",
                    onClick = { viewModel.currentTab = "courses" },
                    label = { Text("Courses", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    icon = { Icon(Icons.Default.Book, contentDescription = "Courses") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_item_courses")
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == "gallery",
                    onClick = { viewModel.currentTab = "gallery" },
                    label = { Text("Gallery", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    icon = { Icon(Icons.Default.Collections, contentDescription = "Gallery") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_item_gallery")
                )
                NavigationBarItem(
                    selected = viewModel.currentTab == "support",
                    onClick = { viewModel.currentTab = "support" },
                    label = { Text("Enquire", fontWeight = FontWeight.SemiBold, fontSize = 10.sp) },
                    icon = { Icon(Icons.Default.Chat, contentDescription = "Enquiry Form") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    modifier = Modifier.testTag("nav_item_support")
                )
            }
        },
        floatingActionButton = {
            // Floating WhatsApp button with pulsation or ring styling
            FloatingActionButton(
                onClick = { launchWhatsApp(context, "7575030865", "Hello, I want information about Om Shri Classes.") },
                containerColor = Color(0xFF25D366),
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier
                    .padding(bottom = 8.dp)
                    .shadow(8.dp, CircleShape)
                    .testTag("floating_whatsapp_fab")
            ) {
                Icon(
                    imageVector = Icons.Default.Chat,
                    contentDescription = "Instant Enquiry",
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFCF9F5))
                .padding(innerPadding)
        ) {
            // Router switching among layouts
            AnimatedContent(
                targetState = viewModel.currentTab,
                transitionSpec = {
                    fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
                },
                label = "NavigationTransition"
            ) { targetTab ->
                when (targetTab) {
                    "home" -> HomeScreen(viewModel = viewModel, onCallClick = { launchDialer(context, "7575030865") })
                    "courses" -> CoursesScreen(viewModel = viewModel)
                    "gallery" -> GalleryScreen(viewModel = viewModel)
                    "support" -> SupportEnquiryScreen(viewModel = viewModel, admissions = admissionsList)
                }
            }

            // Interactive Immersive Lightbox Screen Overlay
            viewModel.lightboxImageUri?.let { imageUri ->
                LightboxDialog(
                    imageUri = imageUri,
                    onDismiss = { viewModel.lightboxImageUri = null }
                )
            }
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// SCREEN 1: HOME SCREEN (Hero, Highlights, About Parul Ben)
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
@Composable
fun HomeScreen(viewModel: MainViewModel, onCallClick: () -> Unit) {
    val context = LocalContext.current
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("home_screen_scroll"),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Hero Section featuring Luxury radial-gradient aesthetic
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(32.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF6B1B29), // Deep Maroon
                                Color(0xFF450F18)
                            )
                        )
                    )
                    .border(1.dp, Color(0xFFD4AF37).copy(alpha = 0.3f), RoundedCornerShape(32.dp))
                    .padding(24.dp)
                    .testTag("hero_banner")
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Golden Tagline badge
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFD4AF37).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFFD4AF37), RoundedCornerShape(12.dp))
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "TRANSFORM PASSION TO INCOME",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFD4AF37),
                                letterSpacing = 1.sp
                            )
                        )
                    }

                    Text(
                        text = "Professional Sewing & Fashion Designing Institute",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontFamily = FontFamily.Serif
                        )
                    )

                    Text(
                        text = "Learn cutting, stitching, designer blouse making, dress making, western wear, sewing machine training, and boutique skills with expert guidance of Parul Ben.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color.White.copy(alpha = 0.85f),
                            lineHeight = 22.sp
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { viewModel.currentTab = "support" },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFD4AF37),
                                contentColor = Color(0xFF450F18)
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hero_join_button")
                        ) {
                            Text("Join Now", fontWeight = FontWeight.Bold)
                        }

                        OutlinedButton(
                            onClick = onCallClick,
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = Color.White
                            ),
                            border = BorderStroke(1.dp, Color.White),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("hero_contact_button")
                        ) {
                            Text("Contact Us", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Statistics / Pricing / Quick Info Panel Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Course Fee Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(24.dp))
                        .shadow(2.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFFFF0F2), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.WorkspacePremium,
                                contentDescription = "Affordable Price",
                                tint = Color(0xFF6B1B29)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Course Fee",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "₹12,000",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF6B1B29),
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            text = "Highly Affordable",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFD4AF37),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Batch Timing Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(24.dp))
                        .shadow(2.dp, RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFFFF9FA), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Timings",
                                tint = Color(0xFFD4AF37)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Batch Timings",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Morn / Eve",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF33161A),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Flexible Batches",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        // About Description
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "About Om Shri Classes",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = Color(0xFF6B1B29),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                )
                Text(
                    text = "Om Shri Classes is a professional sewing and fashion designing institute dedicated to helping women and girls learn practical tailoring skills, creative designing techniques, and boutique-level craftsmanship. Our goal is to help students gain confidence, develop income-generating skills, and build successful careers.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF7A585C),
                    lineHeight = 22.sp
                )
            }
        }

        // Instructor / Owner Profile Section
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color(0xFFD4AF37).copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                    .shadow(4.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(Color(0xFFFFF0F2), Color(0xFFF3ECE0))
                                    ),
                                    CircleShape
                                )
                                .border(1.5.dp, Color(0xFFD4AF37), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Instructor Logo",
                                tint = Color(0xFF6B1B29),
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "Parul Ben",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6B1B29)
                                )
                            )
                            Text(
                                text = "Founder & Head Instructor",
                                style = MaterialTheme.typography.labelLarge,
                                color = Color(0xFFD4AF37),
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Divider(color = Color(0xFFF2E8DF), thickness = 1.dp)

                    Text(
                        text = "Why choose our expert guidance?",
                        style = MaterialTheme.typography.titleSmall,
                        color = Color(0xFF6B1B29),
                        fontWeight = FontWeight.Bold
                    )

                    // Profile highlights list
                    val highlights = listOf(
                        "Personal Guidance" to "Direct counseling on tailoring, cutting, and fit measurements.",
                        "Practical Learning" to "80% practical crafting on actual fabric patterns instead of just reading.",
                        "Industry Techniques" to "Modern methodologies to scale stitching speeds and work cleaner.",
                        "Boutique Skills" to "Master delicate hems, design zippers, backless blouses, and borders.",
                        "Creative Environment" to "Comfortable classes for domestic tailor aspirants and young students."
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        highlights.forEach { highlight ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Highlight Icon",
                                    tint = Color(0xFF25D366),
                                    modifier = Modifier.size(18.dp)
                                )
                                Column {
                                    Text(
                                        text = highlight.first,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = Color(0xFF33161A)
                                    )
                                    Text(
                                        text = highlight.second,
                                        fontSize = 12.sp,
                                        color = Color(0xFF7A585C)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Image Gallery Quick Link Showcase ("Where is the image gallery?" Solution!)
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F2)),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color(0xFF6B1B29).copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                    .shadow(3.dp, RoundedCornerShape(24.dp)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Design Gallery",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = Color(0xFF6B1B29),
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Serif
                                )
                            )
                            Text(
                                text = "Browse gorgeous student fashion creations",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color(0xFF7A585C)
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.Collections,
                            contentDescription = "Gallery Showcase",
                            tint = Color(0xFFD4AF37)
                        )
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val previews = listOf(
                            "https://www.dropbox.com/scl/fi/6lq1ydxb7l8lect6v3iz3/IMG-20260327-WA0023.jpg?rlkey=o55ffe7e107fbtu5fwoolihmy&st=cjxk2wom&raw=1" to "Blouse Designs",
                            "https://www.dropbox.com/scl/fi/y5bbmca3af04qgakdiw7l/IMG-20260327-WA0018-removebg-preview.png?rlkey=atar75hkgt1c2q3h5eu1qhnvo&st=q5y7vyti&raw=1" to "Designer Dresses"
                        )
                        previews.forEach { preview ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(130.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(16.dp))
                            ) {
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(preview.first)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = preview.second,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .fillMaxWidth()
                                        .background(Color.Black.copy(alpha = 0.6f))
                                        .padding(vertical = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = preview.second,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = { viewModel.currentTab = "gallery" },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6B1B29),
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("View Full Photo Gallery 📸", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Testimonials / Student Stories Carousel (Dynamic list in home)
        item {
            Column(
                modifier = Modifier.fillMaxWidth().testTag("testimonials_holder"),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Stories of Success",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = Color(0xFF6B1B29),
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif
                        )
                    )
                    
                    OutlinedButton(
                        onClick = { viewModel.showReviewSheet = !viewModel.showReviewSheet },
                        border = BorderStroke(1.dp, Color(0xFF6B1B29)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = Color(0xFF6B1B29)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("toggle_review_form")
                    ) {
                        Text(if (viewModel.showReviewSheet) "Close Form" else "Write Review ✍️", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                if (viewModel.reviewSuccessMessage != null) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                        modifier = Modifier.fillMaxWidth().clickable { viewModel.reviewSuccessMessage = null },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Check, contentDescription = "Success", tint = Color(0xFF2E7D32))
                            Text(
                                text = viewModel.reviewSuccessMessage ?: "",
                                color = Color(0xFF2E7D32),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1f)
                            )
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color(0xFF2E7D32), modifier = Modifier.size(16.dp))
                        }
                    }
                }

                // Inline form block
                AnimatedVisibility(visible = viewModel.showReviewSheet) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9FA)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFF6B1B29).copy(alpha = 0.2f), RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "Share Your Experience",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF6B1B29),
                                fontWeight = FontWeight.Bold
                            )

                            OutlinedTextField(
                                value = viewModel.reviewFormName,
                                onValueChange = { viewModel.reviewFormName = it },
                                label = { Text("Your Name") },
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF6B1B29),
                                    unfocusedBorderColor = Color(0xFFF2E8DF)
                                ),
                                modifier = Modifier.fillMaxWidth().testTag("review_name_input")
                            )

                            Column {
                                Text(
                                    text = "Your Rating:",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF6B1B29),
                                    fontWeight = FontWeight.SemiBold
                                )
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    (1..5).forEach { stars ->
                                        val isStarred = viewModel.reviewFormRating >= stars
                                        IconButton(
                                            onClick = { viewModel.reviewFormRating = stars },
                                            modifier = Modifier.size(36.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Star,
                                                contentDescription = "$stars Stars",
                                                tint = if (isStarred) Color(0xFFD4AF37) else Color(0xFFD4AF37).copy(alpha = 0.25f),
                                                modifier = Modifier.size(28.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = viewModel.reviewFormComment,
                                onValueChange = { viewModel.reviewFormComment = it },
                                label = { Text("Your Feedback Review") },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().height(100.dp).testTag("review_comment_input"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF6B1B29),
                                    unfocusedBorderColor = Color(0xFFF2E8DF)
                                )
                            )

                            Button(
                                onClick = { 
                                    if (viewModel.reviewFormName.isNotBlank() && viewModel.reviewFormComment.isNotBlank()) {
                                        viewModel.submitReview()
                                        viewModel.showReviewSheet = false
                                    }
                                },
                                enabled = viewModel.reviewFormName.isNotBlank() && viewModel.reviewFormComment.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF6B1B29),
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth().testTag("submit_review_button")
                            ) {
                                Text("Submit Review", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Render reviews
                viewModel.reviewsList.forEach { review ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = review.name,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF33161A),
                                        fontSize = 15.sp
                                    )
                                    Text(
                                        text = review.role,
                                        color = Color(0xFFD4AF37),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Row {
                                    repeat(review.rating) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = "Star",
                                            tint = Color(0xFFD4AF37),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    repeat(5 - review.rating) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = "Star",
                                            tint = Color(0xFFD4AF37).copy(alpha = 0.2f),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "\"${review.comment}\"",
                                fontSize = 13.sp,
                                fontStyle = FontStyle.Italic,
                                color = Color(0xFF7A585C),
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// SCREEN 2: COURSES SECTION (Search & Gorgeous Cards)
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
data class CourseItem(
    val title: String,
    val description: String,
    val benefits: List<String>,
    val icon: ImageVector,
    val level: String,
    val categories: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoursesScreen(viewModel: MainViewModel) {
    val courses = remember {
        listOf(
            CourseItem(
                "Basic to Advanced Tailoring",
                "Complete comprehensive package starting from sewing machine basics to constructing elegant garments.",
                listOf("Beginner-friendly", "Full step-by-step guidance", "Pristine boutique finishing"),
                Icons.Default.Architecture,
                "Comprehensive",
                listOf("Beginner", "Indian Wear")
            ),
            CourseItem(
                "Cutting & Stitching",
                "Learn accurate layout preparation, chalk markings, and clean cutting methods for various fabrics.",
                listOf("Perfect measurements", "Material optimization", "Error-free stitching setups"),
                Icons.Default.Style,
                "Fundamentals",
                listOf("Beginner", "Indian Wear")
            ),
            CourseItem(
                "Designer Blouse Making",
                "Master high-end designer blouses like princess cut, katori, padded, collar-neck, and custom back styles.",
                listOf("Highly in-demand skills", "Boutique-grade standards", "Premium side fitting secrets"),
                Icons.Default.Brush,
                "Boutique Special",
                listOf("Advanced", "Specialization", "Indian Wear")
            ),
            CourseItem(
                "Dress Making",
                "Create spectacular dresses, Kurtis, Anarkali, salwar suits, and elegant custom ethnic tops.",
                listOf("Fashion-oriented designs", "Perfect pattern drafting", "Flawless stylish flares"),
                Icons.Default.Checkroom,
                "Ethnic Classic",
                listOf("Indian Wear", "Advanced")
            ),
            CourseItem(
                "Western Wear Designing",
                "Design contemporary modern silhouettes, tops, trousers, skirts, and trendy western patterns.",
                listOf("Youthful modern styling", "Commercial size layouts", "International fashion motifs"),
                Icons.Default.Star,
                "Premium Art",
                listOf("Western Wear", "Advanced")
            ),
            CourseItem(
                "Sewing Machine Training",
                "Onboarding to industrial, computerized, and domestic tailoring machines with repair training.",
                listOf("Speed mastery techniques", "Operational maintenance", "Troubleshooting needle issues"),
                Icons.Default.Settings,
                "Core Technical",
                listOf("Beginner", "Accessories")
            ),
            CourseItem(
                "Boutique Management Basics",
                "How to open, source fabrics, calculate pricing profitably, and manage client order books.",
                listOf("Business launching strategies", "Income sheet planning", "Surat market sourcing map"),
                Icons.Default.BusinessCenter,
                "Career Launch",
                listOf("Specialization")
            ),
            CourseItem(
                "Professional Finishing Techniques",
                "Secrets of boutique level finishing, invisible hems, zip attachments, piping, and pressing.",
                listOf("Zero-defect final products", "Invisible borders", "High customer delight"),
                Icons.Default.WorkspacePremium,
                "Master Finishing",
                listOf("Advanced", "Specialization", "Accessories")
            )
        )
    }

    val filteredCourses = remember(viewModel.courseSearchQuery, viewModel.selectedCourseCategory) {
        courses.filter { course ->
            val matchesSearch = viewModel.courseSearchQuery.isBlank() ||
                    course.title.contains(viewModel.courseSearchQuery, ignoreCase = true) ||
                    course.description.contains(viewModel.courseSearchQuery, ignoreCase = true)

            val matchesCategory = viewModel.selectedCourseCategory == "All" ||
                    course.categories.contains(viewModel.selectedCourseCategory)

            matchesSearch && matchesCategory
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .testTag("courses_screen_layout"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // High-end course title
        Column {
            Text(
                text = "Our Specialized Curriculum",
                style = MaterialTheme.typography.titleLarge.copy(
                    color = Color(0xFF6B1B29),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
            )
            Text(
                text = "Select from 8 comprehensive programs designed to build high-income styling careers.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF7A585C)
            )
        }

        // Elegant Search bar
        TextField(
            value = viewModel.courseSearchQuery,
            onValueChange = { viewModel.courseSearchQuery = it },
            placeholder = { Text("Search programs e.g. Blouse, Tailoring...") },
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(20.dp))
                .testTag("course_search_bar"),
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search icon") },
            trailingIcon = {
                if (viewModel.courseSearchQuery.isNotBlank()) {
                    IconButton(onClick = { viewModel.courseSearchQuery = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear")
                    }
                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = Color(0xFF33161A),
                unfocusedTextColor = Color(0xFF33161A)
            ),
            shape = RoundedCornerShape(20.dp)
        )

        // Dynamic, category filter chips row
        val categoryOptions = listOf("All", "Beginner", "Advanced", "Specialization", "Western Wear", "Indian Wear", "Accessories")
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .testTag("course_category_row")
        ) {
            items(categoryOptions) { category ->
                val isSelected = viewModel.selectedCourseCategory == category
                Box(
                    modifier = Modifier
                        .background(
                            color = if (isSelected) Color(0xFF6B1B29) else Color(0xFFFFF0F2),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = if (isSelected) Color(0xFFD4AF37) else Color(0xFFF2E8DF),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .clickable { viewModel.selectedCourseCategory = category }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                        .testTag("chip_$category")
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) Color(0xFFD4AF37) else Color(0xFF6B1B29),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    )
                }
            }
        }

        // Course listings
        if (filteredCourses.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No courses match your query.",
                    color = Color.Gray,
                    fontWeight = FontWeight.SemiBold
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredCourses) { course ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(24.dp))
                            .shadow(2.dp, RoundedCornerShape(24.dp))
                            .testTag("course_card_${course.title.replace(" ", "_")}"),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .background(Color(0xFFFFF0F2), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = course.icon,
                                        contentDescription = course.title,
                                        tint = Color(0xFF6B1B29),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }

                                // Level Tag
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFF9F5EA), RoundedCornerShape(8.dp))
                                        .border(1.dp, Color(0xFFD4AF37).copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = course.level,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFD4AF37)
                                    )
                                }
                            }

                            Text(
                                text = course.title,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF33161A),
                                    fontFamily = FontFamily.Serif
                                )
                            )

                            // Category Tags list inside Course Card
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
                            ) {
                                course.categories.forEach { cat ->
                                    Box(
                                        modifier = Modifier
                                            .background(Color(0xFFFFF0F2), RoundedCornerShape(8.dp))
                                            .border(1.dp, Color(0xFF6B1B29).copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = cat,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF6B1B29)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = course.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF7A585C),
                                fontSize = 13.sp,
                                lineHeight = 18.sp
                            )

                            Divider(color = Color(0xFFF5F2ED), thickness = 1.dp)

                            // Benefits
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                course.benefits.forEach { benefit ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Benefit Icon",
                                            tint = Color(0xFF25D366),
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = benefit,
                                            fontSize = 12.sp,
                                            color = Color(0xFF33161A),
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            // Enquire Now CTA link within Card
                            Button(
                                onClick = {
                                    viewModel.formCourseInterested = course.title
                                    viewModel.currentTab = "support"
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF6B1B29),
                                    contentColor = Color.White
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Select & Enquire About Course")
                            }
                        }
                    }
                }
                
                item {
                    Spacer(modifier = Modifier.height(30.dp))
                }
            }
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// SCREEN 3: PHOTO GALLERY SECTION (Dropbox Grid + Lightbox Zoom overlay)
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
@Composable
fun GalleryScreen(viewModel: MainViewModel) {
    val context = LocalContext.current
    
    // Categorized student work
    val allImages = remember {
        listOf(
            Triple(
                "https://www.dropbox.com/scl/fi/6lq1ydxb7l8lect6v3iz3/IMG-20260327-WA0023.jpg?rlkey=o55ffe7e107fbtu5fwoolihmy&st=cjxk2wom&raw=1",
                "Elegant Designer Blouse with Premium Gold Stitchwork",
                "Blouses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/1h0vq8hoyzdazkfdjws58/IMG-20260327-WA0020.jpg?rlkey=m98u8zv4k8jeml7a3idqfmcj9&st=fwsceun6&raw=1",
                "Stunning Royal Suit with Intricate Pattern Drafts",
                "Dresses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/y5bbmca3af04qgakdiw7l/IMG-20260327-WA0018-removebg-preview.png?rlkey=atar75hkgt1c2q3h5eu1qhnvo&st=q5y7vyti&raw=1",
                "Modern Boutique Flare Dress with Custom Stitch Styling",
                "Dresses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/tfn90avoa7n5mjwv0svlj/IMG-20260327-WA0024.jpg?rlkey=h6zgbuyhfbnwdc6u2xed0pw7s&st=wbjy4hdf&raw=1",
                "Premium Traditional Embroidered Blouse Creation",
                "Blouses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/6lq1ydxb7l8lect6v3iz3/IMG-20260327-WA0023.jpg?rlkey=o55ffe7e107fbtu5fwoolihmy&st=cjxk2wom&raw=1",
                "Royal Bridal Silk Blouse with Handcrafted Lining",
                "Blouses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/1h0vq8hoyzdazkfdjws58/IMG-20260327-WA0020.jpg?rlkey=m98u8zv4k8jeml7a3idqfmcj9&st=fwsceun6&raw=1",
                "Precision Neckline Cutting and Stitching Demo",
                "Stitching Details"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/y5bbmca3af04qgakdiw7l/IMG-20260327-WA0018-removebg-preview.png?rlkey=atar75hkgt1c2q3h5eu1qhnvo&st=q5y7vyti&raw=1",
                "Designer Gown with Overlap Flares & Custom Backing",
                "Dresses"
            ),
            Triple(
                "https://www.dropbox.com/scl/fi/tfn90avoa7n5mjwv0svlj/IMG-20260327-WA0024.jpg?rlkey=h6zgbuyhfbnwdc6u2xed0pw7s&st=wbjy4hdf&raw=1",
                "Double Stitch Seaming Practice Layout Sheets",
                "Stitching Details"
            )
        )
    }

    val galleryCategories = listOf("All", "Blouses", "Dresses", "Stitching Details")

    val filteredList = remember(viewModel.selectedGalleryCategory) {
        if (viewModel.selectedGalleryCategory == "All") {
            allImages
        } else {
            allImages.filter { it.third == viewModel.selectedGalleryCategory }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "Our Customer Creations",
                style = MaterialTheme.typography.titleLarge.copy(
                    color = Color(0xFF6B1B29),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
            )
            Text(
                text = "Beautiful outfits and designs created through the skills learned at Om Shri Classes.",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF7A585C)
            )
        }

        // Horizontal Category Filter list
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(galleryCategories) { category ->
                val isSelected = viewModel.selectedGalleryCategory == category
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) Color(0xFF6B1B29) else Color.White,
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (isSelected) Color(0xFF6B1B29) else Color(0xFFF2E8DF)
                    ),
                    modifier = Modifier
                        .clickable { viewModel.selectedGalleryCategory = category }
                        .testTag("gallery_filter_$category")
                ) {
                    Text(
                        text = category,
                        color = if (isSelected) Color.White else Color(0xFF6B1B29),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        if (filteredList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No images found in this category.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        } else {
            // 2-column Grid of design images
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filteredList) { (uri, description, category) ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(16.dp))
                            .shadow(2.dp, RoundedCornerShape(16.dp))
                            .clickable { viewModel.lightboxImageUri = uri }
                            .testTag("gallery_image_card_${uri.takeLast(10)}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                                    .background(Color(0xFFFFF0F2))
                            ) {
                                AsyncImage(
                                    model = ImageRequest.Builder(context)
                                        .data(uri)
                                        .crossfade(true)
                                        .build(),
                                    contentDescription = description,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                                
                                // Category badge tag inside card
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(8.dp)
                                        .background(Color(0xFFD4AF37), RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = category,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color(0xFF450F18),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp
                                        )
                                    )
                                }
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = description,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF33161A),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Click to Zoom",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFD4AF37),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// OVERLAY DIALOG: FULLSCREEN ZOOMABLE LIGHTBOX COMPOSE
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
@Composable
fun LightboxDialog(imageUri: String, onDismiss: () -> Unit) {
    val context = LocalContext.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.95f))
                .clickable { onDismiss() }
                .testTag("lightbox_overlay"),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                // Image
                Card(
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, Color(0xFFD4AF37)),
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .fillMaxHeight(0.75f)
                        .shadow(12.dp, RoundedCornerShape(16.dp))
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(imageUri)
                            .crossfade(true)
                            .build(),
                        contentDescription = "Zoomed Outfit",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Dismiss Button
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White
                    ),
                    shape = CircleShape,
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close View",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Close Fullscreen")
                }
            }
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// SCREEN 4: ADMISSIONS, MOCK MAP, LOCAL PERSISTED LEDGER
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportEnquiryScreen(viewModel: MainViewModel, admissions: List<Admission>) {
    val context = LocalContext.current
    var activeSubTab by remember { mutableStateOf("form") } // "form" or "admin"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Enquire Page title & Subtabs
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Enquiries & Admissions",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = Color(0xFF6B1B29),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif
                    )
                )
                Text(
                    text = "Join Parul Ben's premium institute in Kamrej, Surat",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray
                )
            }
        }

        // Toggle buttons for User vs Teacher view of persistence entries
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFFFF0F2))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Button(
                onClick = { activeSubTab = "form" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeSubTab == "form") Color(0xFF6B1B29) else Color.Transparent,
                    contentColor = if (activeSubTab == "form") Color.White else Color(0xFF6B1B29)
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("subtab_form_button"),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Join Class", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }

            Button(
                onClick = { activeSubTab = "admin" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeSubTab == "admin") Color(0xFF6B1B29) else Color.Transparent,
                    contentColor = if (activeSubTab == "admin") Color.White else Color(0xFF6B1B29)
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("subtab_admin_button"),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Submissions (${admissions.size})", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        if (activeSubTab == "form") {
            // Live enrollment interactive form
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(24.dp))
                    .shadow(3.dp, RoundedCornerShape(24.dp))
                    .testTag("admission_form_card"),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Enroll / Enquiry Form",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF450F18),
                        fontFamily = FontFamily.Serif
                    )

                    // Error states
                    viewModel.formErrorMessage?.let { err ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFF0F2), RoundedCornerShape(8.dp))
                                .border(1.dp, Color.Red.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Text(text = err, color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    // Success states
                    viewModel.formSuccessMessage?.let { success ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFF2E7D32).copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    text = success,
                                    color = Color(0xFF2E7D32),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { viewModel.resetFormStatus() },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.align(Alignment.End)
                                ) {
                                    Text("Done", color = Color.White, fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    // Inputs
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Full Name *", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF33161A))
                        OutlinedTextField(
                            value = viewModel.formFullName,
                            onValueChange = { viewModel.formFullName = it },
                            placeholder = { Text("Enter student's full name") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("form_input_name"),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF6B1B29),
                                unfocusedBorderColor = Color(0xFFF2E8DF)
                            )
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Mobile Number (WhatsApp) *", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF33161A))
                        OutlinedTextField(
                            value = viewModel.formMobileNumber,
                            onValueChange = {
                                // Max 10 chars
                                if (it.length <= 10) viewModel.formMobileNumber = it
                            },
                            placeholder = { Text("Enter 10-digit mobile number") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("form_input_phone"),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF6B1B29),
                                unfocusedBorderColor = Color(0xFFF2E8DF)
                            )
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Course Interested In", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF33161A))

                        // Selection Row
                        val courses = listOf(
                            "Basic to Advanced Tailoring",
                            "Cutting & Stitching",
                            "Designer Blouse Making",
                            "Dress Making",
                            "Western Wear Designing",
                            "Sewing Machine Training",
                            "Boutique Management Basics",
                            "Professional Finishing Techniques"
                        )
                        var expanded by remember { mutableStateOf(false) }

                        Box(modifier = Modifier.fillMaxWidth()) {
                            OutlinedButton(
                                onClick = { expanded = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("form_course_select_btn"),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color(0xFFF2E8DF)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF33161A))
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = viewModel.formCourseInterested, fontSize = 14.sp)
                                    Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
                                }
                            }

                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false },
                                modifier = Modifier
                                    .fillMaxWidth(0.85f)
                                    .background(Color.White)
                            ) {
                                courses.forEach { courseName ->
                                    DropdownMenuItem(
                                        text = { Text(courseName, color = Color(0xFF33161A)) },
                                        onClick = {
                                            viewModel.formCourseInterested = courseName
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Queries / Message", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF33161A))
                        OutlinedTextField(
                            value = viewModel.formMessage,
                            onValueChange = { viewModel.formMessage = it },
                            placeholder = { Text("Any specific timing preference or query...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(90.dp)
                                .testTag("form_input_message"),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF6B1B29),
                                unfocusedBorderColor = Color(0xFFF2E8DF)
                            )
                        )
                    }

                    // Unified high-conversion direct WhatsApp submission button
                    Button(
                        onClick = {
                            if (viewModel.formFullName.isBlank()) {
                                viewModel.formErrorMessage = "Please enter your full name"
                            } else if (viewModel.formMobileNumber.isBlank() || viewModel.formMobileNumber.length < 10) {
                                viewModel.formErrorMessage = "Please enter a valid 10-digit mobile number"
                            } else {
                                val name = viewModel.formFullName
                                val mobile = viewModel.formMobileNumber
                                val courseValue = viewModel.formCourseInterested
                                val customMsg = viewModel.formMessage

                                // Save locally in Room DB first so Parul Ben sees it in Admin panel
                                viewModel.submitAdmissionForm()

                                // Construct beautiful WhatsApp message and launch directly
                                val fullWhatsAppMsg = "Namaste Parul Ben,\n\n" +
                                        "I want to enquire about Batch Admission at *Om Shri Classes*:\n\n" +
                                        "👤 *Full Name:* $name\n" +
                                        "📞 *Mobile:* $mobile\n" +
                                        "🎓 *Course:* $courseValue\n" +
                                        "💬 *Queries:* ${if (customMsg.isBlank()) "I want to join your learning batch." else customMsg}\n\n" +
                                        "Please let me know the starting dates and batch times. Thank you!"

                                launchWhatsApp(context, "7575030865", fullWhatsAppMsg)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF25D366), // WhatsApp Green
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("form_submit_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Chat,
                            contentDescription = "WhatsApp Icon",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Submit & Enquire on WhatsApp 💬",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            // Contact & Physical Location details Screen Panel
            ContactDetailsCard(context = context)

        } else {
            // BACKEND LEDGER (Admissions list)
            if (admissions.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 48.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MailOutline,
                            contentDescription = "No submissions",
                            tint = Color.Gray,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            text = "No submissions yet.",
                            color = Color.Gray,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Submit an enquiry in 'Join Class' to see it populated here physically!",
                            color = Color.Gray,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Submitted Student Inquiries (Room DB):",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6B1B29),
                        fontSize = 14.sp
                    )

                    admissions.forEach { admission ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (admission.isContacted) Color(0xFFF9F5EA) else Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    1.dp,
                                    if (admission.isContacted) Color(0xFFD4AF37).copy(alpha = 0.5f) else Color(0xFFF2E8DF),
                                    RoundedCornerShape(16.dp)
                                ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = admission.fullName,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp,
                                            color = Color(0xFF33161A)
                                        )
                                        Text(
                                            text = "Phone: +91 ${admission.mobileNumber}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = Color(0xFF7A585C)
                                        )
                                    }

                                    // Checkbox/Status indicating whether Parul Ben contacted them
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = if (admission.isContacted) "Contacted" else "Pending",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (admission.isContacted) Color(0xFFE5A93B) else Color.Gray
                                        )
                                        Checkbox(
                                            checked = admission.isContacted,
                                            onCheckedChange = { isChecked ->
                                                viewModel.markAdmissionContacted(admission.id, isChecked)
                                            },
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = Color(0xFFD4AF37),
                                                checkmarkColor = Color(0xFF450F18)
                                            )
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFFFCF9F5), RoundedCornerShape(8.dp))
                                        .padding(8.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = "COURSE: ${admission.courseName}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color(0xFF6B1B29)
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = if (admission.message.isBlank()) "No queries submitted." else admission.message,
                                            fontSize = 12.sp,
                                            color = Color(0xFF7A585C)
                                        )
                                    }
                                }

                                // Interactive Quick actions
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Direct Call Student button
                                    Button(
                                        onClick = { launchDialer(context, admission.mobileNumber) },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFFFFF0F2),
                                            contentColor = Color(0xFF6B1B29)
                                        ),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Default.Phone, contentDescription = "Call", modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Call", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }

                                    // Direct WhatsApp Student button
                                    Button(
                                        onClick = {
                                            val rep = "Hello ${admission.fullName}, this is Parul Ben from Om Shri Classes. We received your query for the '${admission.courseName}' course."
                                            launchWhatsApp(context, admission.mobileNumber, rep)
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFFE8F5E9),
                                            contentColor = Color(0xFF2E7D32)
                                        ),
                                        modifier = Modifier.weight(1.2f)
                                    ) {
                                        Icon(Icons.Default.Chat, contentDescription = "WA", modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("WhatsApp", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }

                                    // Remove Record button
                                    IconButton(
                                        onClick = { viewModel.deleteAdmission(admission.id) },
                                        modifier = Modifier.background(Color(0xFFFFF0F2), CircleShape)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Delete Inquiry",
                                            tint = Color.Red,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
// SCREEN ACCESSIBLE HELPER: CONTACT DETAILS CARD WITH MOCK GOOGLE MAP
// ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
@Composable
fun ContactDetailsCard(context: Context) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFF2E8DF), RoundedCornerShape(24.dp))
            .shadow(3.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Contact Details",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF450F18),
                fontFamily = FontFamily.Serif
            )

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Person, contentDescription = "Owner", tint = Color(0xFFD4AF37))
                    Column {
                        Text("Founder / Owner", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        Text("Parul Ben", fontSize = 14.sp, color = Color(0xFF33161A), fontWeight = FontWeight.Bold)
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Phone, contentDescription = "Phone", tint = Color(0xFFD4AF37))
                    Column {
                        Text("Mobile Number", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        Text("+91 7575 030 865", fontSize = 14.sp, color = Color(0xFF33161A), fontWeight = FontWeight.Bold)
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Location", tint = Color(0xFFD4AF37))
                    Column {
                        Text("Academy Location", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                        Text("Kamrej, Surat, Gujarat", fontSize = 14.sp, color = Color(0xFF33161A), fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Beautiful Static Interactive Map Mockup representing Kamrej, Surat setup
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, Color(0xFFD4AF37).copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .background(Color(0xFFF9F5EA))
                    .clickable { launchDialer(context, "7575030865") },
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Map Marker",
                    tint = Color(0xFF6B1B29),
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Om Shri Classes (Surat, Kamrej)",
                    color = Color(0xFF6B1B29),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
                Text(
                    text = "Tap to call & get directions",
                    color = Color(0xFFD4AF37),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
