package io.github.soleworks.validity.harness

import java.io.File

private val CONSTRAINT_FACTS_FORMAT = Regex(
    """<ConstraintFacts code="(\w+)"(?: message="([^"]*)" change='(?:(\w+) \{ )?(\w+) = "…"(?: })?')? />"""
)

/** A constraint's section of a docs page: its `###` heading and the text under it. */
class ConstraintSection(
    val page: File,
    val name: String,
    text: String
) {
    /** The groups of its ConstraintFacts (code, message, block and name of the message), or `null` without one. */
    val facts: List<String>? = CONSTRAINT_FACTS_FORMAT.find(text)?.groupValues

    fun messageMismatch(
        withDefault: Set<String>,
        messages: Map<Pair<String, String>, String>
    ): String? {
        val (message, block, key) = facts?.drop(2) ?: return null
        val expected = messages[block to key]
        val where = "${page.docsPath}: $name"

        return when {
            message.isEmpty() && name in withDefault -> "$where has no message"
            message.isEmpty() -> null
            expected == null -> "$where points at no message $block.$key"
            expected != message -> """$where says "$message", the code "$expected""""
            else -> null
        }
    }
}
