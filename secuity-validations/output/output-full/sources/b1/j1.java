package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j1 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(k1 k1Var, int i4) {
        super(0);
        this.f403e = i4;
        this.f404f = k1Var;
    }

    @Override // o3.a
    public final Object a() {
        switch (this.f403e) {
            case 0:
                k1 k1Var = this.f404f;
                n0.j jVar = k1Var.G;
                p3.g.b(jVar);
                k1Var.m0(jVar, k1Var.F);
                break;
            default:
                k1 k1Var2 = this.f404f.f430s;
                if (k1Var2 != null) {
                    k1Var2.z0();
                }
                break;
        }
        return d3.n.f1059a;
    }
}
