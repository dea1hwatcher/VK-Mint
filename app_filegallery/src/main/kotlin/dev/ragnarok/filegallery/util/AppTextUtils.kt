package dev.ragnarok.filegallery.util

import android.content.Context
import androidx.annotation.StringRes
import dev.ragnarok.filegallery.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object AppTextUtils {
    private const val ONE_DAY_SEC = (24 * 60 * 60).toLong()

    @Volatile
    private var dateLocale: Locale? = Utils.appLocale

    private class LocalizedDateFormat(private val pattern: String) {
        private val threadLocal = object : ThreadLocal<Pair<Locale?, SimpleDateFormat>>() {
            override fun initialValue(): Pair<Locale?, SimpleDateFormat> {
                val loc = dateLocale
                return Pair(loc, SimpleDateFormat(pattern, loc))
            }
        }

        fun format(unixTimeSeconds: Long): String {
            val currentLocale = dateLocale
            var entry = threadLocal.get()
            if (entry == null || entry.first != currentLocale) {
                entry = Pair(currentLocale, SimpleDateFormat(pattern, currentLocale))
                threadLocal.set(entry)
            }
            return entry.second.format(Date(unixTimeSeconds * 1000))
        }
    }

    private val SHORT_DATE = LocalizedDateFormat("HH:mm")
    private val FULL_LITTLE_DATE = LocalizedDateFormat("dd.MM.yy HH:mm")

    fun updateDateLang(locale: Locale?) {
        dateLocale = locale
    }

    /**
     * Получение строки с датой и временем сообщений
     *
     * @param unixTime дата в формате unix-time
     * @return строка с датой и временем
     */
    fun getDateFromUnixTimeShorted(context: Context, unixTime: Long): String {
        val calendar = Calendar.getInstance()
        calendar[calendar[Calendar.YEAR], calendar[Calendar.MONTH], calendar[Calendar.DATE], 0, 0] =
            0
        val startToday = calendar.timeInMillis / 1000
        val startTomorrow = startToday + ONE_DAY_SEC
        val startOfDayAfterTomorrow = startTomorrow + ONE_DAY_SEC
        val startOfYesterday = startToday - ONE_DAY_SEC
        if (unixTime in startToday until startTomorrow) {
            return SHORT_DATE.format(unixTime)
        }
        if (unixTime in startOfYesterday until startToday) {
            return context.getString(
                R.string.formatted_date_yesterday_clean,
                SHORT_DATE.format(unixTime)
            )
        }
        return if (unixTime in startTomorrow until startOfDayAfterTomorrow) {
            context.getString(
                R.string.formatted_date_tomorrow_clean,
                SHORT_DATE.format(unixTime)
            )
        } else FULL_LITTLE_DATE.format(unixTime)
    }

    fun pluralNumerical(
        context: Context,
        num: Int,
        @StringRes a: Int,
        @StringRes b: Int,
        @StringRes c: Int
    ): String? {
        if (num < 0) {
            return null
        }
        val preLastDigit = num % 100 / 10
        if (preLastDigit == 1) {
            return context.getString(c, num)
        }
        return when (num % 10) {
            1 -> context.getString(a, num)
            2, 3, 4 -> context.getString(b, num)
            else -> context.getString(c, num)
        }
    }
}