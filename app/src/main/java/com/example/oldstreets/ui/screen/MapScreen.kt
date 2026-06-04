package com.example.oldstreets.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import androidx.sqlite.db.SupportSQLiteOpenHelper
import org.osmdroid.config.Configuration
import org.osmdroid.events.MapEventsReceiver
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.MapEventsOverlay
import org.osmdroid.views.overlay.Marker

@Composable
fun MapScreen(
    navController: NavController,
    onLocationSelected: (Double, Double) -> Unit
) {
    val context = LocalContext.current
    val mapView = remember { MapView(context) }
    var selectedPoint by remember { mutableStateOf<GeoPoint?>(null) }

    LaunchedEffect(Unit) {
        Configuration.getInstance().apply {
            userAgentValue = context.packageName
            osmdroidBasePath = context.cacheDir
            osmdroidTileCache = context.cacheDir
        }
    }

    DisposableEffect(Unit) {
        mapView.setTileSource(TileSourceFactory.DEFAULT_TILE_SOURCE)
        mapView.setMultiTouchControls(true)
        mapView.controller.setZoom(5.0)
        mapView.controller.setCenter(GeoPoint(60.0, 100.0))

        val eventsOverlay = MapEventsOverlay(object : MapEventsReceiver {
            override fun longPressHelper(p0: GeoPoint?): Boolean {
                return false
            }

            override fun singleTapConfirmedHelper(p0: GeoPoint?): Boolean {
                p0?.let { selectedPoint = it }
                return true
            }
        })
        mapView.overlays.add(eventsOverlay)
        onDispose {
            mapView.onDetach()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {

        AndroidView(
            factory = { mapView },
            modifier = Modifier.weight(1f)
        ) { view ->
            val markersToRemove = view.overlays.filterIsInstance<Marker>()
            markersToRemove.forEach { view.overlays.remove(it) }

            selectedPoint?.let { point ->
                val marker = Marker(view)
                marker.position = point
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                marker.title = "Выбранная точка"
                view.overlays.add(marker)
            }
            view.invalidate()
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    selectedPoint?.let { point ->
                        onLocationSelected(point.latitude, point.longitude)
                        navController.popBackStack()
                    }
                },
                enabled = selectedPoint != null
            ) {
                Text("Использовать точку")
            }
        }
    }
}