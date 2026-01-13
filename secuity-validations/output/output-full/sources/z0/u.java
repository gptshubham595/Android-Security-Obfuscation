package z0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class u implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.t f3949b;

    public u(v vVar, s.t tVar) {
        this.f3948a = vVar;
        this.f3949b = tVar;
        int[] iArr = i.n.f1553a;
        new i.w();
    }

    @Override // z0.j0
    public final void a() {
        v vVar = this.f3948a;
        b1.k0 k0Var = vVar.f3950d;
        vVar.d();
        b1.k0 k0Var2 = (b1.k0) vVar.f3958l.j(this.f3949b);
        if (k0Var2 != null) {
            if (vVar.f3963q <= 0) {
                y0.a.b("No pre-composed items to dispose");
            }
            int i4 = ((x.b) k0Var.m()).f3735d.i(k0Var2);
            if (i4 < ((x.b) k0Var.m()).f3735d.f3743f - vVar.f3963q) {
                y0.a.b("Item is not in pre-composed item range");
            }
            vVar.f3962p++;
            vVar.f3963q--;
            o oVar = (o) vVar.f3954h.g(k0Var2);
            if (oVar != null) {
                oVar.getClass();
            }
            int i5 = (((x.b) k0Var.m()).f3735d.f3743f - vVar.f3963q) - vVar.f3962p;
            k0Var.f419r = true;
            k0Var.I(i4, i5, 1);
            k0Var.f419r = false;
            vVar.c(i5);
        }
    }
}
