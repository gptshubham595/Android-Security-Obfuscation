package androidx.compose.ui.focus;

import androidx.compose.ui.focus.b;
import b1.c;
import d1.c1;
import d1.g0;
import d1.y0;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f220a;

        static {
            int[] iArr = new int[n0.o.values().length];
            try {
                iArr[n0.o.f3565n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.o.f3564m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.o.f3566o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.o.f3567p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f220a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ j f221n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f222o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ j f223p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f224q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u3.l f225r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar, j jVar2, j jVar3, int i5, u3.l lVar) {
            super(1);
            this.f221n = jVar;
            this.f222o = jVar2;
            this.f223p = jVar3;
            this.f224q = i5;
            this.f225r = lVar;
        }

        public final Boolean c(c.a aVar) {
            if (this.f221n != d1.k.k(this.f222o).getFocusOwner().l()) {
                return Boolean.TRUE;
            }
            boolean zI = o.i(this.f222o, this.f223p, this.f224q, this.f225r);
            Boolean boolValueOf = Boolean.valueOf(zI);
            if (zI || !aVar.a()) {
                return boolValueOf;
            }
            return null;
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            e.b.a(obj);
            return c(null);
        }
    }

    private static final boolean b(j jVar, u3.l lVar) {
        n0.o oVarD1 = jVar.D1();
        int[] iArr = a.f220a;
        int i5 = iArr[oVarD1.ordinal()];
        if (i5 != 1) {
            if (i5 == 2 || i5 == 3) {
                return g(jVar, lVar);
            }
            if (i5 != 4) {
                throw new i3.l();
            }
            if (!g(jVar, lVar)) {
                if (!(jVar.B1().f() ? ((Boolean) lVar.i(jVar)).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        j jVarF = l.f(jVar);
        if (jVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i6 = iArr[jVarF.D1().ordinal()];
        if (i6 == 1) {
            return b(jVarF, lVar) || d(jVar, jVarF, androidx.compose.ui.focus.b.f174b.f(), lVar) || (jVarF.B1().f() && ((Boolean) lVar.i(jVarF)).booleanValue());
        }
        if (i6 == 2 || i6 == 3) {
            return d(jVar, jVarF, androidx.compose.ui.focus.b.f174b.f(), lVar);
        }
        if (i6 != 4) {
            throw new i3.l();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(j jVar, u3.l lVar) {
        int i5 = a.f220a[jVar.D1().ordinal()];
        if (i5 == 1) {
            j jVarF = l.f(jVar);
            if (jVarF != null) {
                return c(jVarF, lVar) || d(jVar, jVarF, androidx.compose.ui.focus.b.f174b.e(), lVar);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i5 == 2 || i5 == 3) {
            return h(jVar, lVar);
        }
        if (i5 == 4) {
            return jVar.B1().f() ? ((Boolean) lVar.i(jVar)).booleanValue() : h(jVar, lVar);
        }
        throw new i3.l();
    }

    private static final boolean d(j jVar, j jVar2, int i5, u3.l lVar) {
        if (i(jVar, jVar2, i5, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(jVar, i5, new b(d1.k.k(jVar).getFocusOwner().l(), jVar, jVar2, i5, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final boolean e(j jVar) {
        k.c cVar;
        y0 y0VarR0;
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ0 = jVar.X().Z0();
        g0 g0VarJ = d1.k.j(jVar);
        loop0: while (true) {
            cVar = null;
            if (g0VarJ == null) {
                break;
            }
            if ((g0VarJ.r0().k().S0() & iA) != 0) {
                while (cVarZ0 != null) {
                    if ((cVarZ0.X0() & iA) != 0) {
                        k.c cVarH = cVarZ0;
                        x.c cVar2 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                cVar = cVarH;
                                break loop0;
                            }
                            if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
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
                    }
                    cVarZ0 = cVarZ0.Z0();
                }
            }
            g0VarJ = g0VarJ.x0();
            cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
        }
        return cVar == null;
    }

    public static final boolean f(j jVar, int i5, u3.l lVar) {
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.e())) {
            return c(jVar, lVar);
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.f())) {
            return b(jVar, lVar);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean g(j jVar, u3.l lVar) {
        x.c cVar = new x.c(new j[16], 0);
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitChildren called on an unattached node");
        }
        x.c cVar2 = new x.c(new k.c[16], 0);
        k.c cVarT0 = jVar.X().T0();
        if (cVarT0 == null) {
            d1.k.c(cVar2, jVar.X(), false);
        } else {
            cVar2.b(cVarT0);
        }
        while (cVar2.k() != 0) {
            k.c cVarH = (k.c) cVar2.p(cVar2.k() - 1);
            if ((cVarH.S0() & iA) == 0) {
                d1.k.c(cVar2, cVarH, false);
            } else {
                while (true) {
                    if (cVarH == null) {
                        break;
                    }
                    if ((cVarH.X0() & iA) != 0) {
                        x.c cVar3 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                cVar.b((j) cVarH);
                            } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i5 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            cVarH = cVarX1;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar3.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar3.b(cVarX1);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar3);
                        }
                    } else {
                        cVarH = cVarH.T0();
                    }
                }
            }
        }
        cVar.v(n.f219a);
        int iK = cVar.k() - 1;
        Object[] objArr = cVar.f5856m;
        if (iK < objArr.length) {
            while (iK >= 0) {
                j jVar2 = (j) objArr[iK];
                if (l.g(jVar2) && b(jVar2, lVar)) {
                    return true;
                }
                iK--;
            }
        }
        return false;
    }

    private static final boolean h(j jVar, u3.l lVar) {
        x.c cVar = new x.c(new j[16], 0);
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitChildren called on an unattached node");
        }
        x.c cVar2 = new x.c(new k.c[16], 0);
        k.c cVarT0 = jVar.X().T0();
        if (cVarT0 == null) {
            d1.k.c(cVar2, jVar.X(), false);
        } else {
            cVar2.b(cVarT0);
        }
        while (cVar2.k() != 0) {
            k.c cVarH = (k.c) cVar2.p(cVar2.k() - 1);
            if ((cVarH.S0() & iA) == 0) {
                d1.k.c(cVar2, cVarH, false);
            } else {
                while (true) {
                    if (cVarH == null) {
                        break;
                    }
                    if ((cVarH.X0() & iA) != 0) {
                        x.c cVar3 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                cVar.b((j) cVarH);
                            } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i5 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            cVarH = cVarX1;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar3.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar3.b(cVarX1);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar3);
                        }
                    } else {
                        cVarH = cVarH.T0();
                    }
                }
            }
        }
        cVar.v(n.f219a);
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i6 = 0; i6 < iK; i6++) {
            j jVar2 = (j) objArr[i6];
            if (l.g(jVar2) && c(jVar2, lVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(j jVar, j jVar2, int i5, u3.l lVar) {
        if (jVar.D1() != n0.o.f3565n) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        x.c cVar = new x.c(new j[16], 0);
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitChildren called on an unattached node");
        }
        x.c cVar2 = new x.c(new k.c[16], 0);
        k.c cVarT0 = jVar.X().T0();
        if (cVarT0 == null) {
            d1.k.c(cVar2, jVar.X(), false);
        } else {
            cVar2.b(cVarT0);
        }
        while (cVar2.k() != 0) {
            k.c cVarH = (k.c) cVar2.p(cVar2.k() - 1);
            if ((cVarH.S0() & iA) == 0) {
                d1.k.c(cVar2, cVarH, false);
            } else {
                while (true) {
                    if (cVarH == null) {
                        break;
                    }
                    if ((cVarH.X0() & iA) != 0) {
                        x.c cVar3 = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                cVar.b((j) cVarH);
                            } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i6 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarH = cVarX1;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new x.c(new k.c[16], 0);
                                            }
                                            if (cVarH != null) {
                                                cVar3.b(cVarH);
                                                cVarH = null;
                                            }
                                            cVar3.b(cVarX1);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarH = d1.k.h(cVar3);
                        }
                    } else {
                        cVarH = cVarH.T0();
                    }
                }
            }
        }
        cVar.v(n.f219a);
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.e())) {
            y3.f fVarO = y3.g.o(0, cVar.k());
            int iD = fVarO.d();
            int iH = fVarO.h();
            if (iD <= iH) {
                boolean z4 = false;
                while (true) {
                    if (z4) {
                        j jVar3 = (j) cVar.f5856m[iD];
                        if (l.g(jVar3) && c(jVar3, lVar)) {
                            return true;
                        }
                    }
                    if (v3.n.a(cVar.f5856m[iD], jVar2)) {
                        z4 = true;
                    }
                    if (iD == iH) {
                        break;
                    }
                    iD++;
                }
            }
        } else {
            if (!androidx.compose.ui.focus.b.l(i5, aVar.f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            y3.f fVarO2 = y3.g.o(0, cVar.k());
            int iD2 = fVarO2.d();
            int iH2 = fVarO2.h();
            if (iD2 <= iH2) {
                boolean z5 = false;
                while (true) {
                    if (z5) {
                        j jVar4 = (j) cVar.f5856m[iH2];
                        if (l.g(jVar4) && b(jVar4, lVar)) {
                            return true;
                        }
                    }
                    if (v3.n.a(cVar.f5856m[iH2], jVar2)) {
                        z5 = true;
                    }
                    if (iH2 == iD2) {
                        break;
                    }
                    iH2--;
                }
            }
        }
        if (androidx.compose.ui.focus.b.l(i5, androidx.compose.ui.focus.b.f174b.e()) || !jVar.B1().f() || e(jVar)) {
            return false;
        }
        return ((Boolean) lVar.i(jVar)).booleanValue();
    }
}
