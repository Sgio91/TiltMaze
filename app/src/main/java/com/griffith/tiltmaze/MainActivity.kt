// Sergio Alves Da Silva Student Number: 3139115
package com.griffith.tiltmaze


import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll


// This is the first Activity launched when the app opens.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent tells Android what Compose UI to display.
        setContent {

            // Call our custom MainMenuScreen function.
            MainMenuScreen(

                // This function runs when Start Game is pressed.
                onStartGame = {

                    // Create an Explicit Intent.
                    // We specify exactly which Activity to open.
                    val intent = Intent(
                        this, GameActivity::class.java
                    )

                    // Ask Android to open GameActivity.
                    startActivity(intent)
                })
        }
    }
}


// We use it to build our Main Menu.
@Composable
fun MainMenuScreen(

    // onStartGame is a function passed from MainActivity.
    // The Main Menu calls it when the user presses Start.
    onStartGame: () -> Unit
) {

    // This variable controls the Instructions dialog.
    var showInstructions by remember {
        mutableStateOf(false)
    }

    // This variable controls the High Scores dialog.
    var showScores by remember {
        mutableStateOf(false)
    }

    // Get the android context to access internal storage.
    val context = LocalContext.current

    // Store the scores that will appear in the Hall of Records.
    var highScores by remember {
        mutableStateOf<List<Double>>(emptyList())
    }

    // Inspired in Zelda games colors.
    val forestGreen = Color(0xFF172C23)
    val templeGold = Color(0xFFE7C675)
    val parchment = Color(0xFFF4E9C8)
    val lightGreen = Color(0xFFB9CDB5)


    // Surface is the background container for the screen.
    Surface(

        // fillMaxSize() makes it cover the whole screen.
        modifier = Modifier.fillMaxSize(), color = forestGreen
    ) {

        // Column arranges elements vertically.
        Column(

            modifier = Modifier
                // Use all available screen space.
                .fillMaxSize()


                .padding(28.dp),

            // Place items in the center vertically.
            verticalArrangement = Arrangement.Center,

            // Place items in the center horizontally.
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "\u2726", fontSize = 50.sp, color = templeGold
            )


            // Spacer adds empty space between elements.
            Spacer(modifier = Modifier.height(12.dp))

            // GAME TITLE.
            Text(
                text = "TILT MAZE",
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = parchment
            )


            // SUBTITLE.
            Text(
                text = "THE LOST WOOD", fontSize = 14.sp, letterSpacing = 2.sp, color = templeGold

            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Guide the magical orb through " + "the ancient labyrinth. ",
                fontSize = 15.sp,
                color = lightGreen,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))

            // START GAME BUTTON.
            Button(

                // Call the function passed by MainActivity.
                onClick = onStartGame,

                // Make the button as wide as its container.
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = templeGold, contentColor = forestGreen
                )
            ) {
                Text("BEGIN ADVENTURE", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // INSTRUCTIONS BUTTON.
            Button(

                // Change state to true when pressed.
                // Compose will automatically show the dialog.
                onClick = {
                    showInstructions = true
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = parchment
                ),

                border = BorderStroke(
                    width = 1.dp, color = templeGold

                )
            ) {
                Text("HOW TO PLAY")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // HIGH SCORES BUTTON.
            OutlinedButton(

                // Show High Scores dialog.
                onClick = {
                    // Read the latest scores from the local file.
                    highScores = ScoreStorage.loadScores(context)
                    // Open the Hall of Records.
                    showScores = true
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = parchment
                ),

                border = BorderStroke(
                    width = 1.dp, color = templeGold
                )
            ) {
                Text("HALL OF RECORDS")
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Decorative message at the bottom.
            Text(
                text = "An Ancient Challenge Awaits!",
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = lightGreen,
                textAlign = TextAlign.Center
            )
        }
    }

// Instructions dialog.
    if (showInstructions) {

        Dialog(
            onDismissRequest = {
                showInstructions = false
            }
        ) {

            // Main dialog container.
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = forestGreen,
                border = BorderStroke(
                    width = 1.dp,
                    color = templeGold
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Decorative golden header.
                    Text(
                        text = "────  ✦  ────",
                        fontSize = 26.sp,
                        color = templeGold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Dialog title.
                    Text(
                        text = "HOW TO PLAY",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = templeGold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Subtitle.
                    Text(
                        text = "The Ancient Maze Awaits",
                        fontSize = 12.sp,
                        color = templeGold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Golden horizontal divider.
                    HorizontalDivider(
                        color = templeGold.copy(alpha = 0.4f),
                        thickness = 1.dp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Game instructions.
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        InstructionItem(
                            symbol = "\u25C9",
                            heading = "Your Quest",
                            description = "Guide the magical orb to the golden portal.",
                            gold = templeGold,
                            textColor = parchment
                        )

                        InstructionItem(
                            symbol = "\u25A3",
                            heading = "Tilt to Move",
                            description = "Tilt your phone to navigate through the ancient maze.",
                            gold = templeGold,
                            textColor = parchment
                        )

                        InstructionItem(
                            symbol = "\u25F7",
                            heading = "Beat the Clock",
                            description = "Avoid the stone walls and reach the portal as quickly as possible.",
                            gold = templeGold,
                            textColor = parchment
                        )

                        InstructionItem(
                            symbol = "\u2161",
                            heading = "Control Your Adventure",
                            description = "Pause the game or restart your journey at any time.",
                            gold = templeGold,
                            textColor = parchment
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(
                        color = templeGold.copy(alpha = 0.4f),
                        thickness = 1.dp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Golden Close button.
                    Button(
                        onClick = {
                            showInstructions = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = templeGold,
                            contentColor = forestGreen
                        )
                    ) {
                        Text(
                            text = "CLOSE",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }


    // High scores dialog.
    if (showScores) {

        Dialog(
            onDismissRequest = {
                showScores = false
            }
        ) {

            // Main dialog container.
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = forestGreen,
                border = BorderStroke(
                    width = 1.dp,
                    color = templeGold
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Decorative golden header.
                    Text(
                        text = "\u2500\u2500\u2500\u2500  \u2726  \u2500\u2500\u2500\u2500",
                        fontSize = 26.sp,
                        color = templeGold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Dialog title.
                    Text(
                        text = "HALL OF RECORDS",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = templeGold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Subtitle.
                    Text(
                        text = "Legends of the Ancient Maze",
                        fontSize = 12.sp,
                        color = templeGold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(
                        color = templeGold.copy(alpha = 0.4f),
                        thickness = 1.dp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Display a message if no scores exist.
                    if (highScores.isEmpty()) {

                        Text(
                            text = "\u2606",
                            fontSize = 42.sp,
                            color = templeGold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "No records yet",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = templeGold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Complete the maze to save your first time!",
                            fontSize = 14.sp,
                            color = parchment,
                            textAlign = TextAlign.Center
                        )

                    } else {

                        // Display the five fastest completion times.
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            highScores.sorted().take(5).forEachIndexed { index, score ->

                                // Select a color based on the ranking.
                                val rankColor = when (index) {
                                    0 -> templeGold
                                    1 -> Color(0xFFC0C0C0)
                                    2 -> Color(0xFFCD9965)
                                    else -> lightGreen
                                }

                                // Select a symbol based on the ranking.
                                val rankSymbol = when (index) {
                                    0 -> "\u2605"
                                    1 -> "\u2605"
                                    2 -> "\u2605"
                                    else -> "\u2606"
                                }

                                // Select a name based on the ranking.
                                val rankName = when (index) {
                                    0 -> "Gold"
                                    1 -> "Silver"
                                    2 -> "Bronze"
                                    else -> ""
                                }

                                // Display each individual record.
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    // Ranking symbol.
                                    Text(
                                        text = rankSymbol,
                                        fontSize = 22.sp,
                                        color = rankColor,
                                        modifier = Modifier.width(30.dp)
                                    )

                                    // Ranking number.
                                    Text(
                                        text = String.format(
                                            java.util.Locale.US,
                                            "%02d",
                                            index + 1
                                        ),
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = rankColor
                                    )

                                    Spacer(modifier = Modifier.width(10.dp))

                                    // Gold, Silver or Bronze.
                                    Text(
                                        text = rankName,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = rankColor
                                    )

                                    Spacer(modifier = Modifier.weight(1f))

                                    // Completion time.
                                    Text(
                                        text = String.format(
                                            java.util.Locale.US,
                                            "%.1f seconds",
                                            score
                                        ),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = parchment
                                    )
                                }

                                HorizontalDivider(
                                    color = templeGold.copy(alpha = 0.2f),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Decorative message.
                    Text(
                        text = "Every adventure leaves a legend.",
                        fontSize = 12.sp,
                        color = lightGreen,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(
                        color = templeGold.copy(alpha = 0.4f),
                        thickness = 1.dp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Golden Close button.
                    Button(
                        onClick = {
                            showScores = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(46.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = templeGold,
                            contentColor = forestGreen
                        )
                    ) {
                        Text(
                            text = "CLOSE",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

// Reusable component for each game instruction.
@Composable
fun InstructionItem(
    symbol: String,
    heading: String,
    description: String,
    gold: Color,
    textColor: Color
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {

        // Decorative symbol.
        Text(
            text = symbol,
            color = gold,
            fontSize = 18.sp,
            modifier = Modifier.width(26.dp)
        )

        Column(
            modifier = Modifier.weight(1f)
        ) {

            // Instruction heading.
            Text(
                text = heading,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = gold
            )

            Spacer(modifier = Modifier.height(5.dp))

            // Instruction description.
            Text(
                text = description,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                color = textColor
            )
        }
    }
}
