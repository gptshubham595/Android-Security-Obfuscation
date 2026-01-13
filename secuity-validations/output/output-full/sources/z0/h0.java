package z0;

import b1.e2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h0 extends h0.l implements b1.x, e2 {

    /* renamed from: r, reason: collision with root package name */
    public l f3868r;

    /* renamed from: s, reason: collision with root package name */
    public final c1.p0 f3869s;

    public h0(l lVar) {
        this.f3868r = lVar;
        this.f3869s = new c1.p0(9, this, lVar);
    }

    @Override // b1.e2
    public final Object h() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // b1.x
    public final a0 n(b1.r0 r0Var, y yVar, long j4) {
        d0 d0VarC = yVar.c(j4);
        return r0Var.g(d0VarC.f3853d, d0VarC.f3854e, e3.v.f1131d, this.f3869s, new m.j(d0VarC, 3));
    }
}
