package androidx.compose.ui.focus;

import d1.c1;
import d1.g0;
import d1.y0;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    public static final Object a(j jVar, int i5, u3.l lVar) {
        k.c cVarH;
        y0 y0VarR0;
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ0 = jVar.X().Z0();
        g0 g0VarJ = d1.k.j(jVar);
        loop0: while (true) {
            if (g0VarJ == null) {
                cVarH = null;
                break;
            }
            if ((g0VarJ.r0().k().S0() & iA) != 0) {
                while (cVarZ0 != null) {
                    if ((cVarZ0.X0() & iA) != 0) {
                        cVarH = cVarZ0;
                        x.c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                break loop0;
                            }
                            if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i6 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarH = cVarX1;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar.b(cVarX1);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar);
                        }
                    }
                    cVarZ0 = cVarZ0.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        j jVar2 = (j) cVarH;
        if (jVar2 != null) {
            jVar2.C1();
            jVar.C1();
            if (v3.n.a(null, null)) {
                return null;
            }
        }
        jVar.C1();
        return null;
    }
}
