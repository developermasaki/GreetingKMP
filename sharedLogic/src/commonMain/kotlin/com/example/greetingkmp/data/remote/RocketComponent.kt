package com.example.greetingkmp.data.remote

import co.touchlab.kermit.Logger
import com.example.greetingkmp.data.model.LaunchListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.serialization.kotlinx.json.json
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.json.Json
import kotlin.time.Instant

class RocketComponent: IRocketComponent {
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(
                json = Json{
                    // Jsonを整形して出力する
                    prettyPrint = true
                    // 非標準のJSON入力を受け入れる
                    // 例: 引用符で囲まれていないキーと文字列値
                    isLenient = true
                    // モデルで宣言されていないキーを無視する
                    ignoreUnknownKeys = true
                }
            )
        }
    }

    private suspend fun getDateOfLastSuccessfulLaunch(): String {
        val response: LaunchListResponse = httpClient.get(LAUNCH_PREVIOUS_INFORMATION_URL) {
            url {
                parameter("mode", "list")
                parameter("limit", "10")
                parameter("format", "json")
            }
        }.body()

        val lastSuccessLaunch = response.results.first { it.status.id == 3 }

        val date = Instant.parse(lastSuccessLaunch.launchDateUTC)
            .toLocalDateTime(TimeZone.currentSystemDefault())

        return "${date.month} ${date.day}, ${date.year}"
    }

    override suspend fun launchPhrase(): String {
        return try {
            val lastLaunchDate = getDateOfLastSuccessfulLaunch()
            "The last successful rocket launch was on $lastLaunchDate 🚀"
        } catch (e: Exception) {
            Logger.e("Failed to retrieve the last successful rocket launch date", e, TAG)
            "Failed to retrieve the last successful rocket launch date."
        }
    }

    companion object {
        private const val LAUNCH_PREVIOUS_INFORMATION_URL =
            "https://lldev.thespacedevs.com/2.3.0/launches/previous/"

        private const val TAG = "RocketComponent"
    }
}