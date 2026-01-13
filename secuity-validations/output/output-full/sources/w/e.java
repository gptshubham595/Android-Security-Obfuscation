package w;

import v.a2;
import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e f3586c = new e(0, 2, 1);

    @Override // w.i0
    public final void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var) {
        v.a aVar = (v.a) k0Var.b(0);
        Object objB = k0Var.b(1);
        if (objB instanceof a2) {
            a2 a2Var = (a2) objB;
            lVar.f1038e.b(a2Var);
            lVar.f1037d.a(a2Var);
        }
        if (f2Var.f3210n != 0) {
            v.s.c("Can only append a slot if not current inserting");
        }
        int i4 = f2Var.f3205i;
        int i5 = f2Var.f3206j;
        int iC = f2Var.c(aVar);
        int iG = f2Var.g(f2Var.f3198b, f2Var.r(iC + 1));
        f2Var.f3205i = iG;
        f2Var.f3206j = iG;
        f2Var.w(1, iC);
        if (i4 >= iG) {
            i4++;
            i5++;
        }
        f2Var.f3199c[iG] = objB;
        f2Var.f3205i = i4;
        f2Var.f3206j = i5;
    }
}
