package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z0 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f579f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z0(a1 a1Var, int i4) {
        super(0);
        this.f578e = i4;
        this.f579f = a1Var;
    }

    @Override // o3.a
    public final Object a() {
        z0.c0 placementScope;
        switch (this.f578e) {
            case 0:
                a1 a1Var = this.f579f;
                n0 n0Var = a1Var.f309i;
                n0Var.f462i = 0;
                x.e eVarV = n0Var.f454a.v();
                Object[] objArr = eVarV.f3741d;
                int i4 = eVarV.f3743f;
                for (int i5 = 0; i5 < i4; i5++) {
                    a1 a1Var2 = ((k0) objArr[i5]).G.f469p;
                    a1Var2.f311k = a1Var2.f312l;
                    a1Var2.f312l = Integer.MAX_VALUE;
                    a1Var2.f319s = false;
                    if (a1Var2.f315o == g0.f373e) {
                        a1Var2.f315o = g0.f374f;
                    }
                }
                k0 k0Var = n0Var.f454a;
                k0 k0Var2 = n0Var.f454a;
                x.e eVarV2 = k0Var.v();
                Object[] objArr2 = eVarV2.f3741d;
                int i6 = eVarV2.f3743f;
                for (int i7 = 0; i7 < i6; i7++) {
                    ((k0) objArr2[i7]).G.f469p.f323w.getClass();
                }
                a1Var.E().a0().b();
                x.e eVarV3 = k0Var2.v();
                Object[] objArr3 = eVarV3.f3741d;
                int i8 = eVarV3.f3743f;
                for (int i9 = 0; i9 < i8; i9++) {
                    k0 k0Var3 = (k0) objArr3[i9];
                    n0 n0Var2 = k0Var3.G;
                    if (n0Var2.f469p.f311k != k0Var3.s()) {
                        k0Var2.L();
                        k0Var2.z();
                        if (k0Var3.s() == Integer.MAX_VALUE) {
                            if (n0Var2.f456c) {
                                w0 w0Var = n0Var2.f470q;
                                p3.g.b(w0Var);
                                w0Var.R(false);
                            }
                            n0Var2.f469p.T();
                        }
                    }
                }
                x.e eVarV4 = k0Var2.v();
                Object[] objArr4 = eVarV4.f3741d;
                int i10 = eVarV4.f3743f;
                for (int i11 = 0; i11 < i10; i11++) {
                    l0 l0Var = ((k0) objArr4[i11]).G.f469p.f323w;
                    l0Var.getClass();
                    l0Var.f442c = false;
                }
                break;
            case 1:
                a1 a1Var3 = this.f579f;
                a1Var3.f309i.a().c(a1Var3.A);
                break;
            default:
                a1 a1Var4 = this.f579f;
                n0 n0Var3 = a1Var4.f309i;
                k1 k1Var = n0Var3.a().f430s;
                if (k1Var == null || (placementScope = k1Var.f504n) == null) {
                    placementScope = ((c1.w) l.r(n0Var3.f454a)).getPlacementScope();
                }
                o3.c cVar = a1Var4.F;
                if (cVar == null) {
                    k1 k1VarA = n0Var3.a();
                    long j4 = a1Var4.G;
                    placementScope.getClass();
                    z0.c0.a(placementScope, k1VarA);
                    k1VarA.O(o1.b.q(j4, k1VarA.f3857h), 0.0f, null);
                } else {
                    k1 k1VarA2 = n0Var3.a();
                    long j5 = a1Var4.G;
                    placementScope.getClass();
                    z0.c0.a(placementScope, k1VarA2);
                    k1VarA2.O(o1.b.q(j5, k1VarA2.f3857h), 0.0f, cVar);
                }
                break;
        }
        return d3.n.f1059a;
    }
}
