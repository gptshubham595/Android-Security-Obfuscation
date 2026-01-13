package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class u0 implements m3 {

    /* renamed from: m, reason: collision with root package name */
    private final u3.l f5501m;

    /* renamed from: n, reason: collision with root package name */
    private v0 f5502n;

    public u0(u3.l lVar) {
        this.f5501m = lVar;
    }

    @Override // v.m3
    public void d() {
        this.f5502n = (v0) this.f5501m.i(z0.f5574a);
    }

    @Override // v.m3
    public void i() {
        v0 v0Var = this.f5502n;
        if (v0Var != null) {
            v0Var.a();
        }
        this.f5502n = null;
    }

    @Override // v.m3
    public void g() {
    }
}
