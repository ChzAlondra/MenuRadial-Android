package com.alondra.custommenu

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

class CustomRadialMenu @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var menuColor = Color.BLUE
    private var numberOfItems = 5
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    init {
        // Aquí leemos los valores que pongas en el XML (color y cantidad de ítems)
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CustomRadialMenu)
        menuColor = typedArray.getColor(R.styleable.CustomRadialMenu_menuColor, Color.BLUE)
        numberOfItems = typedArray.getInt(R.styleable.CustomRadialMenu_numberOfItems, 5)
        typedArray.recycle()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Calculamos el centro de la vista
        val centerX = width / 2f
        val centerY = height / 2f

        // El radio principal será una tercera parte del ancho de la vista
        val radius = (width / 3f)

        paint.color = menuColor

        // Dibujamos el botón central
        canvas.drawCircle(centerX, centerY, 50f, paint)

        // Dibujamos los botones de alrededor usando trigonometría (seno y coseno)
        for (i in 0 until numberOfItems) {
            val angle = Math.toRadians((360.0 / numberOfItems) * i)
            val x = centerX + radius * cos(angle).toFloat()
            val y = centerY + radius * sin(angle).toFloat()

            // Dibuja cada "rebanada" o botón satélite
            canvas.drawCircle(x, y, 40f, paint)
        }
    }
}