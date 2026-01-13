package n0;

import d1.c1;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {
    public static final void a(k kVar) {
        int iA = c1.a(1024);
        if (!kVar.X().c1()) {
            a1.a.b("visitChildren called on an unattached node");
        }
        x.c cVar = new x.c(new k.c[16], 0);
        k.c cVarT0 = kVar.X().T0();
        if (cVarT0 == null) {
            d1.k.c(cVar, kVar.X(), false);
        } else {
            cVar.b(cVarT0);
        }
        while (cVar.k() != 0) {
            k.c cVarH = (k.c) cVar.p(cVar.k() - 1);
            if ((cVarH.S0() & iA) == 0) {
                d1.k.c(cVar, cVarH, false);
            } else {
                while (true) {
                    if (cVarH == null) {
                        break;
                    }
                    if ((cVarH.X0() & iA) != 0) {
                        x.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof androidx.compose.ui.focus.j) {
                                p.a((androidx.compose.ui.focus.j) cVarH);
                            } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i5 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            cVarH = cVarX1;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar2.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar2.b(cVarX1);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar2);
                        }
                    } else {
                        cVarH = cVarH.T0();
                    }
                }
            }
        }
    }
}
