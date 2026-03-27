package com.github.evantaii.crabwhispererintellij.console

import com.intellij.execution.filters.ConsoleFilterProvider
import com.intellij.execution.filters.Filter
import com.intellij.openapi.project.Project

class PluginConsoleFilterProvider : ConsoleFilterProvider {
    override fun getDefaultFilters(project: Project): Array<Filter> {
        return arrayOf(PluginConsoleFilter())
    }
}

class PluginConsoleFilter : Filter {
    override fun applyFilter(line: String, entireLength: Int): Filter.Result? {
        return null
    }
}
