package com.tapakala.app.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat

object BitmapUtil {

    fun bitmapFromVector(
        context: Context,
        @DrawableRes drawableId: Int
    ): Bitmap {
        val drawable = ContextCompat.getDrawable(context, drawableId)
            ?: throw IllegalArgumentException("Drawable not found")

        drawable.setBounds(
            0, 0,
            drawable.intrinsicWidth,
            drawable.intrinsicHeight
        )

        val bitmap = Bitmap.createBitmap(
            drawable.intrinsicWidth,
            drawable.intrinsicHeight,
            Bitmap.Config.ARGB_8888
        )

        val canvas = Canvas(bitmap)
        drawable.draw(canvas)

        return bitmap
    }
}
