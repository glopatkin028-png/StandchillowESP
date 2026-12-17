package com.example.offlineesp

import android.app.Activity
import android.os.Bundle
import android.graphics.*
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private lateinit var scene: DemoScene
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(12, 17, 25))
            setPadding(16, 12, 16, 12)
        }
        val header = TextView(this).apply {
            text = "STANDCHILLOW 2.07F  •  OFFLINE ESP DEMO"
            setTextColor(Color.WHITE); textSize = 18f
            gravity = Gravity.CENTER_VERTICAL
        }
        root.addView(header, LinearLayout.LayoutParams(-1, 48))
        val controls = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        scene = DemoScene()
        fun toggle(label: String, initial: Boolean, setter: (Boolean) -> Unit) {
            val cb = CheckBox(this).apply {
                text = label; isChecked = initial; setTextColor(Color.WHITE)
                buttonTintList = android.content.res.ColorStateList.valueOf(Color.rgb(80, 220, 150))
                setOnCheckedChangeListener { _, checked -> setter(checked); scene.invalidate() }
            }
            controls.addView(cb)
        }
        toggle("Box ESP", true) { scene.box = it }
        toggle("Name ESP", true) { scene.names = it }
        toggle("Line ESP", false) { scene.lines = it }
        root.addView(controls, LinearLayout.LayoutParams(-1, 52))
        root.addView(scene, LinearLayout.LayoutParams(-1, 0, 1f))
        val note = TextView(this).apply {
            text = "DEMO ONLY • Targets are simulated. This app does not connect to or modify the game."
            setTextColor(Color.LTGRAY); textSize = 12f
        }
        root.addView(note, LinearLayout.LayoutParams(-1, 28))
        setContentView(root)
    }
}

class DemoScene : View {
    var box = true
    var names = true
    var lines = false
    private val p = Paint(Paint.ANTI_ALIAS_FLAG)
    constructor() : super(null)
    constructor(context: android.content.Context) : super(context)
    override fun onDraw(c: Canvas) {
        super.onDraw(c)
        val w = width.toFloat(); val h = height.toFloat()
        c.drawColor(Color.rgb(25, 34, 43))
        // Simulated floor and a central wall, not a game capture.
        p.color = Color.rgb(45, 59, 67); c.drawRect(0f, h*.68f, w, h, p)
        p.color = Color.rgb(82, 91, 96); c.drawRoundRect(w*.35f, h*.22f, w*.66f, h*.73f, 8f, 8f, p)
        p.color = Color.WHITE; p.textSize = 16f
        c.drawText("SIMULATED TRAINING SCENE", 22f, 28f, p)
        val targets = listOf(
            Target(w*.22f, h*.50f, "BOT_01"),
            Target(w*.78f, h*.46f, "BOT_02"),
            Target(w*.52f, h*.36f, "BOT_03")
        )
        for (t in targets) {
            val l=t.x-24f; val top=t.y-48f; val r=t.x+24f; val b=t.y+48f
            if (lines) {
                p.color = Color.rgb(80, 230, 150); p.strokeWidth=2.5f
                c.drawLine(w/2f, h-8f, t.x, b, p)
            }
            if (box) {
                p.color = Color.rgb(80, 230, 150); p.style=Paint.Style.STROKE; p.strokeWidth=3f
                c.drawRect(l, top, r, b, p); p.style=Paint.Style.FILL
            }
            if (names) {
                p.color = Color.WHITE; p.textSize=14f
                c.drawText(t.name, l-8f, top-8f, p)
            }
            p.color = Color.rgb(230, 90, 75)
            c.drawCircle(t.x, t.y-34f, 5f, p)
        }
    }
    data class Target(val x: Float, val y: Float, val name: String)
}
