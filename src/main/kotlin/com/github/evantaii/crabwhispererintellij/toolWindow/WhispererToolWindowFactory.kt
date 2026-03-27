package com.github.evantaii.crabwhispererintellij.toolWindow

import com.github.evantaii.crabwhispererintellij.WhispererBundle
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.components.JBLabel
import com.intellij.ui.components.JBPanel
import com.intellij.ui.content.ContentFactory
import javax.swing.JButton

class WhispererToolWindowFactory : ToolWindowFactory {

    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val whispererToolWindow = WhispererToolWindow(toolWindow)
        val content = ContentFactory.getInstance().createContent(whispererToolWindow.getContent(), null, false)
        toolWindow.contentManager.addContent(content)
    }

    override fun shouldBeAvailable(project: Project) = true

    class WhispererToolWindow(toolWindow: ToolWindow) {

        fun getContent() = JBPanel<JBPanel<*>>().apply {
            val label = JBLabel(WhispererBundle.message("whispererLabel", "?"))

            add(label)
            add(JButton(WhispererBundle.message("shuffle")).apply {
                addActionListener {
                    label.text = WhispererBundle.message("whispererLabel", (1..100).random())
                }
            })
        }
    }
}
