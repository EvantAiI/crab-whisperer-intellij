package com.github.evantaii.crabwhispererintellij.settings

import com.intellij.util.messages.Topic

interface WhispererSettingsListener {
    companion object {
        @JvmStatic
        val TOPIC = Topic.create("WhispererSettingsListener", WhispererSettingsListener::class.java)
    }

    fun settingsChanged(settings: WhispererSettingsState)
}
