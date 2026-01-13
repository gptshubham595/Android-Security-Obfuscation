package h4;

import c4.x1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a0 extends b implements x1 {

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2455d = AtomicIntegerFieldUpdater.newUpdater(a0.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f2456c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public a0(long j5, a0 a0Var, int i5) {
        super(a0Var);
        this.f2456c = j5;
        this.cleanedAndPointers$volatile = i5 << 16;
    }

    @Override // h4.b
    public boolean k() {
        return f2455d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f2455d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i5, Throwable th, m3.g gVar);

    public final void t() {
        if (f2455d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i5;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2455d;
        do {
            i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i5, 65536 + i5));
        return true;
    }
}
