package w;

import v.a2;
import v.f2;
import v.r1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final d0 f3585c = new d0(1, 0, 2);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        int iA = k0Var.a(0);
        int i4 = f2Var.f3218v;
        int iM = f2Var.M(f2Var.f3198b, f2Var.r(i4));
        int iG = f2Var.g(f2Var.f3198b, f2Var.r(i4 + 1));
        for (int iMax = Math.max(iM, iG - iA); iMax < iG; iMax++) {
            Object obj = f2Var.f3199c[f2Var.h(iMax)];
            if (obj instanceof a2) {
                lVar.d((a2) obj);
            } else if (obj instanceof r1) {
                ((r1) obj).d();
            }
        }
        if (iA <= 0) {
            v.s.c("Check failed");
        }
        int i5 = f2Var.f3218v;
        int iM2 = f2Var.M(f2Var.f3198b, f2Var.r(i5));
        int iG2 = f2Var.g(f2Var.f3198b, f2Var.r(i5 + 1)) - iA;
        if (iG2 < iM2) {
            v.s.c("Check failed");
        }
        f2Var.I(iG2, iA, i5);
        int i6 = f2Var.f3205i;
        if (i6 >= iM2) {
            f2Var.f3205i = i6 - iA;
        }
    }
}
