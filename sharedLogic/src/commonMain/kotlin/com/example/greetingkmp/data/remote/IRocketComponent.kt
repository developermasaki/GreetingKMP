package com.example.greetingkmp.data.remote

/**
 * ロケット打ち上げ情報を取得するためのコンポーネント
 */
interface IRocketComponent {
    /**
     * ロケット打ち上げ情報を伝える文章を返す
     *
     * @return  ロケット打ち上げ情報についての文章
     */
    suspend fun launchPhrase(): String
}