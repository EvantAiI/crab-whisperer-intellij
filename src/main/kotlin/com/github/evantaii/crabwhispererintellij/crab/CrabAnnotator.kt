package com.github.evantaii.crabwhispererintellij.crab

import com.intellij.lang.annotation.AnnotationHolder
import com.intellij.lang.annotation.Annotator
import com.intellij.openapi.diagnostic.Logger
import com.intellij.psi.PsiElement

class CrabAnnotator : Annotator {
    private val LOG = Logger.getInstance(CrabAnnotator::class.java)

    override fun annotate(element: PsiElement, holder: AnnotationHolder) {
        // This is called for every PSI element in Rust files.
        // Logic for detecting borrow checker errors will go here.
        LOG.info("Annotating element: ${element.text.take(20)}... (Type: ${element.javaClass.simpleName})")
    }
}
