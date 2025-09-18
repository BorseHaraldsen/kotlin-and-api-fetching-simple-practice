package org.example

import User
import okhttp3.OkHttpClient
import okhttp3.Request
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue

class UserFetcher(
        private val client: OkHttpClient = OkHttpClient()
) {
    private val mapper = jacksonObjectMapper()

    fun fetchUsers(baseUrl: String): List<User> {
        val request = Request.Builder()
                .url("$baseUrl/users")
                .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) throw RuntimeException("Unexpected code $response")

            val body = response.body?.string() ?: throw RuntimeException("Empty response")
            return mapper.readValue(body)
        }
    }
}
