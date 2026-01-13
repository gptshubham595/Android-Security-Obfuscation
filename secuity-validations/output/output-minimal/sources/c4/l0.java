package c4;

import c4.x0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l0 extends x0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: u, reason: collision with root package name */
    public static final l0 f1454u;

    /* renamed from: v, reason: collision with root package name */
    private static final long f1455v;

    static {
        Long l4;
        l0 l0Var = new l0();
        f1454u = l0Var;
        w0.I(l0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f1455v = timeUnit.toNanos(l4.longValue());
    }

    private l0() {
    }

    private final synchronized void i0() {
        if (l0()) {
            debugStatus = 3;
            d0();
            v3.n.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread j0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f1454u.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean k0() {
        return debugStatus == 4;
    }

    private final boolean l0() {
        int i5 = debugStatus;
        return i5 == 2 || i5 == 3;
    }

    private final synchronized boolean m0() {
        if (l0()) {
            return false;
        }
        debugStatus = 1;
        v3.n.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void n0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // c4.y0
    protected Thread O() {
        Thread thread = _thread;
        return thread == null ? j0() : thread;
    }

    @Override // c4.y0
    protected void P(long j5, x0.b bVar) {
        n0();
    }

    @Override // c4.x0
    public void U(Runnable runnable) {
        if (k0()) {
            n0();
        }
        super.U(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB0;
        e2.f1426a.d(this);
        c.a();
        try {
            if (!m0()) {
                if (zB0) {
                    return;
                } else {
                    return;
                }
            }
            long j5 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jL = L();
                if (jL == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j5 == Long.MAX_VALUE) {
                        j5 = f1455v + jNanoTime;
                    }
                    long j6 = j5 - jNanoTime;
                    if (j6 <= 0) {
                        _thread = null;
                        i0();
                        c.a();
                        if (b0()) {
                            return;
                        }
                        O();
                        return;
                    }
                    jL = y3.g.i(jL, j6);
                } else {
                    j5 = Long.MAX_VALUE;
                }
                if (jL > 0) {
                    if (l0()) {
                        _thread = null;
                        i0();
                        c.a();
                        if (b0()) {
                            return;
                        }
                        O();
                        return;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jL);
                }
            }
        } finally {
            _thread = null;
            i0();
            c.a();
            if (!b0()) {
                O();
            }
        }
    }

    @Override // c4.x0, c4.w0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // c4.d0
    public String toString() {
        return "DefaultExecutor";
    }
}
