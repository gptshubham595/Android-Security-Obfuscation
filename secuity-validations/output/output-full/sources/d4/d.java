package d4;

import b4.v;
import java.util.concurrent.Executor;
import w3.i0;
import w3.p;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends i0 implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final d f1088f = new d();

    /* renamed from: g, reason: collision with root package name */
    public static final p f1089g;

    static {
        l lVar = l.f1102f;
        int i4 = v.f636a;
        if (64 >= i4) {
            i4 = 64;
        }
        f1089g = lVar.l(b4.a.j(i4, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        i(h3.j.f1457d, runnable);
    }

    @Override // w3.p
    public final void i(h3.i iVar, Runnable runnable) {
        f1089g.i(iVar, runnable);
    }

    @Override // w3.p
    public final String toString() {
        return "Dispatchers.IO";
    }
}
