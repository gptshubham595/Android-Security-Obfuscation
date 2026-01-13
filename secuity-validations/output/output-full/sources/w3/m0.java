package w3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m0 extends r0 {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3691i = AtomicIntegerFieldUpdater.newUpdater(m0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* renamed from: h, reason: collision with root package name */
    public final q0 f3692h;

    public m0(q0 q0Var) {
        this.f3692h = q0Var;
    }

    @Override // w3.r0
    public final boolean k() {
        return true;
    }

    @Override // w3.r0
    public final void l(Throwable th) {
        if (f3691i.compareAndSet(this, 0, 1)) {
            this.f3692h.h(th);
        }
    }
}
