package com.github.evantaii.crabwhispererintellij.settings

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.options.Configurable
import javax.swing.JComponent

class WhispererSettingsConfigurable : Configurable {

    private var settingsComponent: WhispererSettingsComponent? = null

    override fun getDisplayName(): String {
        return "Crab Whisperer"
    }

    override fun getPreferredFocusedComponent(): JComponent? {
        return settingsComponent?.getPreferredFocusedComponent()
    }

    override fun createComponent(): JComponent? {
        settingsComponent = WhispererSettingsComponent()
        return settingsComponent?.panel
    }

    override fun isModified(): Boolean {
        val settings = WhispererSettingsState.getInstance()
        return settingsComponent?.enableErrorInlays != settings.enableErrorInlays
    }

    override fun apply() {
        val settings = WhispererSettingsState.getInstance()
        val oldState = settings.enableErrorInlays
        val newState = settingsComponent?.enableErrorInlays ?: true
        
        if (oldState != newState) {
            settings.enableErrorInlays = newState
            ApplicationManager.getApplication().messageBus
                .syncPublisher(WhispererSettingsListener.TOPIC)
                .settingsChanged(settings)
        }
    }

    override fun reset() {
        val settings = WhispererSettingsState.getInstance()
        settingsComponent?.enableErrorInlays = settings.enableErrorInlays
    }

    override fun disposeUIResources() {
        settingsComponent = null
    }
}
