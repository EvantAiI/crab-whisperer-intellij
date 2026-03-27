package com.github.evantaii.crabwhispererintellij.editor.inlay

import com.github.evantaii.crabwhispererintellij.icons.PluginIcons
import com.github.evantaii.crabwhispererintellij.settings.WhispererSettingsListener
import com.github.evantaii.crabwhispererintellij.settings.WhispererSettingsState
import com.intellij.codeInsight.daemon.DaemonCodeAnalyzer
import com.intellij.codeInsight.daemon.impl.HighlightInfo
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.ex.MarkupModelEx
import com.intellij.openapi.editor.impl.DocumentMarkupModel
import com.intellij.openapi.fileEditor.FileEditor
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.fileEditor.TextEditor
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.ProjectManager
import com.intellij.openapi.util.Key
import javax.swing.Icon

class ErrorInlayDaemonListener : DaemonCodeAnalyzer.DaemonListener, WhispererSettingsListener {

    companion object {
        private val ERROR_SEVERITY_KEY = Key.create<HighlightSeverity>("ERROR_SEVERITY_KEY")
        private val ERROR_INLAY_KEY = Key.create<Boolean>("ERROR_INLAY_KEY")
    }

    override fun daemonFinished(fileEditors: Collection<FileEditor>) {
        if (!WhispererSettingsState.getInstance().enableErrorInlays) return

        ApplicationManager.getApplication().invokeLater {
            fileEditors.filterIsInstance<TextEditor>().forEach { textEditor ->
                val editor = textEditor.editor
                val project = editor.project ?: return@forEach
                refreshEditor(project, editor)
            }
        }
    }

    override fun settingsChanged(settings: WhispererSettingsState) {
        if (!settings.enableErrorInlays) {
            ApplicationManager.getApplication().invokeLater {
                ProjectManager.getInstance().openProjects.forEach { project ->
                    FileEditorManager.getInstance(project).allEditors.forEach { fileEditor ->
                        if (fileEditor is TextEditor) {
                            clearInlays(fileEditor.editor)
                        }
                    }
                }
            }
        }
    }

    private fun clearInlays(editor: Editor) {
        val inlays = editor.inlayModel.getAfterLineEndElementsInRange(0, editor.document.textLength)
            .filter { it.getUserData(ERROR_INLAY_KEY) == true }
        inlays.forEach { it.dispose() }
    }

    private fun refreshEditor(project: Project, editor: Editor) {
        val document = editor.document
        val markupModel = DocumentMarkupModel.forDocument(document, project, false) as? MarkupModelEx ?: return

        val lineSeverities = mutableMapOf<Int, HighlightSeverity>()
        markupModel.processRangeHighlightersOverlappingWith(0, document.textLength) { highlighter ->
            HighlightInfo.fromRangeHighlighter(highlighter)?.let { info ->
                val line = document.getLineNumber(info.startOffset)
                val severity = info.severity
                if (severity.myVal >= HighlightSeverity.WARNING.myVal) {
                    val currentMax = lineSeverities[line]
                    if (currentMax == null || severity.myVal > currentMax.myVal) {
                        lineSeverities[line] = severity
                    }
                }
            }
            true
        }

        syncInlays(editor, lineSeverities)
    }

    private fun syncInlays(editor: Editor, lineSeverities: Map<Int, HighlightSeverity>) {
        val document = editor.document
        val existingInlays = editor.inlayModel.getAfterLineEndElementsInRange(0, document.textLength)
            .filter { it.getUserData(ERROR_INLAY_KEY) == true }
            .associateBy { document.getLineNumber(it.offset) }

        existingInlays.forEach { (line, inlay) ->
            val newSeverity = lineSeverities[line]
            if (newSeverity == null || newSeverity != inlay.getUserData(ERROR_SEVERITY_KEY)) {
                inlay.dispose()
            }
        }

        for ((line, severity) in lineSeverities) {
            val alreadyPresent = existingInlays[line]?.let { it.isValid && it.getUserData(ERROR_SEVERITY_KEY) == severity } ?: false
            if (!alreadyPresent) {
                addErrorInlay(editor, line, severity)
            }
        }
    }

    private fun addErrorInlay(editor: Editor, line: Int, severity: HighlightSeverity) {
        val icon = getIconForSeverity(severity) ?: return
        val lineEnd = editor.document.getLineEndOffset(line)
        
        val inlay = editor.inlayModel.addAfterLineEndElement(
            lineEnd,
            true,
            ErrorInlayRenderer(icon)
        )
        
        inlay?.apply {
            putUserData(ERROR_INLAY_KEY, true)
            putUserData(ERROR_SEVERITY_KEY, severity)
        }
    }

    private fun getIconForSeverity(severity: HighlightSeverity): Icon? = when {
        severity >= HighlightSeverity.ERROR -> PluginIcons.ERROR
        severity >= HighlightSeverity.WARNING -> PluginIcons.BASE
        else -> null
    }
}
