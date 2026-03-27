package com.github.evantaii.crabwhispererintellij.icons

import com.intellij.openapi.util.IconLoader
import javax.swing.Icon

object PluginIcons {
    @JvmField
    val ERROR: Icon = IconLoader.getIcon("/images/corro.svg", PluginIcons::class.java)
    
    @JvmField
    val GESTURE: Icon = IconLoader.getIcon("/images/ferris-flat-gesture.svg", PluginIcons::class.java)
    
    @JvmField
    val HAPPY: Icon = IconLoader.getIcon("/images/ferris-flat-happy.svg", PluginIcons::class.java)
    
    @JvmField
    val BASE: Icon = IconLoader.getIcon("/images/ferris-flat-noshadow.svg", PluginIcons::class.java)
}
