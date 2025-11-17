package com.example.tripapp.ViewModel

import com.example.tripapp.Repository.TripsRepository
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.tripapp.Model.Place
import com.example.tripapp.Model.Trip

class mainViewModel (
    private val repository: TripsRepository=TripsRepository()
):ViewModel() {
    val upcomingTrips:LiveData<List<Trip>> = repository.getUpcomingTrips()
    val recommendedTrips:LiveData<List<Place>> = repository.getRecommendedTrips()
}