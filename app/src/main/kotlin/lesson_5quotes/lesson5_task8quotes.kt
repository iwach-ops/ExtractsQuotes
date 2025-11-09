package org.example.app.lesson_5quotes

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.jsoup.select.Elements

const val MY_BOOK_URL =
    "https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/"
const val QUOTES_SELECTOR = "article"

fun main() {
    val doc: Document = Jsoup.connect(MY_BOOK_URL).get()
    val quotesSelector: Elements = doc.select(QUOTES_SELECTOR)

    for (quoteElement: Element in quotesSelector) {
        val quoteText = quoteElement.text().trim()
        println(quoteText)
    }
}