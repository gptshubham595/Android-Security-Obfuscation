package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v0 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f541f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f542g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var, r1 r1Var, long j4) {
        super(0);
        this.f540e = w0Var;
        this.f541f = r1Var;
        this.f542g = j4;
    }

    @Override // o3.a
    public final Object a() {
        s0 s0VarQ0;
        n0 n0Var = this.f540e.f543i;
        z0.c0 placementScope = null;
        if (l.m(n0Var.f454a) || n0Var.f456c) {
            k1 k1Var = n0Var.a().f430s;
            if (k1Var != null) {
                placementScope = k1Var.f504n;
            }
        } else {
            k1 k1Var2 = n0Var.a().f430s;
            if (k1Var2 != null && (s0VarQ0 = k1Var2.q0()) != null) {
                placementScope = s0VarQ0.f504n;
            }
        }
        if (placementScope == null) {
            placementScope = ((c1.w) this.f541f).getPlacementScope();
        }
        s0 s0VarQ02 = n0Var.a().q0();
        p3.g.b(s0VarQ02);
        z0.c0.j(placementScope, s0VarQ02, this.f542g);
        return d3.n.f1059a;
    }
}
