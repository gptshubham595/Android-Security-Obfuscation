package c1;

import d1.c1;
import d1.g0;
import d1.l;
import d1.y0;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface h extends j, d1.j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // c1.j
    default Object d(c cVar) {
        y0 y0VarR0;
        if (!X().c1()) {
            a1.a.a("ModifierLocal accessed from an unattached node");
        }
        int iA = c1.a(32);
        if (!X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ0 = X().Z0();
        g0 g0VarJ = d1.k.j(this);
        while (g0VarJ != null) {
            if ((g0VarJ.r0().k().S0() & iA) != 0) {
                while (cVarZ0 != null) {
                    if ((cVarZ0.X0() & iA) != 0) {
                        l lVarH = cVarZ0;
                        ?? cVar2 = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof h) {
                                h hVar = (h) lVarH;
                                if (hVar.w().a(cVar)) {
                                    return hVar.w().b(cVar);
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar2 = cVar2;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar2 = cVar2;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar2.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar2.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar2 = cVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = d1.k.h(cVar2);
                        }
                    }
                    cVarZ0 = cVarZ0.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        return cVar.a().a();
    }

    default g w() {
        return b.f1392a;
    }
}
