package com.github.evantaii.crabwhispererintellij.settings

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.util.xmlb.XmlSerializerUtil

@State(
    name = "com.github.evantaii.crabwhispererintellij.settings.WhispererSettingsState",
    storages = [Storage("WhispererSettings.xml")]
)
class WhispererSettingsState : PersistentStateComponent<WhispererSettingsState> {

    var enableErrorInlays: Boolean = true

    override fun getState(): WhispererSettingsState {
        return this
    }

    override fun loadState(state: WhispererSettingsState) {
        XmlSerializerUtil.copyBean(state, this)
    }

    companion object {
        fun getInstance(): WhispererSettingsState {
            return ApplicationManager.getApplication().getService(WhispererSettingsState::class.java)
        }
    }
}
