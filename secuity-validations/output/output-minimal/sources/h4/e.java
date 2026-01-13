package h4;

import java.util.Collection;
import java.util.ServiceLoader;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final Collection f2464a = a4.g.g(a4.g.c(ServiceLoader.load(c4.e0.class, c4.e0.class.getClassLoader()).iterator()));

    public static final Collection a() {
        return f2464a;
    }

    public static final void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
