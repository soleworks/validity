package io.github.soleworks.validity

// MissingStackTraceRecoverable: without that interface, coroutines rethrow the original exception, which is fine.

/**
 * Thrown by [validateOrThrow] and [ValidationResult.orThrow] when a rule is broken.
 *
 * Its message lists each violation as `path: message`.
 *
 * @property violations every broken rule, in the order the rules are declared, with the constraints of a property
 *     before the violations of its nested objects and elements.
 */
@Suppress("MissingStackTraceRecoverable")
public class ValidationException(
    public val violations: List<Violation>
) : RuntimeException(violations.joinToString { "${it.path}: ${it.message}" })
