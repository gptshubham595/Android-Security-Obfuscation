package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [u3.l] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void a(c2 c2Var, u3.l lVar) {
        int iA = c1.a(262144);
        if (!c2Var.X().c1()) {
            a1.a.b("visitSubtreeIf called on an unattached node");
        }
        x.c cVar = new x.c(new k.c[16], 0);
        k.c cVarT0 = c2Var.X().T0();
        if (cVarT0 == null) {
            k.c(cVar, c2Var.X(), false);
        } else {
            cVar.b(cVarT0);
        }
        while (cVar.k() != 0) {
            k.c cVar2 = (k.c) cVar.p(cVar.k() - 1);
            if ((cVar2.S0() & iA) != 0) {
                for (k.c cVarT02 = cVar2; cVarT02 != null; cVarT02 = cVarT02.T0()) {
                    if ((cVarT02.X0() & iA) != 0) {
                        l lVarH = cVarT02;
                        ?? cVar3 = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof c2) {
                                c2 c2Var2 = (c2) lVarH;
                                b2 b2Var = (v3.n.a(c2Var.L(), c2Var2.L()) && i0.c.a(c2Var, c2Var2)) ? (b2) lVar.i(c2Var2) : b2.f1603m;
                                if (b2Var == b2.f1605o) {
                                    return;
                                }
                                if (b2Var == b2.f1604n) {
                                    break;
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar3 = cVar3;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar3 = cVar3;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar3 == 0) {
                                                cVar3 = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar3.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar3.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar3 = cVar3;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = k.h(cVar3);
                        }
                    }
                }
            }
            k.c(cVar, cVar2, false);
        }
    }
}
