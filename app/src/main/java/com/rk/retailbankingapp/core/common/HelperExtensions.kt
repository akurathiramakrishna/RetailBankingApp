package com.rk.retailbankingapp.core.common

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

fun Long.formatGbp(): String =
    NumberFormat.getCurrencyInstance(Locale.UK)
        .format(BigDecimal.valueOf(this, 2))