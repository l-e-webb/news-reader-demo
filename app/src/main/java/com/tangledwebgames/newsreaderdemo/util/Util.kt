package com.tangledwebgames.newsreaderdemo.util

import android.icu.text.SimpleDateFormat
import android.util.Log
import org.jsoup.Jsoup
import java.util.Date
import java.util.Locale

inline fun<reified T> T.logTag(): String {
    return T::class.simpleName ?: T::class.toString()
}

private const val ISO_DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'"
private const val SIMPLIFIED_ISO_DATE_FORMAT = "yyyy-mm-dd"
fun parseIsoDateTimeString(dateTimeString: String): Date {
    return try {
        SimpleDateFormat(ISO_DATETIME_FORMAT, Locale.getDefault())
            .parse(dateTimeString)
    } catch (t: Throwable) {
        Log.d(
            "ParseIsoDateTimeString",
            "Invalid ISO date-time string $dateTimeString",
            t
        )
        SimpleDateFormat(SIMPLIFIED_ISO_DATE_FORMAT, Locale.getDefault())
            .parse(dateTimeString.take(10))
    }
}

fun formatDate(date: Date, pattern: String): String {
    return SimpleDateFormat(pattern, Locale.getDefault())
        .format(date)
}

fun formatIsoDateTimeString(dateTimeString: String, pattern: String): String {
    return try {
        formatDate(
            date = parseIsoDateTimeString(dateTimeString),
            pattern = pattern
        )
    } catch (t: Throwable) {
        Log.d(
            "FormatIsoDateTimeString",
            "Unable to format string $dateTimeString to pattern $pattern",
            t
        )
        if (dateTimeString.length >= 10) {
            dateTimeString.take(10)
        } else {
            dateTimeString
        }
    }
}

fun String.htmlToPlainText(): String {
    return Jsoup.parse(this).text()
}