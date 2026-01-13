package androidx.compose.ui.focus;

import androidx.compose.ui.focus.b;
import b1.c;
import d1.c1;
import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f226a;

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
            f226a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ j f227n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ j f228o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ o0.g f229p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f230q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ u3.l f231r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar, j jVar2, o0.g gVar, int i5, u3.l lVar) {
            super(1);
            this.f227n = jVar;
            this.f228o = jVar2;
            this.f229p = gVar;
            this.f230q = i5;
            this.f231r = lVar;
        }

        public final Boolean c(c.a aVar) {
            if (this.f227n != d1.k.k(this.f228o).getFocusOwner().l()) {
                return Boolean.TRUE;
            }
            boolean zR = p.r(this.f228o, this.f229p, this.f230q, this.f231r);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.a()) {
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

    private static final j b(j jVar) {
        if (jVar.D1() != n0.o.f3565n) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        j jVarB = l.b(jVar);
        if (jVarB != null) {
            return jVarB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(o0.g gVar, o0.g gVar2, o0.g gVar3, int i5) {
        if (d(gVar3, i5, gVar) || !d(gVar2, i5, gVar)) {
            return false;
        }
        if (!e(gVar3, i5, gVar)) {
            return true;
        }
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        return androidx.compose.ui.focus.b.l(i5, aVar.d()) || androidx.compose.ui.focus.b.l(i5, aVar.g()) || f(gVar2, i5, gVar) < g(gVar3, i5, gVar);
    }

    private static final boolean d(o0.g gVar, int i5, o0.g gVar2) {
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.d()) || androidx.compose.ui.focus.b.l(i5, aVar.g())) {
            return gVar.c() > gVar2.h() && gVar.h() < gVar2.c();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.h()) || androidx.compose.ui.focus.b.l(i5, aVar.a())) {
            return gVar.f() > gVar2.e() && gVar.e() < gVar2.f();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    private static final boolean e(o0.g gVar, int i5, o0.g gVar2) {
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.d())) {
            return gVar2.e() >= gVar.f();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.g())) {
            return gVar2.f() <= gVar.e();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.h())) {
            return gVar2.h() >= gVar.c();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.a())) {
            return gVar2.c() <= gVar.h();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float f(o0.g r2, int r3, o0.g r4) {
        /*
            androidx.compose.ui.focus.b$a r0 = androidx.compose.ui.focus.b.f174b
            int r1 = r0.d()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.e()
            float r2 = r2.f()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.e()
            float r3 = r4.f()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.h()
            float r2 = r2.c()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = androidx.compose.ui.focus.b.l(r3, r0)
            if (r3 == 0) goto L58
            float r2 = r2.h()
            float r3 = r4.c()
            goto L28
        L51:
            r2 = 0
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L57
            return r2
        L57:
            return r3
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.p.f(o0.g, int, o0.g):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float g(o0.g r2, int r3, o0.g r4) {
        /*
            androidx.compose.ui.focus.b$a r0 = androidx.compose.ui.focus.b.f174b
            int r1 = r0.d()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.e()
            float r2 = r2.e()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.f()
            float r3 = r4.f()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.h()
            float r2 = r2.h()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = androidx.compose.ui.focus.b.l(r3, r0)
            if (r3 == 0) goto L59
            float r2 = r2.c()
            float r3 = r4.c()
            goto L28
        L51:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L58
            return r2
        L58:
            return r3
        L59:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.p.g(o0.g, int, o0.g):float");
    }

    private static final o0.g h(o0.g gVar) {
        return new o0.g(gVar.f(), gVar.c(), gVar.f(), gVar.c());
    }

    private static final void i(d1.j jVar, x.c cVar) {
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
                                j jVar2 = (j) cVarH;
                                if (jVar2.c1() && !d1.k.j(jVar2).x()) {
                                    if (jVar2.B1().f()) {
                                        cVar.b(jVar2);
                                    } else {
                                        i(jVar2, cVar);
                                    }
                                }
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
    }

    private static final j j(x.c cVar, o0.g gVar, int i5) {
        o0.g gVarM;
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.d())) {
            gVarM = gVar.m((gVar.f() - gVar.e()) + 1, 0.0f);
        } else if (androidx.compose.ui.focus.b.l(i5, aVar.g())) {
            gVarM = gVar.m(-((gVar.f() - gVar.e()) + 1), 0.0f);
        } else if (androidx.compose.ui.focus.b.l(i5, aVar.h())) {
            gVarM = gVar.m(0.0f, (gVar.c() - gVar.h()) + 1);
        } else {
            if (!androidx.compose.ui.focus.b.l(i5, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarM = gVar.m(0.0f, -((gVar.c() - gVar.h()) + 1));
        }
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        j jVar = null;
        for (int i6 = 0; i6 < iK; i6++) {
            j jVar2 = (j) objArr[i6];
            if (l.g(jVar2)) {
                o0.g gVarD = l.d(jVar2);
                if (m(gVarD, gVarM, gVar, i5)) {
                    jVar = jVar2;
                    gVarM = gVarD;
                }
            }
        }
        return jVar;
    }

    public static final boolean k(j jVar, int i5, u3.l lVar) {
        o0.g gVarS;
        x.c cVar = new x.c(new j[16], 0);
        i(jVar, cVar);
        if (cVar.k() <= 1) {
            j jVar2 = (j) (cVar.k() == 0 ? null : cVar.f5856m[0]);
            if (jVar2 != null) {
                return ((Boolean) lVar.i(jVar2)).booleanValue();
            }
            return false;
        }
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.b())) {
            i5 = aVar.g();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.g()) || androidx.compose.ui.focus.b.l(i5, aVar.a())) {
            gVarS = s(l.d(jVar));
        } else {
            if (!androidx.compose.ui.focus.b.l(i5, aVar.d()) && !androidx.compose.ui.focus.b.l(i5, aVar.h())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            gVarS = h(l.d(jVar));
        }
        j jVarJ = j(cVar, gVarS, i5);
        if (jVarJ != null) {
            return ((Boolean) lVar.i(jVarJ)).booleanValue();
        }
        return false;
    }

    private static final boolean l(j jVar, o0.g gVar, int i5, u3.l lVar) {
        if (r(jVar, gVar, i5, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.a(jVar, i5, new b(d1.k.k(jVar).getFocusOwner().l(), jVar, gVar, i5, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(o0.g gVar, o0.g gVar2, o0.g gVar3, int i5) {
        if (!n(gVar, i5, gVar3)) {
            return false;
        }
        if (n(gVar2, i5, gVar3) && !c(gVar3, gVar, gVar2, i5)) {
            return !c(gVar3, gVar2, gVar, i5) && q(i5, gVar3, gVar) < q(i5, gVar3, gVar2);
        }
        return true;
    }

    private static final boolean n(o0.g gVar, int i5, o0.g gVar2) {
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.d())) {
            return (gVar2.f() > gVar.f() || gVar2.e() >= gVar.f()) && gVar2.e() > gVar.e();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.g())) {
            return (gVar2.e() < gVar.e() || gVar2.f() <= gVar.e()) && gVar2.f() < gVar.f();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.h())) {
            return (gVar2.c() > gVar.c() || gVar2.h() >= gVar.c()) && gVar2.h() > gVar.h();
        }
        if (androidx.compose.ui.focus.b.l(i5, aVar.a())) {
            return (gVar2.h() < gVar.h() || gVar2.c() <= gVar.h()) && gVar2.c() < gVar.c();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final float o(o0.g r2, int r3, o0.g r4) {
        /*
            androidx.compose.ui.focus.b$a r0 = androidx.compose.ui.focus.b.f174b
            int r1 = r0.d()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L16
            float r3 = r4.e()
            float r2 = r2.f()
        L14:
            float r3 = r3 - r2
            goto L51
        L16:
            int r1 = r0.g()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L2b
            float r2 = r2.e()
            float r3 = r4.f()
        L28:
            float r3 = r2 - r3
            goto L51
        L2b:
            int r1 = r0.h()
            boolean r1 = androidx.compose.ui.focus.b.l(r3, r1)
            if (r1 == 0) goto L3e
            float r3 = r4.h()
            float r2 = r2.c()
            goto L14
        L3e:
            int r0 = r0.a()
            boolean r3 = androidx.compose.ui.focus.b.l(r3, r0)
            if (r3 == 0) goto L58
            float r2 = r2.h()
            float r3 = r4.c()
            goto L28
        L51:
            r2 = 0
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L57
            return r2
        L57:
            return r3
        L58:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "This function should only be used for 2-D focus search"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.p.o(o0.g, int, o0.g):float");
    }

    private static final float p(o0.g gVar, int i5, o0.g gVar2) {
        float f5;
        float f6;
        float fH;
        float fC;
        float fH2;
        b.a aVar = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar.d()) || androidx.compose.ui.focus.b.l(i5, aVar.g())) {
            float fH3 = gVar2.h();
            float fC2 = gVar2.c() - gVar2.h();
            f5 = 2;
            f6 = fH3 + (fC2 / f5);
            fH = gVar.h();
            fC = gVar.c();
            fH2 = gVar.h();
        } else {
            if (!androidx.compose.ui.focus.b.l(i5, aVar.h()) && !androidx.compose.ui.focus.b.l(i5, aVar.a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float fE = gVar2.e();
            float f7 = gVar2.f() - gVar2.e();
            f5 = 2;
            f6 = fE + (f7 / f5);
            fH = gVar.e();
            fC = gVar.f();
            fH2 = gVar.e();
        }
        return f6 - (fH + ((fC - fH2) / f5));
    }

    private static final long q(int i5, o0.g gVar, o0.g gVar2) {
        long jO = (long) o(gVar2, i5, gVar);
        long jP = (long) p(gVar2, i5, gVar);
        return (13 * jO * jO) + (jP * jP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(j jVar, o0.g gVar, int i5, u3.l lVar) {
        j jVarJ;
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
                                j jVar2 = (j) cVarH;
                                if (jVar2.c1()) {
                                    cVar.b(jVar2);
                                }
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
        while (cVar.k() != 0 && (jVarJ = j(cVar, gVar, i5)) != null) {
            if (jVarJ.B1().f()) {
                return ((Boolean) lVar.i(jVarJ)).booleanValue();
            }
            if (l(jVarJ, gVar, i5, lVar)) {
                return true;
            }
            cVar.n(jVarJ);
        }
        return false;
    }

    private static final o0.g s(o0.g gVar) {
        return new o0.g(gVar.e(), gVar.h(), gVar.e(), gVar.h());
    }

    public static final Boolean t(j jVar, int i5, o0.g gVar, u3.l lVar) {
        n0.o oVarD1 = jVar.D1();
        int[] iArr = a.f226a;
        int i6 = iArr[oVarD1.ordinal()];
        if (i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                return Boolean.valueOf(k(jVar, i5, lVar));
            }
            if (i6 == 4) {
                return jVar.B1().f() ? (Boolean) lVar.i(jVar) : gVar == null ? Boolean.valueOf(k(jVar, i5, lVar)) : Boolean.valueOf(r(jVar, gVar, i5, lVar));
            }
            throw new i3.l();
        }
        j jVarF = l.f(jVar);
        if (jVarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i7 = iArr[jVarF.D1().ordinal()];
        if (i7 == 1) {
            Boolean boolT = t(jVarF, i5, gVar, lVar);
            if (!v3.n.a(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (gVar == null) {
                gVar = l.d(b(jVarF));
            }
            return Boolean.valueOf(l(jVar, gVar, i5, lVar));
        }
        if (i7 == 2 || i7 == 3) {
            if (gVar == null) {
                gVar = l.d(jVarF);
            }
            return Boolean.valueOf(l(jVar, gVar, i5, lVar));
        }
        if (i7 != 4) {
            throw new i3.l();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
