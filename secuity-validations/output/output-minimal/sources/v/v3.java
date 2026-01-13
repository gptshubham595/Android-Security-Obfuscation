package v;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class v3 implements h0.k, Iterable, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final u3 f5525m;

    /* renamed from: n, reason: collision with root package name */
    private final int f5526n;

    /* renamed from: o, reason: collision with root package name */
    private final int f5527o;

    public v3(u3 u3Var, int i5, int i6) {
        this.f5525m = u3Var;
        this.f5526n = i5;
        this.f5527o = i6;
    }

    private final void b() {
        if (this.f5525m.s() != this.f5527o) {
            w3.u();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        b();
        this.f5525m.A(this.f5526n);
        u3 u3Var = this.f5525m;
        int i5 = this.f5526n;
        return new b1(u3Var, i5 + 1, i5 + w3.o(u3Var.n(), this.f5526n));
    }
}
