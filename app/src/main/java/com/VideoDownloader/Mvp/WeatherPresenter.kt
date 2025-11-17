package com.VideoDownloader.Mvp

class WeatherPresenter {

    lateinit var view:Contractor.weatherData

    fun Presenter(view:Contractor.weatherData)
    {
        this.view=view
    }

}