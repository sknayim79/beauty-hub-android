package com.skbeautyhub.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.*

data class BeautyProduct(
    val name: String,
    val category: String,
    val description: String,
    val affiliateUrl: String
)

class MainActivity : Activity() {

    private val purple = Color.rgb(125, 45, 180)
    private val amazonOrange = Color.rgb(255, 153, 0)

    // এখানে আপনার আসল Amazon Affiliate লিংক এবং প্রোডাক্ট বসান
    private val productList = listOf(
        BeautyProduct(
            "Neutrogena Ultra Sheer SPF 50 Sunscreen",
            "Skincare • Sun Protection",
            "Lightweight, oil-free daily sun protection for all skin types.",
            "https://amazon.in"
        ),
        BeautyProduct(
            "Simple Kind To Skin Refreshing Facial Wash",
            "Skincare • Cleanser",
            "100% soap-free face wash gentle enough for sensitive skin.",
            "https://amazon.in"
        ),
        BeautyProduct(
            "Minimalist 10% Vitamin C Face Serum",
            "Skincare • Brightening",
            "Glowing skin serum for dark spots and dullness.",
            "https://amazon.in"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(250, 247, 252))
        }

        // Header
        val header = TextView(this).apply {
            text = "💄 BEAUTY HUB"
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(24, 24, 24, 24)
            setBackgroundColor(purple)
        }
        root.addView(header)

        // Amazon Affiliate Disclaimer (Amazon-এর নিয়ম অনুযায়ী জরুরি)
        val disclaimer = TextView(this).apply {
            text = "As an Amazon Associate, I earn from qualifying purchases."
            textSize = 11f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(12, 8, 12, 8)
            setBackgroundColor(Color.rgb(240, 232, 248))
        }
        root.addView(disclaimer)

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 16, 20, 24)
        }

        val welcome = TextView(this).apply {
            text = "Discover Your Beauty ❤️"
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.rgb(60, 35, 85))
            setPadding(0, 6, 0, 4)
        }
        content.addView(welcome)

        val subtitle = TextView(this).apply {
            text = "Beauty • Skincare • Makeup"
            textSize = 14f
            setTextColor(Color.GRAY)
            setPadding(0, 0, 0, 14)
        }
        content.addView(subtitle)

        // Search Box
        val search = EditText(this).apply {
            hint = "🔍 Search beauty products..."
            textSize = 15f
            setSingleLine(true)
            setPadding(20, 16, 20, 16)
            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 16f
                setStroke(2, Color.LTGRAY)
            }
        }
        content.addView(search)

        val heading = TextView(this).apply {
            text = "🔥 Popular Beauty Products"
            textSize = 18f
            setTypeface(null, Typeface.BOLD)
            setTextColor(purple)
            setPadding(0, 24, 0, 12)
        }
        content.addView(heading)

        // Product Container
        val productContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        content.addView(productContainer)

        // প্রোডাক্ট লিস্ট দেখানোর ফাংশন
        fun renderProducts(items: List<BeautyProduct>) {
            productContainer.removeAllViews()
            for (product in items) {
                val card = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(24, 20, 24, 20)
                    background = GradientDrawable().apply {
                        setColor(Color.WHITE)
                        cornerRadius = 20f
                        setStroke(1, Color.rgb(230, 220, 240))
                    }
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    ).apply {
                        setMargins(0, 0, 0, 18)
                    }
                }

                val catView = TextView(this).apply {
                    text = product.category
                    textSize = 12f
                    setTextColor(purple)
                }

                val nameView = TextView(this).apply {
                    text = product.name
                    textSize = 17f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.BLACK)
                    setPadding(0, 6, 0, 6)
                }

                val descView = TextView(this).apply {
                    text = product.description
                    textSize = 14f
                    setTextColor(Color.DKGRAY)
                    setPadding(0, 0, 0, 14)
                }

                val buyBtn = Button(this).apply {
                    text = "Buy on Amazon 🛒"
                    setTextColor(Color.BLACK)
                    setTypeface(null, Typeface.BOLD)
                    background = GradientDrawable().apply {
                        setColor(amazonOrange)
                        cornerRadius = 14f
                    }
                    setOnClickListener {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(product.affiliateUrl))
                        startActivity(intent)
                    }
                }

                card.addView(catView)
                card.addView(nameView)
                card.addView(descView)
                card.addView(buyBtn)
                productContainer.addView(card)
            }
        }

        // শুরুতে সব প্রোডাক্ট দেখাবে
        renderProducts(productList)

        // সার্চ করলে প্রোডাক্ট ফিল্টার হবে
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim().lowercase()
                val filtered = productList.filter {
                    it.name.lowercase().contains(query) || it.category.lowercase().contains(query)
                }
                renderProducts(filtered)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }
}
