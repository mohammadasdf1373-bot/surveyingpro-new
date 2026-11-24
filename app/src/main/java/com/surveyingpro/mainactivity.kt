محمد عزیزی, [03/09/1405 07:02 ب.ظ]
package com.surveyingpro

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

class MainActivity : Activity() {

    companion object {
        private const val LOCATION_REQUEST = 1001
    }

    private lateinit var mapView: MapView
    private lateinit var statusText: TextView
    private var locationOverlay: MyLocationNewOverlay? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().userAgentValue = packageName

        val root = FrameLayout(this)

        mapView = MapView(this).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(5.0)
            controller.setCenter(GeoPoint(32.0, 53.0))
        }

        root.addView(
            mapView,
            FrameLayout.LayoutParams(
                -1, -1
            )
        )

        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 18, 22, 18)
            setBackgroundColor(Color.rgb(24, 38, 53))
        }

        val title = TextView(this).apply {
            text = "SURVEYING PRO"
            textSize = 21f
            setTextColor(Color.WHITE)
        }

        statusText = TextView(this).apply {
            text = "نقشه آماده است"
            textSize = 13f
            setTextColor(Color.LTGRAY)
        }

        panel.addView(title)
        panel.addView(statusText)

        val topParams = FrameLayout.LayoutParams(
            -1,
            -2,
            Gravity.TOP
        ).apply {
            setMargins(18, 18, 18, 0)
        }

        root.addView(panel, topParams)

        val locateButton = Button(this).apply {
            text = "موقعیت من"
            setOnClickListener {
                centerOnUser()
            }
        }

        val buttonParams = FrameLayout.LayoutParams(
            -2,
            -2,
            Gravity.END or Gravity.BOTTOM
        ).apply {
            setMargins(0, 0, 22, 28)
        }

        root.addView(locateButton, buttonParams)

        setContentView(root)

        if (hasLocationPermission()) {
            enableLocation()
        } else {
            requestLocationPermission()
        }
    }

    private fun hasLocationPermission(): Boolean {
        return checkSelfPermission(
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
        checkSelfPermission(
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestLocationPermission() {
        requestPermissions(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ),
            LOCATION_REQUEST
        )
    }

    private fun enableLocation() {
        if (!hasLocationPermission()) return

        locationOverlay?.disableMyLocation()

        val overlay = MyLocationNewOverlay(
            GpsMyLocationProvider(this),
            mapView
        )

        overlay.enableMyLocation()
        overlay.enableFollowLocation()

        locationOverlay = overlay
        mapView.overlays.add(overlay)

        statusText.text =
            "GPS فقط برای نمایش موقعیت روی نقشه فعال است"

        mapView.invalidate()
    }

    private fun centerOnUser() {
        if (!hasLocationPermission()) {
            requestLocationPermission()
            return
        }

محمد عزیزی, [03/09/1405 07:02 ب.ظ]
val overlay = locationOverlay ?: return

        overlay.enableFollowLocation()

        overlay.myLocation?.let { point ->
            mapView.controller.animateTo(point)
            mapView.controller.setZoom(17.0)
        }
    }

    @Deprecated("Android permission callback")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(
            requestCode,
            permissions,
            grantResults
        )

        if (requestCode == LOCATION_REQUEST) {
            if (grantResults.any {
                    it == PackageManager.PERMISSION_GRANTED
                }) {
                enableLocation()
            } else {
                statusText.text =
                    "نقشه بدون GPS نیز قابل استفاده است"
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (::mapView.isInitialized) {
            mapView.onResume()
        }

        if (hasLocationPermission() && locationOverlay == null) {
            enableLocation()
        }
    }

    override fun onPause() {
        if (::mapView.isInitialized) {
            mapView.onPause()
        }

        locationOverlay?.disableMyLocation()
        super.onPause()
    }
}
