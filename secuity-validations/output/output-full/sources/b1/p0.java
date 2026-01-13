package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p0 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f488g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f489h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, long j4, long j5, u1 u1Var) {
        super(0);
        this.f486e = r0Var;
        this.f487f = j4;
        this.f488g = j5;
        this.f489h = u1Var;
    }

    @Override // o3.a
    public final Object a() {
        r0 r0Var = this.f486e;
        r0Var.d0().f477d = false;
        r0Var.d0().f478e = this.f487f;
        r0Var.d0().f479f = this.f488g;
        o3.c cVarE = this.f489h.f534d.e();
        if (cVarE != null) {
            cVarE.h(r0Var.d0());
        }
        return d3.n.f1059a;
    }
}
