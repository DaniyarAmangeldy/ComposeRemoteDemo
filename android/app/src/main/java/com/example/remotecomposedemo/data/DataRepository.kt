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
        val metrics = android.content.res.Resources.getSystem().displayMetrics
        val density = metrics.density
        val widthDp = (metrics.widthPixels / density).toInt()
        val heightDp = (metrics.heightPixels / density).toInt()
        val url = "http://10.0.2.2:8080/bankdemo"

        android.util.Log.d("DefaultDataRepository", "Fetching dashboard from $url")
        val request = Request.Builder()
            .url(url)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                android.util.Log.d("DefaultDataRepository", "Response code: ${response.code}")
                if (!response.isSuccessful) throw IOException("Unexpected code $response")

                val bytes = response.body?.bytes() ?: throw IOException("Empty response body")
                android.util.Log.d("DefaultDataRepository", "Received ${bytes.size} bytes successfully")
                emit(bytes)
            }
        } catch (e: Exception) {
            android.util.Log.e("DefaultDataRepository", "Network request failed", e)
            throw e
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

        android.util.Log.d("DefaultDataRepository", "Fetching screen from $finalUrl")
        val request = Request.Builder()
            .url(finalUrl)
            .build()

        try {
            client.newCall(request).execute().use { response ->
                android.util.Log.d("DefaultDataRepository", "Response code: ${response.code}")
                if (!response.isSuccessful) throw IOException("Unexpected code $response")

                val bytes = response.body?.bytes() ?: throw IOException("Empty response body")
                android.util.Log.d("DefaultDataRepository", "Received ${bytes.size} bytes successfully")
                emit(bytes)
            }
        } catch (e: Exception) {
            android.util.Log.e("DefaultDataRepository", "Network request failed", e)
            throw e
        }
    }.flowOn(Dispatchers.IO)
}
