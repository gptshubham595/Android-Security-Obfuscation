package z0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k0 extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f3882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(l0 l0Var, int i4) {
        super(2);
        this.f3881e = i4;
        this.f3882f = l0Var;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f3881e) {
            case 0:
                this.f3882f.a().f3951e = (v.u) obj2;
                break;
            case 1:
                b1.k0 k0Var = (b1.k0) obj;
                s sVar = new s(this.f3882f.a(), (o3.e) obj2);
                if (!p3.g.a(k0Var.f425x, sVar)) {
                    k0Var.f425x = sVar;
                    k0Var.B();
                }
                break;
            default:
                b1.k0 k0Var2 = (b1.k0) obj;
                v vVar = k0Var2.H;
                if (vVar == null) {
                    vVar = new v(k0Var2);
                    k0Var2.H = vVar;
                }
                l0 l0Var = this.f3882f;
                l0Var.f3890a = vVar;
                l0Var.a().d();
                l0Var.a();
                break;
        }
        return d3.n.f1059a;
    }
}
