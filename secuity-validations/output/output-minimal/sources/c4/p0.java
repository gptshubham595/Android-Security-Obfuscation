package c4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p0 extends h4.z {

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1463q = AtomicIntegerFieldUpdater.newUpdater(p0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public p0(m3.g gVar, m3.d dVar) {
        super(gVar, dVar);
    }

    private final boolean R0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1463q;
        do {
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f1463q.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean S0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1463q;
        do {
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 != 0) {
                if (i5 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f1463q.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // h4.z, c4.q1
    protected void H(Object obj) {
        L0(obj);
    }

    @Override // h4.z, c4.a
    protected void L0(Object obj) {
        if (R0()) {
            return;
        }
        h4.i.b(n3.b.c(this.f2513p), x.a(obj, this.f2513p));
    }

    public final Object P0() {
        if (S0()) {
            return n3.b.e();
        }
        Object objH = r1.h(c0());
        if (objH instanceof v) {
            throw ((v) objH).f1500a;
        }
        return objH;
    }
}
