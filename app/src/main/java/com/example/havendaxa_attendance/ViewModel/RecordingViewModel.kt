package com.example.havendaxa_attendance.ViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.havendaxa_attendance.Data.RecordingDetailsResponse
import com.example.havendaxa_attendance.Data.Sentiment
import com.example.havendaxa_attendance.objectt.ApiClient
import kotlinx.coroutines.launch
import org.jsoup.Jsoup
import kotlin.math.abs
import kotlin.math.min

class RecordingViewModel : ViewModel() {
    private val _recording = MutableLiveData<RecordingDetailsResponse>()
    val recording: LiveData<RecordingDetailsResponse> = _recording
    private val api = ApiClient.getApi()
    fun fetchRecording(leadId: String) {
        viewModelScope.launch {
            try {
                val response = api.getRecording(leadId)
                val html = response.string()
                val doc = Jsoup.parse(html)
                val audioUrl = doc.selectFirst("source")?.attr("src") ?: ""
                val textRegex = Regex("✅ Transcribed Text: (.*?)</br>", RegexOption.DOT_MATCHES_ALL)
                val text = textRegex.find(html)?.groupValues?.get(1)?.trim() ?: "No Text"
                val sentiment = analyzeSentiment(text)
                _recording.postValue(RecordingDetailsResponse(audioUrl, text, sentiment))
            } catch (e: Exception) {
                _recording.postValue(
                    RecordingDetailsResponse(
                        "", "Error: ${e.message}",
                        Sentiment("Error", "Parsing failed", 0)
                    )
                )
            }
        }
    }
    // ✅ Advanced Sentiment Analyzer
    private fun analyzeSentiment(text: String): Sentiment {
        val lower = text.lowercase()
        // Weighted keywords
        val positiveWords = mapOf(
            "good" to 1, "great" to 2, "excellent" to 3, "amazing" to 3,
            "happy" to 2, "love" to 3, "awesome" to 3, "interested" to 2,
            "yes" to 1, "sure" to 1, "nice" to 1, "thanks" to 1, "ok" to 1,
            "satisfied" to 2, "positive" to 2, "better" to 1
        )

        val negativeWords = mapOf(
            "bad" to 1, "terrible" to 3, "hate" to 3, "angry" to 2,
            "sad" to 2, "no" to 1, "problem" to 2, "not interested" to 3,
            "never" to 2, "worse" to 2, "disappointed" to 3, "sorry" to 1,
            "negative" to 2, "dissatisfied" to 3, "poor" to 2
        )
        val words = lower.split(" ", ".", ",", "!", "?")
        var score = 0
        for (i in words.indices) {
            val word = words[i]
            val next = words.getOrNull(i + 1)

            // Handle negation like "not good"
            if (word == "not" && next != null) {
                if (positiveWords.containsKey(next)) score -= positiveWords[next]!!
                if (negativeWords.containsKey(next)) score += negativeWords[next]!!
            } else {
                if (positiveWords.containsKey(word)) score += positiveWords[word]!!
                if (negativeWords.containsKey(word)) score -= negativeWords[word]!!
            }
        }

        val confidence = (100 * min(1.0, abs(score) / 5.0)).toInt()
        val sentimentType: String
        val message: String

        when {
            score > 1 -> {
                sentimentType = "Positive"
                message = "Text में सकारात्मक भावना पाई गई है 👍"
            }
            score < -1 -> {
                sentimentType = "Negative"
                message = "Text में नकारात्मक भावना पाई गई है 👎"
            }
            else -> {
                sentimentType = "Neutral"
                message = "Text में स्पष्ट रूप से कोई भावना नहीं है 😐"
            }
        }

        return Sentiment(sentimentType, message, confidence)
    }
}
