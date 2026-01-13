package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    private static final i.i0 f1621a = i.q0.b();

    public static final void a(k.c cVar) {
        if (!cVar.c1()) {
            a1.a.b("autoInvalidateInsertedNode called on unattached node");
        }
        b(cVar, -1, 1);
    }

    public static final void b(k.c cVar, int i5, int i6) {
        if (!(cVar instanceof l)) {
            c(cVar, i5 & cVar.X0(), i6);
            return;
        }
        l lVar = (l) cVar;
        c(cVar, lVar.y1() & i5, i6);
        int i7 = (~lVar.y1()) & i5;
        for (k.c cVarX1 = lVar.x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            b(cVarX1, i7, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(k.c cVar, int i5, int i6) {
        if (i6 != 0 || cVar.a1()) {
            if ((c1.a(2) & i5) != 0 && (cVar instanceof b0)) {
                e0.b((b0) cVar);
                if (i6 == 2) {
                    k.i(cVar, c1.a(2)).C2();
                }
            }
            if ((c1.a(128) & i5) != 0 && (cVar instanceof a0) && i6 != 2) {
                k.j(cVar).N0();
            }
            if ((c1.a(256) & i5) != 0 && (cVar instanceof t)) {
                if (i6 == 1) {
                    g0 g0VarJ = k.j(cVar);
                    g0VarJ.D1(g0VarJ.U() + 1);
                } else if (i6 == 2) {
                    k.j(cVar).D1(r1.U() - 1);
                }
                if (i6 != 2) {
                    k.j(cVar).P0();
                }
            }
            if ((c1.a(4) & i5) != 0 && (cVar instanceof r)) {
                s.a((r) cVar);
            }
            if ((c1.a(8) & i5) != 0 && (cVar instanceof u1)) {
                k.j(cVar).M1(true);
            }
            if ((c1.a(64) & i5) != 0 && (cVar instanceof n1)) {
                o1.a((n1) cVar);
            }
            if ((c1.a(2048) & i5) != 0 && (cVar instanceof n0.k)) {
                n0.k kVar = (n0.k) cVar;
                if (j(kVar)) {
                    n0.l.a(kVar);
                }
            }
            if ((i5 & c1.a(4096)) == 0 || !(cVar instanceof n0.d)) {
                return;
            }
            n0.e.a((n0.d) cVar);
        }
    }

    public static final void d(k.c cVar) {
        if (!cVar.c1()) {
            a1.a.b("autoInvalidateRemovedNode called on unattached node");
        }
        b(cVar, -1, 2);
    }

    public static final void e(k.c cVar) {
        if (!cVar.c1()) {
            a1.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        b(cVar, -1, 0);
    }

    public static final int f(k.b bVar) {
        int iA = c1.a(1);
        if (bVar instanceof k1.p) {
            iA |= c1.a(8);
        }
        if (bVar instanceof c1.d) {
            iA |= c1.a(32);
        }
        return bVar instanceof h1.a ? c1.a(524288) | iA : iA;
    }

    public static final int g(k.c cVar) {
        if (cVar.X0() != 0) {
            return cVar.X0();
        }
        i.i0 i0Var = f1621a;
        Object objB = i0.c.b(cVar);
        int iB = i0Var.b(objB);
        if (iB >= 0) {
            return i0Var.f2626c[iB];
        }
        int iA = c1.a(1);
        if (cVar instanceof b0) {
            iA |= c1.a(2);
        }
        if (cVar instanceof r) {
            iA |= c1.a(4);
        }
        if (cVar instanceof u1) {
            iA |= c1.a(8);
        }
        if (cVar instanceof q1) {
            iA |= c1.a(16);
        }
        if (cVar instanceof c1.h) {
            iA |= c1.a(32);
        }
        if (cVar instanceof n1) {
            iA |= c1.a(64);
        }
        if (cVar instanceof a0) {
            iA |= c1.a(128);
        }
        if (cVar instanceof t) {
            iA |= c1.a(256);
        }
        if (cVar instanceof androidx.compose.ui.focus.j) {
            iA |= c1.a(1024);
        }
        if (cVar instanceof n0.k) {
            iA |= c1.a(2048);
        }
        if (cVar instanceof n0.d) {
            iA |= c1.a(4096);
        }
        if (cVar instanceof w0.e) {
            iA |= c1.a(8192);
        }
        if (cVar instanceof z0.a) {
            iA |= c1.a(16384);
        }
        if (cVar instanceof h) {
            iA |= c1.a(32768);
        }
        if (cVar instanceof c2) {
            iA |= c1.a(262144);
        }
        if (cVar instanceof h1.a) {
            iA |= c1.a(524288);
        }
        i0Var.u(objB, iA);
        return iA;
    }

    public static final int h(k.c cVar) {
        if (!(cVar instanceof l)) {
            return g(cVar);
        }
        l lVar = (l) cVar;
        int iY1 = lVar.y1();
        for (k.c cVarX1 = lVar.x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
            iY1 |= h(cVarX1);
        }
        return iY1;
    }

    public static final boolean i(int i5) {
        return (i5 & c1.a(128)) != 0;
    }

    private static final boolean j(n0.k kVar) {
        e eVar = e.f1622a;
        eVar.m();
        kVar.i0(eVar);
        return eVar.l();
    }
}
