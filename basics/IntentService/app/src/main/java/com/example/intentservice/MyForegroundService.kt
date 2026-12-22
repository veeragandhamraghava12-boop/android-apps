package com.example.intentservice

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder

class MyForegroundService : Service() {

     override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
          startForegroundService()
          // Your background task can start here
          return START_NOT_STICKY
     }

     override fun onBind(intent: Intent): IBinder? {
          return null
     }

     private fun startForegroundService() {
          val channelId = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
               createNotificationChannel("my_service", "My Background Service")
          } else {
               ""
          }

          val notificationBuilder = Notification.Builder(this, channelId)
               .setContentTitle("Service Running")
               .setContentText("Doing some work...")
               .setSmallIcon(R.drawable.ic_launcher_background)
          val notification = notificationBuilder.build()

          startForeground(1, notification)
     }

     private fun createNotificationChannel(channelId: String, channelName: String): String {
          if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
               val chan = NotificationChannel(channelId,
                    channelName, NotificationManager.IMPORTANCE_NONE)
               chan.lightColor = Color.BLUE
               chan.lockscreenVisibility = Notification.VISIBILITY_PRIVATE
               val service = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
               service.createNotificationChannel(chan)
          }
          return channelId
     }

     override fun onDestroy() {
          super.onDestroy()
          // Clean up any resources or tasks when the service is destroyed
     }
}
