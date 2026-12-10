package repro

import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Provider
import dev.zacsweers.metro.createGraph

interface Tracker
object NoOpTracker : Tracker

@Inject
class ProviderDefault(val tracker: Provider<Tracker> = { NoOpTracker }) {
  fun run(): Tracker = tracker()
}

@Inject
class NullableProviderDefault(val tracker: Provider<Tracker?> = { null }) {
  fun run(): Tracker? = tracker()
}

@Inject
class LazyDefault(val tracker: Lazy<Tracker> = lazy { NoOpTracker }) {
  fun run(): Tracker = tracker.value
}

@Inject
class PlainDefault(val tracker: Tracker = NoOpTracker) {
  fun run(): Tracker = tracker
}

@Inject
class FunctionDefault(val tracker: () -> Tracker = { NoOpTracker }) {
  fun run(): Tracker = tracker()
}

@DependencyGraph
interface AppGraph {
  val providerDefault: Provider<ProviderDefault>
  val nullableProviderDefault: Provider<NullableProviderDefault>
  val lazyDefault: Provider<LazyDefault>
  val plainDefault: Provider<PlainDefault>
  val functionDefault: Provider<FunctionDefault>
}

fun main() {
  val g = createGraph<AppGraph>()
  runCatching { g.providerDefault().run() }.also(::println)
  runCatching { g.nullableProviderDefault().run() }.also(::println)
  runCatching { g.lazyDefault().run() }.also(::println)
  runCatching { g.plainDefault().run() }.also(::println)
  runCatching { g.functionDefault().run() }.also(::println)
}
