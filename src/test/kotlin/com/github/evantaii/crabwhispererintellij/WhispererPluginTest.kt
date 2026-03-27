package com.github.evantaii.crabwhispererintellij

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import org.junit.Test

class WhispererPluginTest : BasePlatformTestCase() {

    @Test
    fun testProjectService() {
        assertNotNull(project)
    }
}
