package androidx.compose.ui.focus;

import androidx.compose.ui.focus.h;
import d1.c1;
import d1.f1;
import d1.g0;
import d1.y0;
import i0.k;
import i3.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f211a;

        static {
            int[] iArr = new int[n0.o.values().length];
            try {
                iArr[n0.o.f3564m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.o.f3566o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.o.f3565n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.o.f3567p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f211a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ j f212n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar) {
            super(0);
            this.f212n = jVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return x.f2830a;
        }

        public final void c() {
            this.f212n.B1();
        }
    }

    private static final boolean a(j jVar, boolean z4, boolean z5) {
        j jVarF = l.f(jVar);
        if (jVarF != null) {
            return b(jVarF, z4, z5);
        }
        return true;
    }

    public static final boolean b(j jVar, boolean z4, boolean z5) {
        int i5 = a.f211a[jVar.D1().ordinal()];
        if (i5 == 1) {
            d1.k.k(jVar).getFocusOwner().h(null);
            if (z5) {
                jVar.A1(n0.o.f3564m, n0.o.f3567p);
            }
            return true;
        }
        if (i5 == 2) {
            if (z4) {
                d1.k.k(jVar).getFocusOwner().h(null);
                if (z5) {
                    jVar.A1(n0.o.f3566o, n0.o.f3567p);
                }
            }
            return z4;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return true;
            }
            throw new i3.l();
        }
        if (!a(jVar, z4, z5)) {
            return false;
        }
        if (z5) {
            jVar.A1(n0.o.f3565n, n0.o.f3567p);
        }
        return true;
    }

    public static /* synthetic */ boolean c(j jVar, boolean z4, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        return b(jVar, z4, z5);
    }

    private static final boolean d(j jVar) {
        f1.a(jVar, new b(jVar));
        int i5 = a.f211a[jVar.D1().ordinal()];
        if (i5 != 1 && i5 != 2) {
            if (i5 != 3 && i5 != 4) {
                throw new i3.l();
            }
            d1.k.k(jVar).getFocusOwner().h(jVar);
        }
        return true;
    }

    public static final n0.b e(j jVar, int i5) {
        int i6 = a.f211a[jVar.D1().ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return n0.b.f3552n;
            }
            if (i6 == 3) {
                n0.b bVarE = e(l(jVar), i5);
                if (bVarE == n0.b.f3551m) {
                    bVarE = null;
                }
                return bVarE == null ? g(jVar, i5) : bVarE;
            }
            if (i6 != 4) {
                throw new i3.l();
            }
        }
        return n0.b.f3551m;
    }

    private static final n0.b f(j jVar, int i5) {
        if (!jVar.D) {
            jVar.D = true;
            try {
                f fVarB1 = jVar.B1();
                n0.a aVar = new n0.a(i5, null);
                n0.j focusOwner = d1.k.k(jVar).getFocusOwner();
                j jVarL = focusOwner.l();
                fVarB1.h().i(aVar);
                j jVarL2 = focusOwner.l();
                if (aVar.a()) {
                    h.a aVar2 = h.f201b;
                    h hVarA = aVar2.a();
                    if (hVarA == aVar2.a()) {
                        return n0.b.f3552n;
                    }
                    if (hVarA == aVar2.c()) {
                        return n0.b.f3553o;
                    }
                    return h.f(hVarA, 0, 1, null) ? n0.b.f3553o : n0.b.f3554p;
                }
                if (jVarL != jVarL2 && jVarL2 != null) {
                    h.a aVar3 = h.f201b;
                    h hVarC = aVar3.c();
                    if (hVarC == aVar3.a()) {
                        return n0.b.f3552n;
                    }
                    if (hVarC == aVar3.c()) {
                        return n0.b.f3553o;
                    }
                    return h.f(hVarC, 0, 1, null) ? n0.b.f3553o : n0.b.f3554p;
                }
            } finally {
                jVar.D = false;
            }
        }
        return n0.b.f3551m;
    }

    private static final n0.b g(j jVar, int i5) {
        if (!jVar.C) {
            jVar.C = true;
            try {
                f fVarB1 = jVar.B1();
                n0.a aVar = new n0.a(i5, null);
                n0.j focusOwner = d1.k.k(jVar).getFocusOwner();
                j jVarL = focusOwner.l();
                fVarB1.k().i(aVar);
                j jVarL2 = focusOwner.l();
                if (aVar.a()) {
                    h.a aVar2 = h.f201b;
                    h hVarA = aVar2.a();
                    if (hVarA == aVar2.a()) {
                        return n0.b.f3552n;
                    }
                    if (hVarA == aVar2.c()) {
                        return n0.b.f3553o;
                    }
                    return h.f(hVarA, 0, 1, null) ? n0.b.f3553o : n0.b.f3554p;
                }
                if (jVarL != jVarL2 && jVarL2 != null) {
                    h.a aVar3 = h.f201b;
                    h hVarC = aVar3.c();
                    if (hVarC == aVar3.a()) {
                        return n0.b.f3552n;
                    }
                    if (hVarC == aVar3.c()) {
                        return n0.b.f3553o;
                    }
                    return h.f(hVarC, 0, 1, null) ? n0.b.f3553o : n0.b.f3554p;
                }
            } finally {
                jVar.C = false;
            }
        }
        return n0.b.f3551m;
    }

    public static final n0.b h(j jVar, int i5) {
        k.c cVarH;
        y0 y0VarR0;
        int i6 = a.f211a[jVar.D1().ordinal()];
        if (i6 == 1 || i6 == 2) {
            return n0.b.f3551m;
        }
        if (i6 == 3) {
            return e(l(jVar), i5);
        }
        if (i6 != 4) {
            throw new i3.l();
        }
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
                                int i7 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i7++;
                                        if (i7 == 1) {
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
                                if (i7 == 1) {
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
        if (jVar2 == null) {
            return n0.b.f3551m;
        }
        int i8 = a.f211a[jVar2.D1().ordinal()];
        if (i8 == 1) {
            return f(jVar2, i5);
        }
        if (i8 == 2) {
            return n0.b.f3552n;
        }
        if (i8 == 3) {
            return h(jVar2, i5);
        }
        if (i8 != 4) {
            throw new i3.l();
        }
        n0.b bVarH = h(jVar2, i5);
        n0.b bVar = bVarH != n0.b.f3551m ? bVarH : null;
        return bVar == null ? f(jVar2, i5) : bVar;
    }

    public static final boolean i(j jVar) {
        x.c cVar;
        int i5;
        y0 y0VarR0;
        y0 y0VarR02;
        n0.j focusOwner = d1.k.k(jVar).getFocusOwner();
        j jVarL = focusOwner.l();
        n0.o oVarD1 = jVar.D1();
        int i6 = 1;
        if (jVarL == jVar) {
            jVar.A1(oVarD1, oVarD1);
            return true;
        }
        x.c cVar2 = null;
        int i7 = 0;
        if (jVarL == null && !k(jVar, null, null, 3, null)) {
            return false;
        }
        int i8 = 1024;
        int i9 = 16;
        if (jVarL != null) {
            cVar = new x.c(new j[16], 0);
            int iA = c1.a(1024);
            if (!jVarL.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarZ0 = jVarL.X().Z0();
            g0 g0VarJ = d1.k.j(jVarL);
            while (g0VarJ != null) {
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarZ0 != null) {
                        if ((cVarZ0.X0() & iA) != 0) {
                            x.c cVar3 = cVar2;
                            k.c cVarH = cVarZ0;
                            while (cVarH != null) {
                                int i10 = i8;
                                if (cVarH instanceof j) {
                                    cVar.b((j) cVarH);
                                } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                    k.c cVarX1 = ((d1.l) cVarH).x1();
                                    int i11 = 0;
                                    while (cVarX1 != null) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i11++;
                                            if (i11 == i6) {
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
                                        cVarX1 = cVarX1.T0();
                                        i6 = 1;
                                    }
                                    if (i11 == i6) {
                                        i8 = i10;
                                    }
                                }
                                cVarH = d1.k.h(cVar3);
                                i8 = i10;
                                i6 = 1;
                            }
                        }
                        cVarZ0 = cVarZ0.Z0();
                        i8 = i8;
                        i6 = 1;
                        cVar2 = null;
                    }
                }
                int i12 = i8;
                g0VarJ = g0VarJ.x0();
                cVarZ0 = (g0VarJ == null || (y0VarR02 = g0VarJ.r0()) == null) ? null : y0VarR02.o();
                i8 = i12;
                i6 = 1;
                cVar2 = null;
            }
        } else {
            cVar = null;
        }
        int i13 = i8;
        x.c cVar4 = new x.c(new j[16], 0);
        int iA2 = c1.a(i13);
        if (!jVar.X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ02 = jVar.X().Z0();
        g0 g0VarJ2 = d1.k.j(jVar);
        int i14 = 1;
        while (g0VarJ2 != null) {
            if ((g0VarJ2.r0().k().S0() & iA2) != 0) {
                while (cVarZ02 != null) {
                    if ((cVarZ02.X0() & iA2) != 0) {
                        k.c cVarH2 = cVarZ02;
                        x.c cVar5 = null;
                        while (cVarH2 != null) {
                            if (cVarH2 instanceof j) {
                                j jVar2 = (j) cVarH2;
                                Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.n(jVar2)) : null;
                                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                    cVar4.b(jVar2);
                                }
                                if (jVar2 == jVarL) {
                                    i14 = i7;
                                }
                            } else {
                                if ((cVarH2.X0() & iA2) != 0 && (cVarH2 instanceof d1.l)) {
                                    k.c cVarX12 = ((d1.l) cVarH2).x1();
                                    int i15 = i7;
                                    while (cVarX12 != null) {
                                        if ((cVarX12.X0() & iA2) != 0) {
                                            i15++;
                                            if (i15 == 1) {
                                                cVarH2 = cVarX12;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new x.c(new k.c[i9], 0);
                                                }
                                                if (cVarH2 != null) {
                                                    cVar5.b(cVarH2);
                                                    cVarH2 = null;
                                                }
                                                cVar5.b(cVarX12);
                                            }
                                        }
                                        cVarX12 = cVarX12.T0();
                                        i9 = 16;
                                    }
                                    if (i15 == 1) {
                                    }
                                }
                                i7 = 0;
                                i9 = 16;
                            }
                            cVarH2 = d1.k.h(cVar5);
                            i7 = 0;
                            i9 = 16;
                        }
                    }
                    cVarZ02 = cVarZ02.Z0();
                    i7 = 0;
                    i9 = 16;
                }
            }
            g0VarJ2 = g0VarJ2.x0();
            cVarZ02 = (g0VarJ2 == null || (y0VarR0 = g0VarJ2.r0()) == null) ? null : y0VarR0.o();
            i7 = 0;
            i9 = 16;
        }
        if (i14 == 0 || jVarL == null) {
            i5 = 1;
        } else {
            i5 = 1;
            if (!c(jVarL, false, true, 1, null)) {
                return false;
            }
        }
        d(jVar);
        if (cVar != null) {
            int iK = cVar.k() - i5;
            Object[] objArr = cVar.f5856m;
            if (iK < objArr.length) {
                while (iK >= 0) {
                    j jVar3 = (j) objArr[iK];
                    if (focusOwner.l() != jVar) {
                        return false;
                    }
                    jVar3.A1(n0.o.f3565n, n0.o.f3567p);
                    iK--;
                }
            }
        }
        int iK2 = cVar4.k() - 1;
        Object[] objArr2 = cVar4.f5856m;
        if (iK2 < objArr2.length) {
            while (iK2 >= 0) {
                j jVar4 = (j) objArr2[iK2];
                if (focusOwner.l() != jVar) {
                    return false;
                }
                jVar4.A1(jVar4 == jVarL ? n0.o.f3564m : n0.o.f3567p, n0.o.f3565n);
                iK2--;
            }
        }
        if (focusOwner.l() != jVar) {
            return false;
        }
        jVar.A1(oVarD1, n0.o.f3564m);
        if (focusOwner.l() != jVar) {
            return false;
        }
        if (!i0.g.f2731d || d1.k.j(jVar).Z() != null) {
            return true;
        }
        j(jVar, androidx.compose.ui.focus.b.i(androidx.compose.ui.focus.b.f174b.e()), null);
        return true;
    }

    private static final boolean j(j jVar, androidx.compose.ui.focus.b bVar, o0.g gVar) {
        return d1.k.k(jVar).getFocusOwner().b(bVar, gVar);
    }

    static /* synthetic */ boolean k(j jVar, androidx.compose.ui.focus.b bVar, o0.g gVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bVar = null;
        }
        if ((i5 & 2) != 0) {
            gVar = null;
        }
        return j(jVar, bVar, gVar);
    }

    private static final j l(j jVar) {
        j jVarF = l.f(jVar);
        if (jVarF != null) {
            return jVarF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
