import java.io.File
import java.util.Locale
import java.util.Locale.getDefault

fun main(args: Array<String>) {
    // citim din fisier
    val lines = File("input.txt").readText()
    val words = lines.split(Regex("\\s+"))

    // formam trim_words
    val trim_words = mutableListOf<String>()
    words.forEach {
        val filter = it.trim('.', ',', '"', '\'', '?', '!', ';')
        if (filter.isNotEmpty()) {
            trim_words.add(filter.lowercase(getDefault()))
        }
    }

    // formam chars
    val chars = mutableListOf<String>()
    trim_words.forEach { word ->
        for (c in word) {
            if (c in 'a'..'z' || c in 'A'..'Z') {
                chars.add(c.uppercaseChar().toString())
            }
        }
    }

    // grafic 1 pt cuvinte
    PyHistogram.BuildHistogram(trim_words.toTypedArray(), "Words", true)

    // grafic 2 pt caractere
    PyHistogram.BuildHistogram(chars.toTypedArray(), "Chars", true)

    // frecventa pt fiecare caracter
    val charCounts = mutableMapOf<String, Int>()
    chars.forEach { c ->
        charCounts[c] = charCounts.getOrDefault(c, 0) + 1
    }

    // nr de aparitii
    val frequencies = charCounts.values.toList()

    // sortare crescatoare si descrescatoare
    val ascValues = frequencies.sorted()
    val descValues = frequencies.sortedDescending()

    // concatenarea celor 2 liste
    val concatenatedArray = (ascValues + descValues).toTypedArray()

    // grafic 3 cort
    PyHistogram.BuildHistogram(concatenatedArray, "Punctul_3_Grafic_Cort", false)
}