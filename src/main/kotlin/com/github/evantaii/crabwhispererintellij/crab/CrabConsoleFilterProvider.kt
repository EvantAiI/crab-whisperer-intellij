package com.github.evantaii.crabwhispererintellij.crab

import com.intellij.execution.filters.ConsoleFilterProvider
import com.intellij.execution.filters.Filter
import com.intellij.openapi.project.Project
import com.intellij.openapi.diagnostic.Logger

class CrabConsoleFilterProvider : ConsoleFilterProvider {
    private val LOG = Logger.getInstance(CrabConsoleFilterProvider::class.java)

    override fun getDefaultFilters(project: Project): Array<Filter> {
        LOG.info("Registering CrabConsoleFilter...")
        return arrayOf(CrabConsoleFilter())
    }
}

class CrabConsoleFilter : Filter {
    private val LOG = Logger.getInstance(CrabConsoleFilter::class.java)

    override fun applyFilter(line: String, entireLength: Int): Filter.Result? {
        // This is called for every line in the console output.
        // Logic for intercepting cargo errors will go here.
        if (line.contains("error[E")) {
            LOG.info("Rust error detected in console: $line")
        }
        return null // We don't want to change the line yet, just log for now.
    }
}
