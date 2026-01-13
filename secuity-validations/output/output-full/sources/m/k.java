package m;

import b1.r0;
import b1.x;
import z0.a0;
import z0.d0;
import z0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k extends h0.l implements x {

    /* renamed from: r, reason: collision with root package name */
    public int f2088r;

    /* renamed from: s, reason: collision with root package name */
    public float f2089s;

    @Override // b1.x
    public final a0 n(r0 r0Var, y yVar, long j4) {
        int iH;
        int iF;
        int iE;
        int iJ;
        if (!w1.a.d(j4) || this.f2088r == 1) {
            iH = w1.a.h(j4);
            iF = w1.a.f(j4);
        } else {
            iH = o.d.j(Math.round(w1.a.f(j4) * this.f2089s), w1.a.h(j4), w1.a.f(j4));
            iF = iH;
        }
        if (!w1.a.c(j4) || this.f2088r == 2) {
            int iG = w1.a.g(j4);
            iE = w1.a.e(j4);
            iJ = iG;
        } else {
            iJ = o.d.j(Math.round(w1.a.e(j4) * this.f2089s), w1.a.g(j4), w1.a.e(j4));
            iE = iJ;
        }
        d0 d0VarC = yVar.c(w1.b.a(iH, iF, iJ, iE));
        return r0Var.f(d0VarC.f3853d, d0VarC.f3854e, e3.v.f1131d, new j(d0VarC, 0));
    }
}
