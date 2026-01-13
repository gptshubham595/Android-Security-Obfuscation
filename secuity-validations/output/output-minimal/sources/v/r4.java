package v;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class r4 implements h0.k, Iterable, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final u3 f5468m;

    /* renamed from: n, reason: collision with root package name */
    private final int f5469n;

    /* renamed from: o, reason: collision with root package name */
    private final d1 f5470o;

    /* renamed from: p, reason: collision with root package name */
    private final q4 f5471p;

    /* renamed from: q, reason: collision with root package name */
    private final Object f5472q;

    /* renamed from: r, reason: collision with root package name */
    private final Iterable f5473r = this;

    public r4(u3 u3Var, int i5, d1 d1Var, q4 q4Var) {
        this.f5468m = u3Var;
        this.f5469n = i5;
        this.f5470o = d1Var;
        this.f5471p = q4Var;
        this.f5472q = Integer.valueOf(d1Var.f());
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new p4(this.f5468m, this.f5469n, this.f5470o, this.f5471p);
    }
}
