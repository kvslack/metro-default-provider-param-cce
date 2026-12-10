# Metro: `ClassCastException` when a `Provider<T>` / `Lazy<T>` constructor param has a default value

Minimal repro for a Metro bug. If an `@Inject` constructor's `Provider<T>` or `Lazy<T>` parameter has a default value and nothing is bound for it, the generated factory's `create$default` wraps the default in one more `Provider`. Calling it returns the default lambda (or the default `Lazy`) instead of a `T`. A plain `T` default and a `() -> T` default work.

It only happens when the graph creates the class through its factory. Here the graph requests each class as `Provider<X>`; a scoped class or a `Lazy<X>` / `() -> X` request hits it too. A plain unscoped accessor calls the constructor directly and doesn't crash.

Metro 1.6.1, Kotlin 2.5.0. Plain JVM, no interop.

```shell
./gradlew run
```

Expected output:

```text
Failure(java.lang.ClassCastException: class repro.ProviderDefault$MetroFactory$Companion$$Lambda ... cannot be cast to class repro.Tracker ...)
Failure(java.lang.ClassCastException: class repro.NullableProviderDefault$MetroFactory$Companion$$Lambda ... cannot be cast to class repro.Tracker ...)
Failure(java.lang.ClassCastException: class kotlin.SynchronizedLazyImpl cannot be cast to class repro.Tracker ...)
Success(repro.NoOpTracker@...)
Success(repro.NoOpTracker@...)
```

The code is in [`src/main/kotlin/repro/Repro.kt`](src/main/kotlin/repro/Repro.kt).
