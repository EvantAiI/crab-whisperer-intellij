package com.github.evantaii.crabwhispererintellij.editor.inlay

import com.intellij.openapi.editor.EditorCustomElementRenderer
import com.intellij.openapi.editor.Inlay
import com.intellij.openapi.editor.markup.TextAttributes
import com.intellij.util.IconUtil
import java.awt.Graphics
import java.awt.Rectangle
import javax.swing.Icon

class ErrorInlayRenderer(private val icon: Icon) : EditorCustomElementRenderer {
    
    private fun getScaledIcon(inlay: Inlay<*>): Icon {
        val lineHeight = inlay.editor.lineHeight
        val targetHeight = lineHeight.toFloat() * 0.9f
        return IconUtil.scale(icon, null, targetHeight / icon.iconHeight)
    }

    override fun calcWidthInPixels(inlay: Inlay<*>): Int {
        return getScaledIcon(inlay).iconWidth + 10
    }

    override fun paint(
        inlay: Inlay<*>,
        g: Graphics,
        targetRegion: Rectangle,
        textAttributes: TextAttributes
    ) {
        val scaledIcon = getScaledIcon(inlay)
        scaledIcon.paintIcon(inlay.editor.component, g, targetRegion.x + 5, targetRegion.y)
    }
}
