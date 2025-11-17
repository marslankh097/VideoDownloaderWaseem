package com.VideoDownloader.DailyMotionVideos

import com.google.gson.annotations.SerializedName
import javax.inject.Inject


class DailyMotionVideos @Inject constructor() {

    @SerializedName("explicit")
    var explicit: String? = null

    @SerializedName("total")
    var total: String? = null

    @SerializedName("limit")
    var limit: String? = null

    @SerializedName("page")
    var page: String? = null

    @SerializedName("has_more")
    var has_more: String? = null


    @SerializedName("list")
    var VideoListItems: MutableList<VideoListItems>? = null

    override fun toString(): String {
        return "ClassPojo [explicit = $explicit, total = $total, limit = $limit, page = $page, has_more = $has_more, VideoListItems = $VideoListItems]"
    }
}