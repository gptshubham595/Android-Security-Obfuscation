package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f0 implements z1 {

    /* renamed from: d, reason: collision with root package name */
    public final o3.c f3194d;

    /* renamed from: e, reason: collision with root package name */
    public g0 f3195e;

    public f0(o3.c cVar) {
        this.f3194d = cVar;
    }

    @Override // v.z1
    public final void e() {
        g0 g0Var = this.f3195e;
        if (g0Var != null) {
            g0Var.a();
        }
        this.f3195e = null;
    }

    @Override // v.z1
    public final void i() {
        this.f3195e = (g0) this.f3194d.h(y.f3422b);
    }

    @Override // v.z1
    public final void j() {
    }
}
