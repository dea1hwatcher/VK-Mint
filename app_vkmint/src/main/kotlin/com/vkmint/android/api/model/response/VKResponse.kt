package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.Error
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
open class VKResponse {
    @SerialName("error")
    var error: Error? = null

    @SerialName("execute_errors")
    var executeErrors: List<Error?>? = null
}