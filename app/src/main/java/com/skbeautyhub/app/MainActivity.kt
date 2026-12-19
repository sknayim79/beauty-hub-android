
package com.skbeautyhub.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val purple = Color.rgb(125, 65, 180)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(250, 247, 252))
        }

        val header = TextView(this).apply {
            text = "✨ BEAUTY HUB"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(20, 22, 20, 22)
            setBackgroundColor(purple)
        }
        root.addView(header)

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 18, 16, 18)
        }

        val welcome = TextView(this).apply {
            text = "Discover Your Beauty ❤️"
            textSize = 23f
            setTextColor(Color.rgb(65, 35, 85))
            setPadding(0, 10, 0, 8)
        }
        content.addView(welcome)

        val subtitle = TextView(this).apply {
            text = "Beauty • Skincare • Makeup"
            textSize = 15f
            setTextColor(Color.DKGRAY)
        }
        content.addView(subtitle)

        val search = EditText(this).apply {
            hint = "Search beauty products..."
            textSize = 15f
            setSingleLine(true)
            setPadding(16, 12, 16, 12)
        }
        content.addView(search)

        val heading = TextView(this).apply {
            text = "✨ Popular Beauty Products"
            textSize = 20f
            setTextColor(purple)
            setPadding(0, 24, 0, 12)
        }
        content.addView(heading)

        val products = listOf(
            "Neutrogena Ultra Sheer SPF 50 Sunscreen",
            "Simple Kind To Skin Face Wash",
            "Lakme SPF 50 Sunscreen",
            "Garnier Vitamin C Face Wash"
        )

        products.forEach { product ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 16, 16, 16)
                setBackgroundColor(Color.WHITE)
            }

            val name = TextView(this).apply {
                text = "💗 $product"
                textSize = 17f
                setTextColor(Color.BLACK)
            }
            card.addView(name)

            val price = TextView(this).apply {
                text = "View latest price on Amazon"
                textSize = 14f
                setTextColor(Color.DKGRAY)
                setPadding(0, 10, 0, 10)
            }
            card.addView(price)

            val buy = Button(this).apply {
                text = "BUY NOW"
                setOnClickListener {
                    val query = Uri.encode(product)
                    val url = "https://www.amazon.in/s?k=$query"
                    startActivity(
                        Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    )
                }
            }
            card.addView(buy)

            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.bottomMargin = 16
            content.addView(card, params)
        }

        val whatsapp = Button(this).apply {
            text = "Contact Us on WhatsApp"
            setOnClickListener {
                val url = "https://wa.me/"
                startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse(url))
                )
            }
        }
        content.addView(whatsapp)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }
}
