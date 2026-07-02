# Sardine — a Java logging framework built from scratch

A production-grade logging library built from scratch as an in-depth learning project.
No Log4j. No Logback. No SLF4J under the hood — just Java, from the ground up.

---

## Why

Most Java developers use logging frameworks without understanding what's happening inside them.
This project builds one from scratch — every layer, every design decision, every trade-off —
to develop a deep understanding of concurrency, I/O, JVM internals, and API design.

---

## What gets built

| Layer | What |
|---|---|
| Core | `LogRecord`, log levels, synchronous appenders |
| Formatters | Pattern-based, JSON, ANSI color |
| Async engine | `BlockingQueue`, ring buffer, backpressure |
| Rolling files | Size/time rotation, GZip, retention |
| Thread safety | MDC, `ThreadLocal`, concurrent stress testing |
| Configuration | YAML config, logger hierarchy, hot reload |
| Observability | SLF4J bridge, Prometheus metrics, OpenTelemetry |
| Hardening | JMH benchmarks, GC profiling, fault injection |

---

## Checkpoints

### CP1 — Logger core
> *What is a log event, and how does it travel to output?*

- `LogRecord` POJO — timestamp, level, message, thread name, logger name
- Log levels: `TRACE` `DEBUG` `INFO` `WARN` `ERROR` `FATAL`
- Synchronous `ConsoleAppender` and `FileAppender`
- Level filtering — messages below the configured level are suppressed

**Done when:** `Logger.log(INFO, "hello")` writes to stdout and file. `Logger.log(DEBUG, ...)` is suppressed when level is `INFO`. Zero `System.out.println` calls in library code.

---

### CP2 — Formatters and layouts
> *How do logging frameworks let you control output format?*

- `Formatter` interface: `String format(LogRecord record)`
- `PatternFormatter` — configurable via format string e.g. `%d{ISO} [%t] %-5p %c — %m%n`
- `JSONFormatter` — structured output, Elasticsearch/Loki compatible
- ANSI color support in `ConsoleAppender` — color per log level

**Done when:** JSON output parses with Gson without errors. Adding a new formatter requires zero changes to appender code.

---

### CP3 — Async engine
> *How do high-throughput loggers avoid blocking the calling thread?*

- Background writer thread draining a `BlockingQueue<LogRecord>`
- Ring buffer variant — LMAX Disruptor-style, pre-allocated slots, no GC pressure
- Backpressure strategies: block caller / drop oldest / drop newest
- Graceful shutdown via `Runtime.addShutdownHook` — drain queue before JVM exit
- JMH benchmarks — sync vs async throughput across thread counts

**Done when:** JMH shows async throughput ≥ 5× sync at 8 threads. Zero log lines lost on clean shutdown.

---

### CP4 — Rolling file appenders
> *How do production systems avoid unbounded disk usage?*

- Size-based rolling — roll when file exceeds N MB, suffix with index
- Time-based rolling — daily/hourly rotation with date suffix
- GZip compression of rolled files via `GZIPOutputStream`
- Retention policy — auto-delete files older than N days

**Done when:** 11 MB written into a 10 MB max appender produces exactly 2 files. Rolled file decompresses cleanly with `gunzip`. No data loss at the rollover boundary.

---

### CP5 — Thread safety and MDC
> *How do frameworks correlate logs across a multi-threaded request lifecycle?*

- Thread-safety audit — all appenders safe under concurrent access (locks or CAS)
- `MDC` — `ThreadLocal<Map<String, String>>` for per-request context (`requestId`, `userId`, etc.)
- MDC propagation across async tasks via `ThreadPoolExecutor` wrapper
- Stress test: 50+ concurrent threads, zero garbled lines

**Done when:** Line count in the output file exactly equals the number of `log()` calls made across all threads. MDC values propagate correctly into `CompletableFuture` tasks.

---

### CP6 — Configuration and hierarchy
> *How do Log4j and Logback let you configure behaviour without touching code?*

- YAML / `.properties` config — declare loggers, levels, appenders
- Logger hierarchy — `com.app.service` inherits level from `com.app` → `com` → root
- `LoggerFactory` with name-based lookup and instance caching
- Hot reload — `WatchService` watches config file, applies changes live without restart
- Environment variable overrides — 12-factor app style

**Done when:** Changing level from `INFO` to `DEBUG` in YAML takes effect within 5 seconds, no restart. `LoggerFactory.getLogger("x")` called 100× returns the same instance.

---

### CP7 — SLF4J bridge and observability
> *How do you plug your logger into the existing Java ecosystem?*

- SLF4J `StaticLoggerBinder` — any SLF4J-using library (Spring, Hibernate, etc.) routes through this logger
- Internal metrics: queue depth, dropped events, write latency
- Prometheus-compatible `/metrics` endpoint (embedded Jetty)
- OpenTelemetry trace context injection — `traceId` and `spanId` in JSON output
- Pluggable alert hook — registered handler called on every `ERROR` / `FATAL`

**Done when:** A Spring Boot app using `slf4j-api` + this bridge JAR routes its logs here. `curl localhost:PORT/metrics` returns `logged_events_total` in Prometheus text format.

---

### CP8 — Hardening and benchmarks
> *What separates a toy logger from a battle-tested one?*

- JMH microbenchmarks — log-path latency (ns), allocation rate per call
- Object pooling — reuse `LogRecord` instances, avoid per-call allocation
- GC pressure audit — async-profiler / Java Flight Recorder flame graphs
- Fault injection — full disk, slow I/O, corrupt config — verify graceful fallback
- Final comparison: throughput vs Log4j2 and Logback on the same JMH suite
- Package as a Maven artifact — runnable JAR + `pom.xml`

**Done when:** async-profiler shows < 1 object allocated per `log()` call in the hot path. Full-disk scenario degrades gracefully without crashing the app. Throughput within 50% of Log4j2 async on the same benchmark.

---

## Stack

| | |
|---|---|
| Language | Java 17+ |
| Build | Maven |
| Testing | JUnit 5 |
| Benchmarking | JMH |
| Profiling | async-profiler, Java Flight Recorder |
| Config | SnakeYAML |
| Observability | SLF4J API, OpenTelemetry API, Prometheus text format |

---

## Pace

```
Week 1  →  CP1 + CP2   (core + formatters)
Week 2  →  CP3 + CP4   (async engine + rolling files)
Week 3  →  CP5 + CP6   (thread safety + config)
Week 4  →  CP7 + CP8   (observability + hardening)
```

---

## References

- [Log4j2 source](https://github.com/apache/logging-log4j2) — `AsyncAppender`, `RollingFileAppender`
- [Logback source](https://github.com/qos-ch/logback) — MDC, logger context
- [LMAX Disruptor](https://github.com/LMAX-Exchange/disruptor) — ring buffer design for CP3
- [SLF4J manual](https://www.slf4j.org/manual.html) — bridge implementation for CP7
- [JMH samples](https://github.com/openjdk/jmh/tree/master/jmh-samples) — benchmark patterns for CP3 and CP8