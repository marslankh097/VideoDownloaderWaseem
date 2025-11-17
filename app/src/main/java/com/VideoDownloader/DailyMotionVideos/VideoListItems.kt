package com.VideoDownloader.DailyMotionVideos

import com.google.gson.annotations.SerializedName

class VideoListItems {


    @SerializedName("owner")
    private var owner: String? = null

    @SerializedName("channel")
    private var channel: String? = null

    @SerializedName("id")
    private var id: String? = null

    @SerializedName("title")
    private var title: String? = null

    /*fun getOwner(): String? {
        return owner
    }

    fun setOwner(owner: String) {
        this.owner = owner
    }

    fun getChannel(): String? {
        return channel
    }

    fun setChannel(channel: String) {
        this.channel = channel
    }

    fun getId(): String? {
        return id
    }

    fun setId(id: String) {
        this.id = id
    }

    fun getTitle(): String? {
        return title
    }

    fun setTitle(title: String) {
        this.title = title
    }*/

    fun getId(): String? {
        return id
    }

    override fun toString(): String {
        return "ClassPojo [owner = $owner, channel = $channel, id = $id, title = $title]"
    }
}