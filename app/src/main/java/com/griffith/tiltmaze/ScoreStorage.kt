// Sergio Alves Da Silva Student Number: 3139115

package com.griffith.tiltmaze

import android.content.Context
import java.io.File

// This object manages the permanent storage of game scores.
object ScoreStorage {

    // Name of the file stored in the application's internal storage.
    private const val FILE_NAME = "high_scores.txt"

    // Maximum number of scores to keep.
    private const val MAX_SCORES = 5

    // Read the saved scores from the device.
    fun loadScores(context: Context): List<Double> {

        // Locate the file in the application's private storage.
        val file = File(context.filesDir, FILE_NAME)

        // If the file does not exist, return an empty list.
        if (!file.exists()) {
            return emptyList()
        }

        // Return each line and convert valid values into numbers.
        return file.readLines()
            .mapNotNull { it.toDoubleOrNull() }
            .filter { it.isFinite() && it >= 0.0 }
            .sorted()
            .take(MAX_SCORES)
    }

    // Save a new completion time to the file.
    fun saveScore(context: Context, gameTime: Double) {

        // Ignore invalid completion times.
        if (!gameTime.isFinite() || gameTime < 0.0) {
            return
        }

        // Load previous completion times.
        val scores = loadScores(context).toMutableList()

        // Add the new result.
        scores.add(gameTime)

        // Sort from fastest to slowest and keep the best five.
        val bestScores = scores.sorted().take(MAX_SCORES)

        // Convert all scores into text, one score per line.
        val fileContents = bestScores.joinToString("\n")

        // Save the updated list in internal storage
        val file = File(context.filesDir, FILE_NAME)

        file.writeText(fileContents)
    }
}
