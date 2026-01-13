package f0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l0 implements k0 {

    /* renamed from: m, reason: collision with root package name */
    private final d0.a f2069m = new d0.a(0);

    public final boolean p(int i5) {
        return (i5 & h.a(this.f2069m.get())) != 0;
    }

    public final void q(int i5) {
        int iA;
        do {
            iA = h.a(this.f2069m.get());
            if ((iA & i5) != 0) {
                return;
            }
        } while (!this.f2069m.compareAndSet(iA, h.a(iA | i5)));
    }
}
