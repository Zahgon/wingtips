package com.nike.wingtips.util.asynchelperwrapper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * A wrapper around any {@link ExecutorService} instance that causes the current (method caller's) tracing state to hop
 * threads when {@link Runnable}s or {@link Callable}s are supplied for execution. Simply supply the constructor with
 * the delegate {@link ExecutorService} you want to wrap (often one from {@link java.util.concurrent.Executors}) and
 * then treat it like any other {@link ExecutorService}. Shutdown and termination methods pass through to the
 * delegate - {@link ExecutorServiceWithTracing} does not contain any state of its own.
 *
 * <p>WARNING: Keep in mind that you should avoid using a {@link ExecutorServiceWithTracing} when spinning off
 * background threads that aren't tied to a specific trace, or in any other situation where an executed
 * {@link Runnable}/{@link Callable} should *not* automatically inherit the calling thread's tracing state!
 *
 * <p>Usage example (written with Java 8 lambda syntax for the {@link Runnable} for brevity):
 * <pre>
 * // In some setup location, create the ExecutorServiceWithTracing.
 * ExecutorService tracingAwareExecutorService = new ExecutorServiceWithTracing(Executors.newCachedThreadPool());
 *
 * // ...
 *
 * // Elsewhere, setup the tracing state for the caller's thread.
 * Tracer.getInstance().startRequestWithRootSpan("someRootSpan");
 * TracingState callerThreadTracingState = TracingState.getCurrentThreadTracingState();
 *
 * // Tell the tracing-wrapped executor to execute a Runnable.
 * tracingAwareExecutorService.execute(() -> {
 *     // Runnable's execution code goes here.
 *     // The important bit is that although we are no longer on the caller's thread, this Runnable's thread
 *     //     will have the same tracing state as the caller. The following line will not throw an exception.
 *     assert callerThreadTracingState.equals(TracingState.getCurrentThreadTracingState());
 * });
 * </pre>
 *
 * @author Nic Munroe
 */
public class ExecutorServiceWithTracing implements ExecutorService {

    protected final ExecutorService delegate;

    /**
     * Creates a new instance that wraps the given delegate {@link ExecutorService} so that when {@link Runnable}s
     * or {@link Callable}s are executed they will automatically inherit the tracing state of the thread that called
     * the {@link ExecutorService} method.
     *
     * <p>WARNING: Keep in mind that you should avoid using a {@link ExecutorServiceWithTracing} when spinning off
     * background threads that aren't tied to a specific trace, or in any other situation where an executed
     * {@link Runnable}/{@link Callable} should *not* automatically inherit the calling thread's tracing state!
     *
     * @param delegate The {@link ExecutorService} to delegate all calls to.
     */
    public ExecutorServiceWithTracing(ExecutorService delegate) {
        this.delegate = delegate;
    }

    /**
     * Factory method that creates a new instance that wraps the given delegate {@link ExecutorService} so that when
     * {@link Runnable}s or {@link Callable}s are executed they will automatically inherit the tracing state of the
     * thread that called the {@link ExecutorService} method. Equivalent to calling:
     * {@code new ExecutorServiceWithTracing(delegate)}.
     *
     * <p>WARNING: Keep in mind that you should avoid using a {@link ExecutorServiceWithTracing} when spinning off
     * background threads that aren't tied to a specific trace, or in any other situation where an executed
     * {@link Runnable}/{@link Callable} should *not* automatically inherit the calling thread's tracing state!
     *
     * @param delegate The {@link ExecutorService} to delegate all calls to.
     * @return {@code new ExecutorServiceWithTracing(delegate)}
     */
    public static ExecutorServiceWithTracing withTracing(ExecutorService delegate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isShutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTerminated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Future<T> submit(Callable<T> task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Future<T> submit(Runnable task, T result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<?> submit(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> List<Callable<T>> convertToCallableWithTracingList(Collection<? extends Callable<T>> tasks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void execute(Runnable command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
