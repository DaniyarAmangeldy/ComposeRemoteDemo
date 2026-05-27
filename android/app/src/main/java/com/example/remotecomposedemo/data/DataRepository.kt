package com.example.remotecomposedemo.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.IOException

interface DataRepository {
    fun getDashboardScreen(): Flow<ByteArray>
    fun getScreen(url: String): Flow<ByteArray>
}

class DefaultDataRepository : DataRepository {
    private val client = OkHttpClient()

    override fun getDashboardScreen(): Flow<ByteArray> = flow {
        val url = "http://10.0.2.2:8080/bankdemo"
        val request = Request.Builder()
            .url(url)
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw IOException("Unexpected code $response")
            val bytes = response.body?.bytes() ?: throw IOException("Empty response body")
            emit(bytes)
        }
    }.flowOn(Dispatchers.IO)

    override fun getScreen(url: String): Flow<ByteArray> = flow {
        val metrics = android.content.res.Resources.getSystem().displayMetrics
        val density = metrics.density
        val widthDp = (metrics.widthPixels / density).toInt()
        val heightDp = (metrics.heightPixels / density).toInt()
        
        val finalUrl = if (url.contains("?")) {
            "$url&density=$density&width=$widthDp&height=$heightDp"
        } else {
            "$url?density=$density&width=$widthDp&height=$heightDp"
        }

        val request = Request.Builder()
            .url(finalUrl)
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw IOException("Unexpected code $response")
            val bytes = response.body?.bytes() ?: throw IOException("Empty response body")
            emit(bytes)
        }
    }.flowOn(Dispatchers.IO)
}
