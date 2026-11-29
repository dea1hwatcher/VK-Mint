package com.vkmint.android.activity.captcha.sensors

import com.vkmint.android.activity.captcha.sensors.model.PeriodMs
import com.vkmint.android.activity.captcha.sensors.model.Sensors
import com.vkmint.android.activity.captcha.sensors.model.SensorsData

internal interface SensorsDataRepository {

    fun startListening(
        sensors: List<Sensors>,
        periodMs: PeriodMs,
        onDataUpdate: (SensorsData) -> Unit
    )

    fun stopListening()
}
