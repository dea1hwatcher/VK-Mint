package com.vkmint.android.api.exceptions

import com.vkmint.android.api.model.Error
import com.vkmint.android.util.Utils

class ApiException(val error: Error) : Exception(
    Utils.firstNonEmptyString(
        error["method"],
        " "
    ) + ": " + Utils.firstNonEmptyString(error.errorMsg, " ")
)