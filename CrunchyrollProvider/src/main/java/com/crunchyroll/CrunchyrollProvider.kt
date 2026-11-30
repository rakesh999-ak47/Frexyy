package com.crunchyroll

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*

class CrunchyrollProvider : MainAPI() {
    override var name = "Crunchyroll"
    override var mainUrl = "https://www.crunchyroll.com"
    override var lang = "en"
    override var supportedTypes = setOf(TvType.Anime)
    override var hasMainPage = true

    override val mainPage = mainPageOf(
        "https://www.crunchyroll.com/videos/popular" to "Popular",
        "https://www.crunchyroll.com/videos/new" to "New"
    )

    override suspend fun getMainPage(page: Int, request: MainPageRequest): HomePageResponse {
        return newHomePageResponse(request.name, listOf())
    }

    override suspend fun search(query: String): List<SearchResponse> {
        return listOf(
            newAnimeSearchResponse("Naruto", "https://www.crunchyroll.com/naruto") {
                this.posterUrl = "https://m.media-amazon.com/images/M/MV5BZmQ5NGFiNWEtMmMyMy00YjJjLTg1Y2MtY2Y5YjA3ZDE2ZTE1XkEyXkFqcGdeQXVyMTM1NjM2ODg1._V1_.jpg"
            },
            newAnimeSearchResponse("One Piece", "https://www.crunchyroll.com/one-piece") {
                this.posterUrl = "https://m.media-amazon.com/images/M/MV5BODcwNWE3OTMtMDc3MS00NDFjLTkwOTAtZjY5N2MyN2Y5YjA3XkEyXkFqcGdeQXVyNTAyODkwOQ@@._V1_.jpg"
            }
        )
    }

    override suspend fun load(url: String): LoadResponse {
        val title = if (url.contains("naruto")) "Naruto" else "One Piece"
        return newAnimeLoadResponse(title, url, TvType.Anime) {
            posterUrl = "https://m.media-amazon.com/images/M/MV5BZmQ5NGFiNWEtMmMyMy00YjJjLTg1Y2MtY2Y5YjA3ZDE2ZTE1XkEyXkFqcGdeQXVyMTM1NjM2ODg1._V1_.jpg"
            year = 2002
            plot = "Crunchyroll style Anime - Test Provider"
            addEpisodes(DubStatus.Subbed, listOf(
                newEpisode("https://example.com/ep1") {
                    this.name = "Episode 1"
                    this.episode = 1
                },
                newEpisode("https://example.com/ep2") {
                    this.name = "Episode 2"
                    this.episode = 2
                }
            ))
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        return false
    }
}
