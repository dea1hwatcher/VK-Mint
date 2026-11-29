package com.vkmint.common

data class CommonSlidrSettings(
    val horizontalSensitive: Float,
    val verticalSensitive: Float,
    val horizontalVelocityThreshold: Float,
    val verticalVelocityThreshold: Float,
    val horizontalDistanceThreshold: Float,
    val verticalDistanceThreshold: Float
)
