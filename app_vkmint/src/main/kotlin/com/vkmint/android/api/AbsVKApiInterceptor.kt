package com.vkmint.android.api

import com.vkmint.android.AccountType
import com.vkmint.android.Constants
import com.vkmint.android.Includes.provideApplicationContext
import com.vkmint.android.UserAgentTool.getAccountUserAgent
import com.vkmint.android.api.HttpLoggerAndParser.makeVK
import com.vkmint.android.api.HttpLoggerAndParser.vkHeader
import com.vkmint.android.exception.UnauthorizedException
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.util.Utils
import okhttp3.FormBody
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

abstract class AbsVKApiInterceptor(private val version: String) :
    Interceptor {
    protected abstract val token: String?

    @AccountType
    protected abstract val type: Int
    protected abstract val accountId: Long
    protected abstract val customDeviceName: String?

    /*
   private String RECEIPT_GMS_TOKEN() {
       try {
           GoogleApiAvailability instance = GoogleApiAvailability.getInstance();
           int isGooglePlayServicesAvailable = instance.isGooglePlayServicesAvailable(Includes.provideApplicationContext());
           if (isGooglePlayServicesAvailable != 0) {
               return null;
           }
           return FirebaseInstanceId.getInstance().getToken("54740537194", "id" + getAccountId());
       } catch (Throwable th) {
           th.printStackTrace();
           return null;
       }
   }
    */

    @Throws(IOException::class)
    override fun intercept(chain: Interceptor.Chain): Response {
        var vkAccessToken: String = token.nonNullNoEmpty(
            { it },
            { throw UnauthorizedException() })
        val original: Request = chain.request()

        val formBuilder = FormBody.Builder()
        val body = original.body
        var hasVersion = false
        var hasDeviceId = false
        if (body is FormBody) {
            for (i in 0 until body.size) {
                val name = body.name(i)
                when (name) {
                    "v" -> {
                        hasVersion = true
                    }

                    "device_id" -> hasDeviceId = true
                    "access_token" -> {
                        vkAccessToken = body.value(i)
                        continue
                    }
                }
                val value = body.value(i)
                formBuilder.add(name, value)
            }
        }
        if (!hasVersion) {
            formBuilder.add("v", version)
        }
        formBuilder.add("lang", Constants.DEVICE_COUNTRY_CODE)
            .add("https", "1")
        if (!hasDeviceId) {
            formBuilder.add(
                "device_id",
                Utils.getDeviceId(type, provideApplicationContext())
            )
        }
        return chain.proceed(
            original.newBuilder().vkHeader(type, auth = false, noCache = true)
                .header("Authorization", "Bearer $vkAccessToken")
                .header("User-Agent", getAccountUserAgent(type, customDeviceName, false))
                .post(formBuilder.build())
                .makeVK(true)
                .build()
        )
    }
}