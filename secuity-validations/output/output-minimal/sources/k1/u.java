package k1;

import i.j0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final d1.g0 f3153a;

    /* renamed from: b, reason: collision with root package name */
    private final c f3154b;

    /* renamed from: c, reason: collision with root package name */
    private final i.m f3155c;

    /* renamed from: d, reason: collision with root package name */
    private final j0 f3156d = new j0(2);

    public u(d1.g0 g0Var, c cVar, i.m mVar) {
        this.f3153a = g0Var;
        this.f3154b = cVar;
        this.f3155c = mVar;
    }

    public final m a(int i5) {
        return (m) this.f3155c.b(i5);
    }

    public final j0 b() {
        return this.f3156d;
    }

    public final m c() {
        return this.f3153a;
    }

    public final r d() {
        return new r(this.f3154b, false, this.f3153a, new k());
    }

    public final void e(m mVar, k kVar) {
        j0 j0Var = this.f3156d;
        Object[] objArr = j0Var.f2643a;
        int i5 = j0Var.f2644b;
        for (int i6 = 0; i6 < i5; i6++) {
            ((o) objArr[i6]).a(mVar, kVar);
        }
    }
}
