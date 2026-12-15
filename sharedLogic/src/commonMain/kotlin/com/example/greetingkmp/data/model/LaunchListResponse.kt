package com.example.greetingkmp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * ロケット打ち上げ情報に関するデータクラス
 */
@Serializable
data class LaunchListResponse(
    @SerialName("results")
    val results: List<RocketLaunch>
)

@Serializable
data class RocketLaunch(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val missionName: String,
    @SerialName("net")
    val launchDateUTC: String,
    @SerialName("status")
    val status: LaunchStatus,
)

@Serializable
data class LaunchStatus(
    @SerialName("id")
    val id: Int,
    @SerialName("name")
    val name: String,
)