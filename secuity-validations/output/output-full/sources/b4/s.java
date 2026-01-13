package b4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import w3.y0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s extends b implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f631d = AtomicIntegerFieldUpdater.newUpdater(s.class, "cleanedAndPointers$volatile");

    /* renamed from: c, reason: collision with root package name */
    public final long f632c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public s(long j4, y3.k kVar, int i4) {
        super(kVar);
        this.f632c = j4;
        this.cleanedAndPointers$volatile = i4 << 16;
    }

    @Override // b4.b
    public final boolean c() {
        return f631d.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f631d.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i4, h3.i iVar);

    public final void h() {
        if (f631d.incrementAndGet(this) == y3.e.f3793b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f631d;
            i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 65536 + i4));
        return true;
    }
}
