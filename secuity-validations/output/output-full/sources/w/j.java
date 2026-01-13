package w;

import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final j f3597c = new j(0, 2, 1);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        int i4;
        d0.g gVar = (d0.g) k0Var.b(0);
        int iC = f2Var.c((v.a) k0Var.b(1));
        if (f2Var.f3216t >= iC) {
            v.s.c("Check failed");
        }
        o.d.u(f2Var, cVar, iC);
        int i5 = f2Var.f3216t;
        int iD = f2Var.f3218v;
        while (iD >= 0 && !f2Var.x(iD)) {
            iD = f2Var.D(f2Var.f3198b, iD);
        }
        int iT = iD + 1;
        int iK = 0;
        while (iT < i5) {
            if (f2Var.u(i5, iT)) {
                if (f2Var.x(iT)) {
                    iK = 0;
                }
                iT++;
            } else {
                iK += f2Var.x(iT) ? 1 : f2Var.f3198b[(f2Var.r(iT) * 5) + 1] & 67108863;
                iT += f2Var.t(iT);
            }
        }
        while (true) {
            i4 = f2Var.f3216t;
            if (i4 >= iC) {
                break;
            }
            if (f2Var.u(iC, i4)) {
                int i6 = f2Var.f3216t;
                if (i6 < f2Var.f3217u && (f2Var.f3198b[(f2Var.r(i6) * 5) + 1] & 1073741824) != 0) {
                    cVar.c(f2Var.C(f2Var.f3216t));
                    iK = 0;
                }
                f2Var.O();
            } else {
                iK += f2Var.K();
            }
        }
        if (i4 != iC) {
            v.s.c("Check failed");
        }
        gVar.f1024a = iK;
    }
}
