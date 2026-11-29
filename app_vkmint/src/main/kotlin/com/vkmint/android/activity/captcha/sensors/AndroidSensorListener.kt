package com.vkmint.android.activity.captcha.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.os.Handler
import com.vkmint.android.activity.captcha.sensors.model.PeriodMs
import com.vkmint.android.activity.captcha.sensors.model.PeriodMs.Companion.toUs
import com.vkmint.android.activity.captcha.sensors.model.SensorData

internal val provider by lazy {
    HandlerThreadProvider("vk-sensor-thread")
}

internal class AndroidSensorListener<T : SensorData>(
    context: Context,
    private val handlerThreadProvider: HandlerThreadProvider = provider,
    private val sensorType: Int,
    private val toSensorData: (FloatArray) -> T,
) : BaseSensorListener<T>, SensorEventListener {

    private var onSensorChangedListener: (T) -> Unit = {}
    private val sensorManager = context.getSensorManager()
    private val sensor = sensorManager?.getDefaultSensor(sensorType)
    private var isListening = false

    override fun startListening(periodMs: PeriodMs) {
        if (isListening) return
        sensor?.let { sensor ->
            val handler = Handler(handlerThreadProvider.provide().looper)
            val registered = sensorManager?.registerListener(
                this,
                sensor,
                periodMs.toUs().value,
                handler
            ) == true
            if (registered) {
                isListening = true
            } else {
                handlerThreadProvider.release()
            }
        }
    }

    override fun stopListening() {
        if (isListening) {
            isListening = false
            sensorManager?.unregisterListener(this)
            handlerThreadProvider.release()
        }
        onSensorChangedListener = {}
    }

    override fun setOnSensorChangedListener(listener: (T) -> Unit) {
        onSensorChangedListener = listener
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == sensorType) {
            val sensorData = toSensorData(event.values)
            onSensorChangedListener(sensorData)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}
