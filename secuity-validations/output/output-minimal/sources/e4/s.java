package e4;

import c4.b0;
import c4.g0;
import c4.i0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s {
    public static final v a(g0 g0Var, m3.g gVar, int i5, a aVar, i0 i0Var, u3.l lVar, u3.p pVar) {
        t tVar = new t(b0.j(g0Var, gVar), j.b(i5, aVar, null, 4, null));
        if (lVar != null) {
            tVar.f(lVar);
        }
        tVar.O0(i0Var, tVar, pVar);
        return tVar;
    }

    public static /* synthetic */ v b(g0 g0Var, m3.g gVar, int i5, a aVar, i0 i0Var, u3.l lVar, u3.p pVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            gVar = m3.h.f3540m;
        }
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            aVar = a.f1940m;
        }
        if ((i6 & 8) != 0) {
            i0Var = i0.f1433m;
        }
        if ((i6 & 16) != 0) {
            lVar = null;
        }
        u3.l lVar2 = lVar;
        return a(g0Var, gVar, i5, aVar, i0Var, lVar2, pVar);
    }
}
