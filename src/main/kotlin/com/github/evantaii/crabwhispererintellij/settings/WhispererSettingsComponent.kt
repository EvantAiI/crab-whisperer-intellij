package com.github.evantaii.crabwhispererintellij.settings

import com.intellij.ui.components.JBCheckBox
import com.intellij.util.ui.FormBuilder
import javax.swing.JComponent
import javax.swing.JPanel

class WhispererSettingsComponent {

    val panel: JPanel
    private val enableErrorInlaysCheckBox = JBCheckBox("Enable Ferris error and warning inlays at the end of lines")

    init {
        panel = FormBuilder.createFormBuilder()
            .addComponent(enableErrorInlaysCheckBox, 1)
            .addComponentFillVertically(JPanel(), 0)
            .panel
    }

    fun getPreferredFocusedComponent(): JComponent {
        return enableErrorInlaysCheckBox
    }

    var enableErrorInlays: Boolean
        get() = enableErrorInlaysCheckBox.isSelected
        set(value) {
            enableErrorInlaysCheckBox.isSelected = value
        }
}
