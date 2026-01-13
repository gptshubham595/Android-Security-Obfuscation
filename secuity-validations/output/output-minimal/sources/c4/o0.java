package c4;

import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o0 {
    public static final Object a(long j5, m3.d dVar) {
        if (j5 <= 0) {
            return i3.x.f2830a;
        }
        l lVar = new l(n3.b.c(dVar), 1);
        lVar.B();
        if (j5 < Long.MAX_VALUE) {
            b(lVar.d()).i(j5, lVar);
        }
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    public static final n0 b(m3.g gVar) {
        g.b bVarA = gVar.a(m3.e.f3537i);
        n0 n0Var = bVarA instanceof n0 ? (n0) bVarA : null;
        return n0Var == null ? m0.a() : n0Var;
    }
}
