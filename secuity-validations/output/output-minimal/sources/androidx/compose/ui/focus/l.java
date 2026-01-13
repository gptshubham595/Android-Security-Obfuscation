package androidx.compose.ui.focus;

import androidx.compose.ui.focus.b;
import d1.a1;
import d1.c1;
import d1.g0;
import d1.y0;
import i0.k;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f213a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f214b;

        static {
            int[] iArr = new int[s.values().length];
            try {
                iArr[s.f6144m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s.f6145n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f213a = iArr;
            int[] iArr2 = new int[n0.o.values().length];
            try {
                iArr2[n0.o.f3564m.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n0.o.f3565n.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[n0.o.f3566o.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[n0.o.f3567p.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f214b = iArr2;
        }
    }

    public static final h a(j jVar, int i5, s sVar) {
        h hVarD;
        h hVar;
        h hVarB;
        f fVarB1 = jVar.B1();
        b.a aVar = b.f174b;
        if (b.l(i5, aVar.e())) {
            return fVarB1.j();
        }
        if (b.l(i5, aVar.f())) {
            return fVarB1.g();
        }
        if (b.l(i5, aVar.h())) {
            return fVarB1.i();
        }
        if (b.l(i5, aVar.a())) {
            return fVarB1.e();
        }
        if (b.l(i5, aVar.d())) {
            int i6 = a.f213a[sVar.ordinal()];
            if (i6 == 1) {
                hVarB = fVarB1.b();
            } else {
                if (i6 != 2) {
                    throw new i3.l();
                }
                hVarB = fVarB1.d();
            }
            hVar = hVarB != h.f201b.b() ? hVarB : null;
            return hVar == null ? fVarB1.a() : hVar;
        }
        if (b.l(i5, aVar.g())) {
            int i7 = a.f213a[sVar.ordinal()];
            if (i7 == 1) {
                hVarD = fVarB1.d();
            } else {
                if (i7 != 2) {
                    throw new i3.l();
                }
                hVarD = fVarB1.b();
            }
            hVar = hVarD != h.f201b.b() ? hVarD : null;
            return hVar == null ? fVarB1.c() : hVar;
        }
        if (!b.l(i5, aVar.b()) && !b.l(i5, aVar.c())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        n0.a aVar2 = new n0.a(i5, null);
        n0.j focusOwner = d1.k.k(jVar).getFocusOwner();
        j jVarL = focusOwner.l();
        if (b.l(i5, aVar.b())) {
            fVarB1.h().i(aVar2);
        } else {
            fVarB1.k().i(aVar2);
        }
        return aVar2.a() ? h.f201b.a() : jVarL != focusOwner.l() ? h.f201b.c() : h.f201b.b();
    }

    public static final j b(j jVar) {
        j jVarL = d1.k.k(jVar).getFocusOwner().l();
        if (jVarL == null || !jVarL.c1()) {
            return null;
        }
        return jVarL;
    }

    private static final j c(j jVar) {
        y0 y0VarR0;
        int iA = c1.a(1024);
        if (!jVar.X().c1()) {
            a1.a.b("visitAncestors called on an unattached node");
        }
        k.c cVarZ0 = jVar.X().Z0();
        g0 g0VarJ = d1.k.j(jVar);
        while (g0VarJ != null) {
            if ((g0VarJ.r0().k().S0() & iA) != 0) {
                while (cVarZ0 != null) {
                    if ((cVarZ0.X0() & iA) != 0) {
                        k.c cVarH = cVarZ0;
                        x.c cVar = null;
                        while (cVarH != null) {
                            if (cVarH instanceof j) {
                                j jVar2 = (j) cVarH;
                                if (jVar2.B1().f()) {
                                    return jVar2;
                                }
                            } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                int i5 = 0;
                                for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        if (i5 == 1) {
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
                                if (i5 == 1) {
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
        return null;
    }

    public static final o0.g d(j jVar) {
        o0.g gVarM;
        a1 a1VarU0 = jVar.U0();
        return (a1VarU0 == null || (gVarM = b1.j.d(a1VarU0).M(a1VarU0, false)) == null) ? o0.g.f3821e.a() : gVarM;
    }

    public static final Boolean e(j jVar, int i5, s sVar, o0.g gVar, u3.l lVar) {
        int iG;
        b.a aVar = b.f174b;
        if (b.l(i5, aVar.e()) || b.l(i5, aVar.f())) {
            return Boolean.valueOf(o.f(jVar, i5, lVar));
        }
        if (b.l(i5, aVar.d()) || b.l(i5, aVar.g()) || b.l(i5, aVar.h()) || b.l(i5, aVar.a())) {
            return p.t(jVar, i5, gVar, lVar);
        }
        if (!b.l(i5, aVar.b())) {
            if (b.l(i5, aVar.c())) {
                j jVarB = b(jVar);
                j jVarC = jVarB != null ? c(jVarB) : null;
                return Boolean.valueOf((jVarC == null || v3.n.a(jVarC, jVar)) ? false : ((Boolean) lVar.i(jVarC)).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) b.n(i5))).toString());
        }
        int i6 = a.f213a[sVar.ordinal()];
        if (i6 == 1) {
            iG = aVar.g();
        } else {
            if (i6 != 2) {
                throw new i3.l();
            }
            iG = aVar.d();
        }
        j jVarB2 = b(jVar);
        if (jVarB2 != null) {
            return p.t(jVarB2, iG, gVar, lVar);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0040, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.focus.j f(androidx.compose.ui.focus.j r10) {
        /*
            i0.k$c r0 = r10.X()
            boolean r0 = r0.c1()
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            r0 = 1024(0x400, float:1.435E-42)
            int r0 = d1.c1.a(r0)
            i0.k$c r2 = r10.X()
            boolean r2 = r2.c1()
            if (r2 != 0) goto L21
            java.lang.String r2 = "visitChildren called on an unattached node"
            a1.a.b(r2)
        L21:
            x.c r2 = new x.c
            r3 = 16
            i0.k$c[] r4 = new i0.k.c[r3]
            r5 = 0
            r2.<init>(r4, r5)
            i0.k$c r4 = r10.X()
            i0.k$c r4 = r4.T0()
            if (r4 != 0) goto L3d
            i0.k$c r10 = r10.X()
            d1.k.a(r2, r10, r5)
            goto L40
        L3d:
            r2.b(r4)
        L40:
            int r10 = r2.k()
            if (r10 == 0) goto Ldf
            int r10 = r2.k()
            r4 = 1
            int r10 = r10 - r4
            java.lang.Object r10 = r2.p(r10)
            i0.k$c r10 = (i0.k.c) r10
            int r6 = r10.S0()
            r6 = r6 & r0
            if (r6 != 0) goto L5d
            d1.k.a(r2, r10, r5)
            goto L40
        L5d:
            if (r10 == 0) goto L40
            int r6 = r10.X0()
            r6 = r6 & r0
            if (r6 == 0) goto Ld9
            r6 = r1
        L67:
            if (r10 == 0) goto L40
            boolean r7 = r10 instanceof androidx.compose.ui.focus.j
            if (r7 == 0) goto L98
            androidx.compose.ui.focus.j r10 = (androidx.compose.ui.focus.j) r10
            i0.k$c r7 = r10.X()
            boolean r7 = r7.c1()
            if (r7 == 0) goto Ld4
            n0.o r7 = r10.D1()
            int[] r8 = androidx.compose.ui.focus.l.a.f214b
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r4) goto L97
            r8 = 2
            if (r7 == r8) goto L97
            r8 = 3
            if (r7 == r8) goto L97
            r10 = 4
            if (r7 != r10) goto L91
            goto Ld4
        L91:
            i3.l r10 = new i3.l
            r10.<init>()
            throw r10
        L97:
            return r10
        L98:
            int r7 = r10.X0()
            r7 = r7 & r0
            if (r7 == 0) goto Ld4
            boolean r7 = r10 instanceof d1.l
            if (r7 == 0) goto Ld4
            r7 = r10
            d1.l r7 = (d1.l) r7
            i0.k$c r7 = r7.x1()
            r8 = r5
        Lab:
            if (r7 == 0) goto Ld1
            int r9 = r7.X0()
            r9 = r9 & r0
            if (r9 == 0) goto Lcc
            int r8 = r8 + 1
            if (r8 != r4) goto Lba
            r10 = r7
            goto Lcc
        Lba:
            if (r6 != 0) goto Lc3
            x.c r6 = new x.c
            i0.k$c[] r9 = new i0.k.c[r3]
            r6.<init>(r9, r5)
        Lc3:
            if (r10 == 0) goto Lc9
            r6.b(r10)
            r10 = r1
        Lc9:
            r6.b(r7)
        Lcc:
            i0.k$c r7 = r7.T0()
            goto Lab
        Ld1:
            if (r8 != r4) goto Ld4
            goto L67
        Ld4:
            i0.k$c r10 = d1.k.b(r6)
            goto L67
        Ld9:
            i0.k$c r10 = r10.T0()
            goto L5d
        Ldf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.l.f(androidx.compose.ui.focus.j):androidx.compose.ui.focus.j");
    }

    public static final boolean g(j jVar) {
        g0 g0VarE1;
        a1 a1VarU0;
        g0 g0VarE12;
        a1 a1VarU02 = jVar.U0();
        return (a1VarU02 == null || (g0VarE1 = a1VarU02.e1()) == null || !g0VarE1.v() || (a1VarU0 = jVar.U0()) == null || (g0VarE12 = a1VarU0.e1()) == null || !g0VarE12.w()) ? false : true;
    }
}
