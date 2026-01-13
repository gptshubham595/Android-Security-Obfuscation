package m;

import b1.r0;
import b1.x;
import z0.a0;
import z0.d0;
import z0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class p extends h0.l implements x {

    /* renamed from: r, reason: collision with root package name */
    public o f2102r;

    @Override // b1.x
    public final a0 n(r0 r0Var, y yVar, long j4) {
        float f4 = 0;
        if (Float.compare(this.f2102r.b(r0Var.getLayoutDirection()), f4) < 0 || Float.compare(this.f2102r.d(), f4) < 0 || Float.compare(this.f2102r.c(r0Var.getLayoutDirection()), f4) < 0 || Float.compare(this.f2102r.a(), f4) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iD = r0Var.d(this.f2102r.c(r0Var.getLayoutDirection())) + r0Var.d(this.f2102r.b(r0Var.getLayoutDirection()));
        int iD2 = r0Var.d(this.f2102r.a()) + r0Var.d(this.f2102r.d());
        d0 d0VarC = yVar.c(w1.b.f(-iD, -iD2, j4));
        int i4 = d0VarC.f3853d + iD;
        int iH = w1.a.h(j4);
        int iF = w1.a.f(j4);
        if (i4 < iH) {
            i4 = iH;
        }
        if (i4 <= iF) {
            iF = i4;
        }
        int i5 = d0VarC.f3854e + iD2;
        int iG = w1.a.g(j4);
        int iE = w1.a.e(j4);
        if (i5 < iG) {
            i5 = iG;
        }
        if (i5 <= iE) {
            iE = i5;
        }
        return r0Var.f(iF, iE, e3.v.f1131d, new k0.d(d0VarC, r0Var, this, 2));
    }
}
