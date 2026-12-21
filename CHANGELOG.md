# Changelog

## [0.6.1](https://github.com/soleworks/validity/compare/v0.6.0...v0.6.1) (2026-12-21)


### Bug Fixes

* **spring:** read a request body as the wrapped reader does ([#91](https://github.com/soleworks/validity/issues/91)) ([1cfd393](https://github.com/soleworks/validity/commit/1cfd3936cb571b98bbc5746de72488a228ed9c1c))

## [0.6.0](https://github.com/soleworks/validity/compare/v0.5.0...v0.6.0) (2026-11-27)


### Features

* **ktor:** add the validity-ktor module with ValidityPlugin ([#80](https://github.com/soleworks/validity/issues/80)) ([072849d](https://github.com/soleworks/validity/commit/072849de1ad1b47711454664df77f1cd1399c55c))
* **spring:** add the validity-spring module ([#81](https://github.com/soleworks/validity/issues/81)) ([e0c61a0](https://github.com/soleworks/validity/commit/e0c61a02627202f8c475f5e1cfe7ad0859443f50))

## [0.5.0](https://github.com/soleworks/validity/compare/v0.4.0...v0.5.0) (2026-11-26)


### Features

* **core:** check one subtype of a value with ifInstanceOf ([#77](https://github.com/soleworks/validity/issues/77)) ([7b399a1](https://github.com/soleworks/validity/commit/7b399a1cd29fa33a1ba1ee43e1715bf0c29077a7))
* **core:** include the rules of a type at the same level ([#76](https://github.com/soleworks/validity/issues/76)) ([f30527a](https://github.com/soleworks/validity/commit/f30527a9780da61dec7bc1f8f0096fb0a59fb8c9))

## [0.4.0](https://github.com/soleworks/validity/compare/v0.3.0...v0.4.0) (2026-11-25)


### ⚠ BREAKING CHANGES

* **core:** the validate functions (validate, validateBlocking, validateOrThrow and validateOrThrowBlocking, on Validatable, ContextualValidatable and Validation) and the MessagesKey constructor take a new trailing parameter, so code compiled against an earlier version fails with NoSuchMethodError until it is recompiled. Source code that calls them does not change: the new parameters have defaults.

### Features

* **core:** translate built-in messages with Language ([#74](https://github.com/soleworks/validity/issues/74)) ([f6d05eb](https://github.com/soleworks/validity/commit/f6d05eb08d48ca26a0fe6f0cf6e1229dd4e293e0))

## [0.3.0](https://github.com/soleworks/validity/compare/v0.2.0...v0.3.0) (2026-11-19)


### ⚠ BREAKING CHANGES

* **core:** add(node) and the ValidationNode constructor are internal. Put the rules of a value that is not a property with required(path, value) { }.

### Bug Fixes

* **build:** ktlint checks the files of a worktree ([#68](https://github.com/soleworks/validity/issues/68)) ([6c3a478](https://github.com/soleworks/validity/commit/6c3a4784566d80f61fc178970ab3f48186729871))


### Code Refactoring

* **core:** hide building a ValidationNode by hand ([#71](https://github.com/soleworks/validity/issues/71)) ([d3b0774](https://github.com/soleworks/validity/commit/d3b07744cb6457d3856298c4c62433d383202db6))

## [0.2.0](https://github.com/soleworks/validity/compare/v0.1.0...v0.2.0) (2026-11-16)


### ⚠ BREAKING CHANGES

* **core:** the <Country>Messages classes moved from io.github.soleworks.validity to io.github.soleworks.validity.constraints.<country>, beside their constraints. Code that names one, such as an extension on BrazilMessages, imports it from the new package; messages { brazil { ... } } is unchanged.

### Code Refactoring

* **core:** move country messages next to constraints ([#64](https://github.com/soleworks/validity/issues/64)) ([9e422a8](https://github.com/soleworks/validity/commit/9e422a80539a8db66e3436a3f7d7483dc69724c6))

## 0.1.0 (2026-11-03)


### Features

* **core:** validate tax documents of 36 countries, one by one or with taxId ([3d826fa](https://github.com/soleworks/validity/commit/3d826fac316896dfd524c3c7a50aa1353746c4f8))
* first release of Validity ([4923d8e](https://github.com/soleworks/validity/commit/4923d8e15c43e9e32390d5f19137e423ba928ed0))
