package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f563a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f565c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f566d;

    /* renamed from: i, reason: collision with root package name */
    public w1.a f571i;

    /* renamed from: b, reason: collision with root package name */
    public final m f564b = new m(0);

    /* renamed from: e, reason: collision with root package name */
    public final d1 f567e = new d1(1);

    /* renamed from: f, reason: collision with root package name */
    public final x.e f568f = new x.e(new k0[16]);

    /* renamed from: g, reason: collision with root package name */
    public final long f569g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final x.e f570h = new x.e(new x0[16]);

    public y0(k0 k0Var) {
        this.f563a = k0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(b1.k0 r5, w1.a r6) throws java.lang.Throwable {
        /*
            b1.k0 r0 = r5.f411j
            b1.n0 r1 = r5.G
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L18
            b1.w0 r0 = r1.f470q
            p3.g.b(r0)
            long r3 = r6.f3628a
            boolean r6 = r0.W(r3)
            goto L2f
        L18:
            r6 = r2
            goto L2f
        L1a:
            b1.w0 r6 = r1.f470q
            if (r6 == 0) goto L21
            w1.a r1 = r6.f550p
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L18
            if (r0 == 0) goto L18
            p3.g.b(r6)
            long r0 = r1.f3628a
            boolean r6 = r6.W(r0)
        L2f:
            b1.k0 r0 = r5.r()
            if (r6 == 0) goto L57
            if (r0 == 0) goto L57
            b1.k0 r1 = r0.f411j
            r3 = 3
            if (r1 != 0) goto L40
            b1.k0.S(r0, r2, r3)
            return r6
        L40:
            b1.g0 r1 = r5.q()
            b1.g0 r4 = b1.g0.f372d
            if (r1 != r4) goto L4c
            b1.k0.Q(r0, r2, r3)
            return r6
        L4c:
            b1.g0 r5 = r5.q()
            b1.g0 r1 = b1.g0.f373e
            if (r5 != r1) goto L57
            r0.P(r2)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.y0.b(b1.k0, w1.a):boolean");
    }

    public static boolean c(k0 k0Var, w1.a aVar) throws Throwable {
        boolean zM;
        if (aVar != null) {
            if (k0Var.C == g0.f374f) {
                k0Var.e();
            }
            zM = k0Var.G.f469p.Y(aVar.f3628a);
        } else {
            zM = k0.M(k0Var);
        }
        k0 k0VarR = k0Var.r();
        if (zM && k0VarR != null) {
            if (k0Var.p() == g0.f372d) {
                k0.S(k0VarR, false, 3);
                return zM;
            }
            if (k0Var.p() == g0.f373e) {
                k0VarR.R(false);
            }
        }
        return zM;
    }

    public static boolean f(k0 k0Var) {
        w0 w0Var;
        l0 l0Var;
        if (k0Var.G.f458e) {
            return (k0Var.q() == g0.f374f && ((w0Var = k0Var.G.f470q) == null || (l0Var = w0Var.f554t) == null || !l0Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean g(k0 k0Var) {
        if (!k0Var.o()) {
            return false;
        }
        do {
            if (k0Var.p() == g0.f374f && !k0Var.G.f469p.f323w.e()) {
                k0 k0VarR = k0Var.r();
                if ((k0VarR != null ? k0VarR.G.f457d : null) != e0.f342d) {
                    return false;
                }
            }
            k0Var = k0Var.r();
            if (k0Var == null) {
                return false;
            }
        } while (!k0Var.G());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r8) {
        /*
            r7 = this;
            r0 = 1
            b1.d1 r1 = r7.f567e
            if (r8 == 0) goto L17
            java.lang.Object r8 = r1.f334e
            x.e r8 = (x.e) r8
            b1.k0 r2 = r7.f563a
            int r3 = r2.N
            if (r3 <= 0) goto L17
            r8.g()
            r8.b(r2)
            r2.M = r0
        L17:
            java.lang.Object r8 = r1.f334e
            x.e r8 = (x.e) r8
            int r2 = r8.f3743f
            if (r2 == 0) goto L62
            b1.o1 r3 = b1.o1.f481b
            java.lang.Object[] r4 = r8.f3741d
            r5 = 0
            e3.l.X(r4, r3, r5, r2)
            int r2 = r8.f3743f
            java.lang.Object r3 = r1.f335f
            b1.k0[] r3 = (b1.k0[]) r3
            if (r3 == 0) goto L32
            int r4 = r3.length
            if (r4 >= r2) goto L3a
        L32:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r2)
            b1.k0[] r3 = new b1.k0[r3]
        L3a:
            r4 = 0
            r1.f335f = r4
        L3d:
            if (r5 >= r2) goto L48
            java.lang.Object[] r6 = r8.f3741d
            r6 = r6[r5]
            r3[r5] = r6
            int r5 = r5 + 1
            goto L3d
        L48:
            r8.g()
            int r2 = r2 - r0
        L4c:
            r8 = -1
            if (r8 >= r2) goto L60
            r8 = r3[r2]
            p3.g.b(r8)
            boolean r0 = r8.M
            if (r0 == 0) goto L5b
            b1.d1.k(r8)
        L5b:
            r3[r2] = r4
            int r2 = r2 + (-1)
            goto L4c
        L60:
            r1.f335f = r3
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.y0.a(boolean):void");
    }

    public final void d(k0 k0Var, boolean z4) {
        if (!this.f565c) {
            y0.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z4 ? k0Var.G.f458e : k0Var.o()) {
            y0.a.a("node not yet measured");
        }
        e(k0Var, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(b1.k0 r11, boolean r12) {
        /*
            r10 = this;
            x.e r0 = r11.v()
            java.lang.Object[] r1 = r0.f3741d
            int r0 = r0.f3743f
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r0) goto La5
            r4 = r1[r3]
            b1.k0 r4 = (b1.k0) r4
            b1.g0 r5 = b1.g0.f372d
            r6 = 1
            if (r12 != 0) goto L28
            b1.g0 r7 = r4.p()
            if (r7 == r5) goto L40
            b1.n0 r7 = r4.G
            b1.a1 r7 = r7.f469p
            b1.l0 r7 = r7.f323w
            boolean r7 = r7.e()
            if (r7 == 0) goto L28
            goto L40
        L28:
            if (r12 == 0) goto La1
            b1.g0 r7 = r4.q()
            if (r7 == r5) goto L40
            b1.n0 r5 = r4.G
            b1.w0 r5 = r5.f470q
            if (r5 == 0) goto La1
            b1.l0 r5 = r5.f554t
            if (r5 == 0) goto La1
            boolean r5 = r5.e()
            if (r5 != r6) goto La1
        L40:
            boolean r5 = b1.l.m(r4)
            b1.n0 r7 = r4.G
            if (r5 == 0) goto L85
            if (r12 != 0) goto L85
            boolean r5 = r7.f458e
            if (r5 == 0) goto L82
            b1.m r5 = r10.f564b
            r5.getClass()
            b1.k0 r8 = r4.f411j
            if (r8 != 0) goto L59
            r8 = r6
            goto L5a
        L59:
            r8 = r2
        L5a:
            java.lang.Object r9 = r5.f449a
            a1.d r9 = (a1.d) r9
            java.lang.Object r9 = r9.f37e
            b1.a2 r9 = (b1.a2) r9
            boolean r9 = r9.contains(r4)
            if (r9 != 0) goto L79
            java.lang.Object r5 = r5.f450b
            a1.d r5 = (a1.d) r5
            java.lang.Object r5 = r5.f37e
            b1.a2 r5 = (b1.a2) r5
            boolean r5 = r5.contains(r4)
            if (r5 == 0) goto L77
            goto L79
        L77:
            r5 = r2
            goto L7a
        L79:
            r5 = r6
        L7a:
            if (r8 != 0) goto L82
            if (r5 == 0) goto L82
            r10.j(r4, r6, r2)
            goto L85
        L82:
            r10.d(r4, r6)
        L85:
            if (r12 == 0) goto L8a
            boolean r5 = r7.f458e
            goto L8e
        L8a:
            boolean r5 = r4.o()
        L8e:
            if (r5 == 0) goto L93
            r10.j(r4, r12, r2)
        L93:
            if (r12 == 0) goto L98
            boolean r5 = r7.f458e
            goto L9c
        L98:
            boolean r5 = r4.o()
        L9c:
            if (r5 != 0) goto La1
            r10.e(r4, r12)
        La1:
            int r3 = r3 + 1
            goto La
        La5:
            if (r12 == 0) goto Lac
            b1.n0 r0 = r11.G
            boolean r0 = r0.f458e
            goto Lb0
        Lac:
            boolean r0 = r11.o()
        Lb0:
            if (r0 == 0) goto Lb5
            r10.j(r11, r12, r2)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.y0.e(b1.k0, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [h0.l] */
    public final boolean h(o3.a aVar) {
        boolean z4;
        h0.l lVar;
        h0.l lVarE;
        boolean z5;
        k0 k0Var;
        boolean z6;
        m mVar = this.f564b;
        k0 k0Var2 = this.f563a;
        if (!k0Var2.F()) {
            y0.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!k0Var2.G()) {
            y0.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f565c) {
            y0.a.a("performMeasureAndLayout called during measure layout");
        }
        int i4 = 0;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        if (this.f571i != null) {
            this.f565c = true;
            this.f566d = true;
            try {
                boolean zS = mVar.s();
                a1.d dVar = (a1.d) mVar.f449a;
                if (zS) {
                    z4 = false;
                    while (true) {
                        a1.d dVar2 = (a1.d) mVar.f451c;
                        a1.d dVar3 = (a1.d) mVar.f450b;
                        if (!((a2) dVar.f37e).isEmpty()) {
                            k0Var = (k0) ((a2) dVar.f37e).first();
                            dVar.k(k0Var);
                            z6 = k0Var.f411j != null;
                            z5 = false;
                        } else if (!((a2) dVar3.f37e).isEmpty()) {
                            k0Var = (k0) ((a2) dVar3.f37e).first();
                            dVar3.k(k0Var);
                            z6 = k0Var.f411j != null;
                            z5 = true;
                        } else {
                            if (((a2) dVar2.f37e).isEmpty()) {
                                break;
                            }
                            k0 k0Var3 = (k0) ((a2) dVar2.f37e).first();
                            dVar2.k(k0Var3);
                            z5 = true;
                            k0Var = k0Var3;
                            z6 = false;
                        }
                        boolean zJ = j(k0Var, z6, z5);
                        if (!z5) {
                            if (k0Var.G.f459f) {
                                mVar.k(k0Var, u.f528e);
                            }
                            if (k0Var.n()) {
                                mVar.k(k0Var, u.f530g);
                            }
                        }
                        if (k0Var == k0Var2 && zJ) {
                            z4 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    z4 = false;
                }
            } finally {
            }
        } else {
            z4 = false;
        }
        x.e eVar = this.f568f;
        Object[] objArr = eVar.f3741d;
        int i5 = eVar.f3743f;
        int i6 = 0;
        while (i6 < i5) {
            g1 g1Var = ((k0) objArr[i6]).F;
            s sVar = g1Var.f378c;
            boolean zF = l1.f(128);
            if (zF) {
                lVar = sVar.P;
            } else {
                lVar = sVar.P.f1358h;
                if (lVar == null) {
                }
                i6++;
                i4 = 0;
            }
            n0.w wVar = k1.L;
            h0.l lVarU0 = sVar.u0(zF);
            while (lVarU0 != null && (lVarU0.f1357g & 128) != 0) {
                if ((lVarU0.f1356f & 128) != 0) {
                    ?? r13 = lVarU0;
                    x.e eVar2 = null;
                    while (r13 != 0) {
                        if (r13 instanceof w) {
                            ((w) r13).K(g1Var.f378c);
                        } else {
                            if ((r13.f1356f & 128) != 0 && (r13 instanceof k)) {
                                h0.l lVar2 = null;
                                lVarE = r13;
                                eVar2 = eVar2;
                                while (lVar2 != null) {
                                    if ((lVar2.f1356f & 128) != 0) {
                                        i4++;
                                        eVar2 = eVar2;
                                        if (i4 == 1) {
                                            lVarE = lVar2;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar2.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar2.b(lVar2);
                                        }
                                    }
                                    lVar2 = lVar2.f1359i;
                                    lVarE = lVarE;
                                    eVar2 = eVar2;
                                }
                                if (i4 == 1) {
                                }
                            }
                            i4 = 0;
                            r13 = lVarE;
                            eVar2 = eVar2;
                        }
                        lVarE = l.e(eVar2);
                        i4 = 0;
                        r13 = lVarE;
                        eVar2 = eVar2;
                    }
                }
                if (lVarU0 != lVar) {
                    lVarU0 = lVarU0.f1359i;
                    i4 = 0;
                }
            }
            i6++;
            i4 = 0;
        }
        eVar.g();
        return z4;
    }

    public final void i() {
        m mVar = this.f564b;
        if (mVar.s()) {
            k0 k0Var = this.f563a;
            if (!k0Var.F()) {
                y0.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!k0Var.G()) {
                y0.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f565c) {
                y0.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f571i != null) {
                this.f565c = true;
                this.f566d = false;
                try {
                    if (!((a2) ((a1.d) mVar.f451c).f37e).isEmpty() && !((a2) ((a1.d) mVar.f449a).f37e).isEmpty()) {
                        if (k0Var.f411j != null) {
                            l(k0Var, true);
                        } else {
                            k(k0Var);
                        }
                    }
                    l(k0Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.f565c = false;
                        this.f566d = false;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(k0 k0Var, boolean z4, boolean z5) {
        w1.a aVar;
        boolean zC;
        k0 k0VarR;
        z0.c0 placementScope;
        s sVar;
        k0 k0VarR2;
        k0 k0VarR3;
        w0 w0Var;
        l0 l0Var;
        boolean z6 = k0Var.O;
        n0 n0Var = k0Var.G;
        boolean z7 = false;
        Object[] objArr = 0;
        if (z6 || (!k0Var.G() && !n0Var.f469p.f319s && !g(k0Var) && !p3.g.a(k0Var.H(), Boolean.TRUE) && !f(k0Var) && !n0Var.f469p.f323w.e() && ((w0Var = n0Var.f470q) == null || (l0Var = w0Var.f554t) == null || !l0Var.e()))) {
            return false;
        }
        k0 k0Var2 = this.f563a;
        if (k0Var == k0Var2) {
            aVar = this.f571i;
            p3.g.b(aVar);
        } else {
            aVar = null;
        }
        g0 g0Var = g0.f374f;
        if (z4) {
            zC = n0Var.f458e ? b(k0Var, aVar) : false;
            if (z5 && ((zC || n0Var.f459f) && p3.g.a(k0Var.H(), Boolean.TRUE))) {
                if (k0Var.C == g0Var) {
                    k0Var.f();
                }
                w0 w0Var2 = n0Var.f470q;
                p3.g.b(w0Var2);
                try {
                    w0Var2.f544j = true;
                    if (!w0Var2.f548n) {
                        y0.a.b("replace() called on item that was not placed");
                    }
                    w0Var2.f558x = false;
                    boolean zJ = w0Var2.j();
                    w0Var2.V(w0Var2.f551q, w0Var2.f552r);
                    if (zJ && !w0Var2.f558x && (k0VarR3 = w0Var2.f543i.f454a.r()) != null) {
                        k0VarR3.P(false);
                    }
                    w0Var2.f544j = false;
                } catch (Throwable th) {
                    w0Var2.f544j = false;
                    throw th;
                }
            }
        } else {
            zC = k0Var.o() ? c(k0Var, aVar) : false;
            if (z5 && k0Var.n() && (k0Var == k0Var2 || ((k0VarR2 = k0Var.r()) != null && k0VarR2.G() && n0Var.f469p.f319s))) {
                if (k0Var == k0Var2) {
                    if (k0Var.C == g0Var) {
                        k0Var.f();
                    }
                    k0 k0VarR4 = k0Var.r();
                    if (k0VarR4 == null || (sVar = k0VarR4.F.f378c) == null || (placementScope = sVar.f504n) == null) {
                        placementScope = ((c1.w) l.r(k0Var)).getPlacementScope();
                    }
                    z0.c0.k(placementScope, n0Var.f469p);
                } else {
                    if (k0Var.C == g0Var) {
                        k0Var.f();
                    }
                    a1 a1Var = n0Var.f469p;
                    n0 n0Var2 = a1Var.f309i;
                    try {
                        a1Var.f310j = true;
                        if (!a1Var.f314n) {
                            y0.a.b("replace called on unplaced item");
                        }
                        boolean z8 = a1Var.f318r;
                        a1Var.X(a1Var.f316p, a1Var.f317q);
                        if (z8 && !a1Var.E && (k0VarR = n0Var2.f454a.r()) != null) {
                            k0VarR.R(false);
                        }
                    } finally {
                    }
                }
                d1 d1Var = this.f567e;
                d1Var.getClass();
                if (k0Var.N > 0) {
                    ((x.e) d1Var.f334e).b(k0Var);
                    k0Var.M = true;
                }
                ((c1.w) l.r(k0Var)).getRectManager().e(k0Var);
            }
        }
        x.e eVar = this.f570h;
        int i4 = eVar.f3743f;
        if (i4 != 0) {
            Object[] objArr2 = eVar.f3741d;
            for (int i5 = 0; i5 < i4; i5++) {
                x0 x0Var = (x0) objArr2[i5];
                k0 k0Var3 = x0Var.f559a;
                boolean z9 = x0Var.f561c;
                k0 k0Var4 = x0Var.f559a;
                if (k0Var3.F()) {
                    if (x0Var.f560b) {
                        k0.Q(k0Var4, z9, 2);
                    } else {
                        k0.S(k0Var4, z9, 2);
                    }
                }
            }
            eVar.g();
        }
        return zC;
    }

    public final void k(k0 k0Var) throws Throwable {
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (k0Var2.p() == g0.f372d || k0Var2.G.f469p.f323w.e()) {
                if (l.m(k0Var2)) {
                    l(k0Var2, true);
                } else {
                    k(k0Var2);
                }
            }
        }
    }

    public final void l(k0 k0Var, boolean z4) throws Throwable {
        w1.a aVar;
        if (k0Var.O) {
            return;
        }
        if (k0Var == this.f563a) {
            aVar = this.f571i;
            p3.g.b(aVar);
        } else {
            aVar = null;
        }
        if (z4) {
            b(k0Var, aVar);
        } else {
            c(k0Var, aVar);
        }
    }

    public final boolean m(k0 k0Var, boolean z4) {
        int iOrdinal = k0Var.G.f457d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.f570h.b(new x0(k0Var, false, z4));
            } else {
                if (iOrdinal != 4) {
                    throw new d3.d();
                }
                if (!k0Var.o() || z4) {
                    k0Var.G.f469p.f320t = true;
                    if (!k0Var.O && (k0Var.G() || g(k0Var))) {
                        k0 k0VarR = k0Var.r();
                        if (k0VarR == null || !k0VarR.o()) {
                            this.f564b.k(k0Var, u.f529f);
                        }
                        if (!this.f566d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void n(long j4) {
        w1.a aVar = this.f571i;
        if (aVar == null ? false : w1.a.b(aVar.f3628a, j4)) {
            return;
        }
        if (this.f565c) {
            y0.a.a("updateRootConstraints called while measuring");
        }
        this.f571i = new w1.a(j4);
        k0 k0Var = this.f563a;
        k0 k0Var2 = k0Var.f411j;
        n0 n0Var = k0Var.G;
        if (k0Var2 != null) {
            n0Var.f458e = true;
        }
        n0Var.f469p.f320t = true;
        this.f564b.k(k0Var, k0Var2 != null ? u.f527d : u.f529f);
    }
}
