package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.CheckCircle

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.core.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel) {
    val currentMessages by viewModel.currentMessages.collectAsStateWithLifecycle()
    val isTyping by viewModel.isTyping.collectAsStateWithLifecycle()
    val streamingResponse by viewModel.streamingResponse.collectAsStateWithLifecycle()
    var inputText by remember { mutableStateOf("") }
    var showHistoryDialog by remember { mutableStateOf(false) }
    var showPremiumSelection by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.background,
                modifier = Modifier.width(300.dp)
            ) {
                Spacer(Modifier.height(16.dp))
                // Profile Section Header
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Filled.Person, contentDescription = "Profile", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(12.dp))
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text("User Profile", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text("Free Plan", color = com.example.ui.theme.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
                HorizontalDivider(color = com.example.ui.theme.BorderGray)
                
                Spacer(Modifier.height(8.dp))
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                    label = { Text("New Chat") },
                    selected = false,
                    onClick = { 
                        viewModel.startNewSession()
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text("Chat History") },
                    selected = false,
                    onClick = { 
                        showHistoryDialog = true
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Filled.Star, contentDescription = null) },
                    label = { Text("Premium Plans") },
                    selected = false,
                    onClick = { 
                        showPremiumSelection = true
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) },
                    label = { Text("Logout") },
                    selected = false,
                    onClick = { 
                        showLogoutDialog = true
                        scope.launch { drawerState.close() }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                Spacer(Modifier.weight(1f))
            }
        }
    ) {
        Scaffold(
            topBar = {
                Column {
                    TopAppBar(
                        title = { 
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .clickable { scope.launch { drawerState.open() } }
                                    .padding(vertical = 4.dp, horizontal = 0.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Box(modifier = Modifier.size(16.dp).background(Color.White.copy(alpha = 0.9f), CircleShape))
                                    }
                                }
                                Spacer(Modifier.width(8.dp))
                                Text("Star AI", fontWeight = FontWeight.Bold)
                            }
                        },
                        actions = {
                            Row(
                                modifier = Modifier
                                    .padding(end = 16.dp)
                                    .background(com.example.ui.theme.LightGray, RoundedCornerShape(16.dp))
                                    .border(1.dp, com.example.ui.theme.InputBorderGray, RoundedCornerShape(16.dp))
                                    .clickable { showPremiumSelection = true }
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = "Premium", tint = com.example.ui.theme.TextSecondary, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Premium Plans", style = MaterialTheme.typography.labelMedium, color = com.example.ui.theme.TextSecondary, fontWeight = FontWeight.SemiBold)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.background,
                            titleContentColor = MaterialTheme.colorScheme.onBackground
                        )
                    )
                    HorizontalDivider(color = com.example.ui.theme.BorderGray)
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    reverseLayout = true
                ) {
                    if (isTyping && streamingResponse == null) {
                        item {
                            ChatBubble("Thinking...", isUser = false, isTyping = true)
                        }
                    }
                    
                    if (streamingResponse != null) {
                        item {
                            ChatBubble(streamingResponse ?: "", isUser = false, isTyping = true)
                        }
                    }
                    
                    items(currentMessages.reversed()) { msg ->
                        ChatBubble(msg.content, msg.role == "user", false)
                    }
                    
                    if (currentMessages.isEmpty()) {
                        item {
                            EmptyChatState { prompt ->
                                viewModel.sendMessage(prompt)
                            }
                        }
                    }
                }

                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .background(com.example.ui.theme.LightGray, RoundedCornerShape(28.dp))
                            .border(1.dp, com.example.ui.theme.InputBorderGray, RoundedCornerShape(28.dp))
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSurface),
                            cursorBrush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.primary),
                            decorationBox = { innerTextField ->
                                if (inputText.isEmpty()) {
                                    Text("Message Star AI...", color = com.example.ui.theme.TextMuted)
                                }
                                innerTextField()
                            }
                        )
                        IconButton(onClick = {}) {
                            Icon(Icons.Filled.Face, contentDescription = "Voice", tint = com.example.ui.theme.TextSecondary)
                        }
                        Surface(
                            onClick = { 
                                if (inputText.isNotBlank()) {
                                    viewModel.sendMessage(inputText)
                                    inputText = ""
                                }
                            },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp),
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showHistoryDialog) {
        val allSessions by viewModel.allSessions.collectAsStateWithLifecycle()
        AlertDialog(
            onDismissRequest = { showHistoryDialog = false },
            title = { Text("Chat History") },
            text = {
                if (allSessions.isEmpty()) {
                    Text("No previous chats found.")
                } else {
                    LazyColumn(modifier = Modifier.fillMaxWidth()) {
                        items(allSessions) { session ->
                            TextButton(
                                onClick = { 
                                    viewModel.loadSession(session.id)
                                    showHistoryDialog = false
                                },
                                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            ) {
                                Text(session.title, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showHistoryDialog = false }) {
                    Text("Close")
                }
            }
        )
    }

    if (showPremiumSelection) {
        AlertDialog(
            onDismissRequest = { showPremiumSelection = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) { 
                    Icon(Icons.Filled.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text("Premium Plans", style = MaterialTheme.typography.titleLarge) 
                } 
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Pro Plan
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Pro Plan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("₹399 / mo", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Text("• Advanced Models\n• Faster Responses\n• HD Image Generation", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 8.dp))
                            Button(onClick = { showPremiumSelection = false }, modifier = Modifier.padding(top=8.dp).fillMaxWidth()) {
                                Text("Subscribe Pro")
                            }
                        }
                    }
                    // Max Plan
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Max Plan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("₹2999 / mo", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
                            Text("• Everything in Pro\n• Unlimited Access\n• Priority Support\n• API Access Workflow", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 8.dp))
                            Button(onClick = { showPremiumSelection = false }, modifier = Modifier.padding(top=8.dp).fillMaxWidth()) {
                                Text("Subscribe Max")
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPremiumSelection = false }) {
                    Text("Close")
                }
            }
        )
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout") },
            text = { Text("Are you sure you want to log out of Star AI?") },
            confirmButton = {
                Button(onClick = { showLogoutDialog = false }) {
                    Text("Logout")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ChatBubble(text: String, isUser: Boolean, isTyping: Boolean) {
    val bgColor = if (isUser) com.example.ui.theme.BubbleUser else com.example.ui.theme.BubbleAi
    val borderColor = if (isUser) com.example.ui.theme.BubbleUserBorder else com.example.ui.theme.BubbleAiBorder
    val textColor = com.example.ui.theme.TextBlack
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Column(
            horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            if (!isUser) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    ) {
                       Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                          Box(modifier = Modifier.size(10.dp).graphicsLayer(rotationZ = 45f).background(Color.White, RoundedCornerShape(2.dp)))
                       }
                    }
                    Spacer(Modifier.width(8.dp))
                    Text("Star Assistant", color = com.example.ui.theme.TextSecondary, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
            Surface(
                shape = RoundedCornerShape(
                    topStart = 16.dp, 
                    topEnd = if (isUser) 0.dp else 16.dp,
                    bottomStart = if (isUser) 16.dp else 16.dp,
                    bottomEnd = if (isUser) 16.dp else 16.dp
                ).let {
                    if (!isUser) {
                        RoundedCornerShape(
                            topStart = 0.dp,
                            topEnd = 16.dp,
                            bottomStart = 16.dp,
                            bottomEnd = 16.dp
                        )
                    } else it
                },
                color = bgColor,
                border = androidx.compose.foundation.BorderStroke(1.dp, borderColor),
                shadowElevation = if (isUser) 0.dp else 1.dp
            ) {
                if (!isUser && isTyping && text == "Thinking...") {
                    TypingIndicator()
                } else {
                    Text(
                        text = text,
                        modifier = Modifier.padding(16.dp),
                        color = textColor,
                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp))
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyChatState(onPromptClick: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = "How can I help you today?",
            style = MaterialTheme.typography.titleLarge,
            color = com.example.ui.theme.TextBlack
        )
        Spacer(Modifier.height(32.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            PromptSuggestionCard(
                prompt = "How to write essay",
                onClick = { onPromptClick("How to write an essay on Diwali festival?") }
            )
            PromptSuggestionCard(
                prompt = "Give me a new recipe",
                onClick = { onPromptClick("Give me a quick and easy recipe for Paneer Butter Masala.") }
            )
        }
        Spacer(Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            PromptSuggestionCard(
                prompt = "Latest news in India",
                onClick = { onPromptClick("What are the latest top news headlines in India today?") }
            )
            PromptSuggestionCard(
                prompt = "Indian places to visit",
                onClick = { onPromptClick("Recommend some amazing historical places to visit in India.") }
            )
        }
    }
}

@Composable
fun PromptSuggestionCard(prompt: String, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = com.example.ui.theme.LightGray,
        border = androidx.compose.foundation.BorderStroke(1.dp, com.example.ui.theme.BorderGray),
        modifier = Modifier
            .width(160.dp)
            .height(80.dp)
            .clickable { onClick() }
    ) {
        Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
            Text(
                text = prompt,
                style = MaterialTheme.typography.bodySmall,
                color = com.example.ui.theme.TextSecondary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun TypingIndicator() {
    val infiniteTransition = rememberInfiniteTransition(label = "typing_indicator")
    val animValues = (0..2).map { index ->
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = keyframes {
                    durationMillis = 1200
                    0f at 0
                    1f at 200 + (index * 200)
                    0f at 400 + (index * 200)
                    0f at 1200
                },
                repeatMode = RepeatMode.Restart
            ),
            label = "typing_dot_$index"
        )
    }

    Row(
        modifier = Modifier.padding(16.dp).height(24.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        animValues.forEach { anim ->
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .graphicsLayer {
                        scaleX = 0.5f + (anim.value * 0.5f)
                        scaleY = 0.5f + (anim.value * 0.5f)
                        alpha = 0.5f + (anim.value * 0.5f)
                    }
                    .background(MaterialTheme.colorScheme.primary, androidx.compose.foundation.shape.CircleShape)
            )
        }
    }
}
