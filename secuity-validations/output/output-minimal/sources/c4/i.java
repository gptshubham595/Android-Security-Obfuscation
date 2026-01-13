package c4;

import m3.e;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static final k1 a(g0 g0Var, m3.g gVar, i0 i0Var, u3.p pVar) {
        m3.g gVarJ = b0.j(g0Var, gVar);
        a2 s1Var = i0Var.c() ? new s1(gVarJ, pVar) : new a2(gVarJ, true);
        s1Var.O0(i0Var, s1Var, pVar);
        return s1Var;
    }

    public static /* synthetic */ k1 b(g0 g0Var, m3.g gVar, i0 i0Var, u3.p pVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            gVar = m3.h.f3540m;
        }
        if ((i5 & 2) != 0) {
            i0Var = i0.f1433m;
        }
        return g.a(g0Var, gVar, i0Var, pVar);
    }

    public static final Object c(m3.g gVar, u3.p pVar, m3.d dVar) {
        Object objP0;
        m3.g gVarD = dVar.d();
        m3.g gVarK = b0.k(gVarD, gVar);
        n1.g(gVarK);
        if (gVarK == gVarD) {
            h4.z zVar = new h4.z(gVarK, dVar);
            objP0 = i4.b.b(zVar, zVar, pVar);
        } else {
            e.b bVar = m3.e.f3537i;
            if (v3.n.a(gVarK.a(bVar), gVarD.a(bVar))) {
                h2 h2Var = new h2(gVarK, dVar);
                m3.g gVarD2 = h2Var.d();
                Object objI = h4.k0.i(gVarD2, null);
                try {
                    Object objB = i4.b.b(h2Var, h2Var, pVar);
                    h4.k0.f(gVarD2, objI);
                    objP0 = objB;
                } catch (Throwable th) {
                    h4.k0.f(gVarD2, objI);
                    throw th;
                }
            } else {
                p0 p0Var = new p0(gVarK, dVar);
                i4.a.c(pVar, p0Var, p0Var);
                objP0 = p0Var.P0();
            }
        }
        if (objP0 == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objP0;
    }
}
