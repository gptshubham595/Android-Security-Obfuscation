package c4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o extends v {

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1461c = AtomicIntegerFieldUpdater.newUpdater(o.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public o(m3.d dVar, Throwable th, boolean z4) {
        if (th == null) {
            th = new CancellationException("Continuation " + dVar + " was cancelled normally");
        }
        super(th, z4);
        this._resumed$volatile = 0;
    }

    public final boolean e() {
        return f1461c.compareAndSet(this, 0, 1);
    }
}
