package com.example.havendaxa_attendance.Data

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import android.os.Looper
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.location.*

@Composable
fun GetCurrentAddressIcon(
    onAddressFound: String
) {
    val context = LocalContext.current
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }

    var hasPermission by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        if (granted) {
            getLocationAndAddress(fusedLocationClient, context, onAddressFound)
        }
    }

    Icon(
        imageVector = Icons.Filled.LocationOn,
        contentDescription = "Get current location",
        modifier = Modifier
            .clickable {
                if (hasPermission) {
                    getLocationAndAddress(fusedLocationClient, context, onAddressFound)
                } else {
                    permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                }
            },
        tint = Color(0xFF01567C)
    )
}

@SuppressLint("MissingPermission")
private fun getLocationAndAddress(
    fusedLocationClient: FusedLocationProviderClient,
    context: Context,
    onAddressFound: String
) {
    val locationRequest = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 1000)
        .setMaxUpdates(1)
        .build()

    fusedLocationClient.requestLocationUpdates(locationRequest, object : LocationCallback() {
        override fun onLocationResult(locationResult: LocationResult) {
            val location = locationResult.lastLocation
            if (location != null) {
                val geocoder = Geocoder(context)
                val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                if (!addresses.isNullOrEmpty()) {
                    val address = addresses[0].getAddressLine(0)
                    onAddressFound(address)
                }
            }
            fusedLocationClient.removeLocationUpdates(this)
        }

        private fun onAddressFound(string: kotlin.String) {}
    }, Looper.getMainLooper())
}
