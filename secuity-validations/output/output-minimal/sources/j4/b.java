package j4;

import c4.d0;
import c4.d1;
import h4.e0;
import h4.g0;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends d1 implements Executor {

    /* renamed from: p, reason: collision with root package name */
    public static final b f2994p = new b();

    /* renamed from: q, reason: collision with root package name */
    private static final d0 f2995q = d0.w(k.f3012o, g0.e("kotlinx.coroutines.io.parallelism", y3.g.e(64, e0.a()), 0, 0, 12, null), null, 2, null);

    private b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        l(m3.h.f3540m, runnable);
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        f2995q.l(gVar, runnable);
    }

    @Override // c4.d0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // c4.d0
    public d0 v(int i5, String str) {
        return k.f3012o.v(i5, str);
    }
}
