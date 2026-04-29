// Data classes define the structure of our requests and responses.
// Think of them as simple containers that hold information.
data class TranslationRequest(val text: String, val sourceLanguage: String)
data class TranslationResponse(val translatedText: String, val success: Boolean)

// The TranslationService class handles all translation logic.
// It stores known translations and looks them up on demand.
class TranslationService {

    // A fixed dictionary of German-to-English translations.
    // In a real-world app, this could be replaced by an external API or database.
    private val translations = mapOf(
        "guten morgen" to "Good morning",
        "wie geht es dir" to "How are you",
        "danke schön" to "Thank you very much"
    )

    // Takes a TranslationRequest and returns a TranslationResponse.
    // If the text is found in the dictionary, it returns the translation.
    // If not, it gracefully returns a fallback message with success = false.
    fun translate(request: TranslationRequest): TranslationResponse {
        val result = translations[request.text.lowercase()]

        return if (result != null) {
            TranslationResponse(translatedText = result, success = true)
        } else {
            TranslationResponse(translatedText = "Translation not available", success = false)
        }
    }
}

// Entry point of the program.
// Creates a TranslationService and runs a few sample translations to show how it works.
fun main() {
    val service = TranslationService()

    // A list of sample requests to demonstrate the service.
    // Each request contains the text to translate and its source language.
    val requests = listOf(
        TranslationRequest("guten morgen", "de"),
        TranslationRequest("wie geht es dir", "de"),
        TranslationRequest("unknown phrase", "de") // This one is intentionally unknown to show the fallback
    )

    // Loop through each request, translate it, and print the result.
    for (request in requests) {
        val response = service.translate(request)

        if (response.success) {
            println("✅ Translated: ${response.translatedText}")
        } else {
            println("❌ ${response.translatedText}")
        }
    }
}
