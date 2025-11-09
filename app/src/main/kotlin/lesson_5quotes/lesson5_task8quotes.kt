package org.example.app.lesson_5quotes

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.jsoup.select.Elements

const val MY_BOOK_URL =
    "https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/"
const val QUOTES_SELECTOR = "div.sc-14uz67c-3.cOOA-do article.sc-14uz67c-0.ccmjFA div.sc-2aegk7-2.bzpNIu"

fun main() {
    val quotesList = mutableListOf<String>()

    val doc: Document = Jsoup.connect(MY_BOOK_URL).get()
    val quotesSelector: Elements = doc.select(QUOTES_SELECTOR);

    for (quoteElement: Element in quotesSelector) {
        val quoteText = quoteElement.text().trim()
        quotesList.add(quoteText)
    }

    for (quote in quotesList) {
        println(quote)
    }
}