package c4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i1 extends p1 {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1440r = AtomicIntegerFieldUpdater.newUpdater(i1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* renamed from: q, reason: collision with root package name */
    private final u3.l f1441q;

    public i1(u3.l lVar) {
        this.f1441q = lVar;
    }

    @Override // c4.p1
    public boolean w() {
        return true;
    }

    @Override // c4.p1
    public void x(Throwable th) {
        if (f1440r.compareAndSet(this, 0, 1)) {
            this.f1441q.i(th);
        }
    }
}
