package com.vkmint.android.upload

import com.vkmint.android.api.model.server.UploadServer

class UploadResult<T>(val server: UploadServer, val result: T)