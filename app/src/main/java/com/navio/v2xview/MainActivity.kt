package com.navio.v2xview

import androidx.appcompat.app.AppCompatActivity
//import androidx.appcompat.app.ComponentActivity
import android.os.Bundle
import android.widget.TextView
import com.navio.v2xview.databinding.ActivityMainBinding

import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Polygon

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var map: MapView

    private lateinit var locationOverlay: org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Сначала инициализируем настройки
        val ctx = applicationContext
        Configuration.getInstance().load(ctx, getPreferences(MODE_PRIVATE))
        // User-Agent важен для серверов OSM, чтобы вас не заблокировали
        Configuration.getInstance().userAgentValue = packageName

        // 2. Только потом устанавливаем макет
        setContentView(R.layout.activity_main)

        // 2. Инициализация Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Теперь findViewById сработает корректно
        map = findViewById(R.id.map)

        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)
        map.isClickable = true
        map.minZoomLevel = 3.0
        map.maxZoomLevel = 20.0
        map.controller.setZoom(15.0)

        val polygon = Polygon()
        polygon.points = getNativeGeoPoints().toList()
        map.overlays.add(polygon)

        val mapController = map.controller
        mapController.setZoom(18.0)

        val startPoint = org.osmdroid.util.GeoPoint(59.922192, 30.340209)
        mapController.setCenter(startPoint)
    }

    override fun onResume() {
        super.onResume()
        map.onResume() // Обновление
    }

    override fun onPause() {
        super.onPause()
        map.onPause() // Экономия ресурсов
    }

    /**
     * A native method that is implemented by the 'v2xview' native library,
     * which is packaged with this application.
     */
    external fun stringFromJNI(): String
    external fun getNativeGeoPoints(): Array<org.osmdroid.util.GeoPoint>


    companion object {
        // Used to load the 'v2xview' library on application startup.
        init {
            System.loadLibrary("v2xview")
        }
    }
}