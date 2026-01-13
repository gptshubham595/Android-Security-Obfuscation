package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w0 extends z0.d0 implements z0.y, b, c1 {

    /* renamed from: i, reason: collision with root package name */
    public final n0 f543i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f544j;

    /* renamed from: n, reason: collision with root package name */
    public boolean f548n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f549o;

    /* renamed from: p, reason: collision with root package name */
    public w1.a f550p;

    /* renamed from: r, reason: collision with root package name */
    public o3.c f552r;

    /* renamed from: w, reason: collision with root package name */
    public boolean f557w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f558x;

    /* renamed from: k, reason: collision with root package name */
    public int f545k = Integer.MAX_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public int f546l = Integer.MAX_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public g0 f547m = g0.f374f;

    /* renamed from: q, reason: collision with root package name */
    public long f551q = 0;

    /* renamed from: s, reason: collision with root package name */
    public t0 f553s = t0.f517f;

    /* renamed from: t, reason: collision with root package name */
    public final l0 f554t = new l0(this, 1);

    /* renamed from: u, reason: collision with root package name */
    public final x.e f555u = new x.e(new w0[16]);

    /* renamed from: v, reason: collision with root package name */
    public boolean f556v = true;

    public w0(n0 n0Var) {
        this.f543i = n0Var;
        n0Var.f469p.getClass();
    }

    @Override // b1.b
    public final s E() {
        return this.f543i.f454a.F.f378c;
    }

    @Override // b1.b
    public final void F() {
        k0.Q(this.f543i.f454a, false, 7);
    }

    @Override // z0.d0
    public final void O(long j4, float f4, o3.c cVar) throws Throwable {
        V(j4, cVar);
    }

    public final void R(boolean z4) {
        n0 n0Var = this.f543i;
        if (z4 && n0Var.f456c) {
            return;
        }
        if (z4 || n0Var.f456c) {
            this.f553s = t0.f517f;
            x.e eVarV = n0Var.f454a.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                w0 w0Var = ((k0) objArr[i5]).G.f470q;
                p3.g.b(w0Var);
                w0Var.R(true);
            }
        }
    }

    public final void S() {
        t0 t0Var = this.f553s;
        n0 n0Var = this.f543i;
        boolean z4 = n0Var.f456c;
        k0 k0Var = n0Var.f454a;
        t0 t0Var2 = t0.f515d;
        if (z4) {
            this.f553s = t0.f516e;
        } else {
            this.f553s = t0Var2;
        }
        if (t0Var != t0Var2 && n0Var.f458e) {
            k0.Q(k0Var, true, 6);
        }
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            w0 w0Var = k0Var2.G.f470q;
            if (w0Var == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (w0Var.f546l != Integer.MAX_VALUE) {
                w0Var.S();
                k0.T(k0Var2);
            }
        }
    }

    public final void T() {
        n0 n0Var = this.f543i;
        if (n0Var.f468o > 0) {
            x.e eVarV = n0Var.f454a.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                k0 k0Var = (k0) objArr[i5];
                n0 n0Var2 = k0Var.G;
                if ((n0Var2.f466m || n0Var2.f467n) && !n0Var2.f459f) {
                    k0Var.P(false);
                }
                w0 w0Var = n0Var2.f470q;
                if (w0Var != null) {
                    w0Var.T();
                }
            }
        }
    }

    public final void U() {
        e0 e0Var;
        this.f558x = true;
        n0 n0Var = this.f543i;
        k0 k0VarR = n0Var.f454a.r();
        t0 t0Var = this.f553s;
        if ((t0Var != t0.f515d && !n0Var.f456c) || (t0Var != t0.f516e && n0Var.f456c)) {
            S();
            if (this.f544j && k0VarR != null) {
                k0VarR.P(false);
            }
        }
        if (k0VarR != null) {
            n0 n0Var2 = k0VarR.G;
            if (!this.f544j && ((e0Var = n0Var2.f457d) == e0.f344f || e0Var == e0.f345g)) {
                if (this.f546l != Integer.MAX_VALUE) {
                    y0.a.b("Place was called on a node which was placed already");
                }
                int i4 = n0Var2.f461h;
                this.f546l = i4;
                n0Var2.f461h = i4 + 1;
            }
        } else {
            this.f546l = 0;
        }
        h();
    }

    public final void V(long j4, o3.c cVar) throws Throwable {
        n0 n0Var = this.f543i;
        k0 k0Var = n0Var.f454a;
        k0 k0Var2 = n0Var.f454a;
        try {
            k0 k0VarR = k0Var.r();
            e0 e0Var = k0VarR != null ? k0VarR.G.f457d : null;
            e0 e0Var2 = e0.f345g;
            if (e0Var == e0Var2) {
                n0Var.f456c = false;
            }
            if (k0Var2.O) {
                y0.a.a("place is called on a deactivated node");
            }
            n0Var.f457d = e0Var2;
            this.f548n = true;
            this.f558x = false;
            if (!o1.b.j(j4, this.f551q)) {
                if (n0Var.f467n || n0Var.f466m) {
                    n0Var.f459f = true;
                }
                T();
            }
            r1 r1VarR = l.r(k0Var2);
            if (n0Var.f459f || !j()) {
                n0Var.h(false);
                this.f554t.f444e = false;
                t1 snapshotObserver = ((c1.w) r1VarR).getSnapshotObserver();
                v0 v0Var = new v0(this, r1VarR, j4);
                snapshotObserver.getClass();
                if (k0Var2.f411j != null) {
                    snapshotObserver.a(k0Var2, snapshotObserver.f525g, v0Var);
                } else {
                    snapshotObserver.a(k0Var2, snapshotObserver.f524f, v0Var);
                }
            } else {
                s0 s0VarQ0 = n0Var.a().q0();
                p3.g.b(s0VarQ0);
                s0VarQ0.j0(o1.b.q(j4, s0VarQ0.f3857h));
                U();
            }
            this.f551q = j4;
            this.f552r = cVar;
            n0Var.f457d = e0.f346h;
        } catch (Throwable th) {
            k0Var.V(th);
            throw null;
        }
    }

    public final boolean W(long j4) throws Throwable {
        long j5;
        n0 n0Var = this.f543i;
        k0 k0Var = n0Var.f454a;
        k0 k0Var2 = n0Var.f454a;
        try {
            if (k0Var.O) {
                y0.a.a("measure is called on a deactivated node");
            }
            k0 k0VarR = k0Var2.r();
            k0Var2.E = k0Var2.E || (k0VarR != null && k0VarR.E);
            if (!k0Var2.G.f458e) {
                w1.a aVar = this.f550p;
                if (aVar == null ? false : w1.a.b(aVar.f3628a, j4)) {
                    r1 r1Var = k0Var2.f417p;
                    if (r1Var != null) {
                        ((c1.w) r1Var).k(k0Var2, true);
                    }
                    k0Var2.U();
                    return false;
                }
            }
            this.f550p = new w1.a(j4);
            Q(j4);
            this.f554t.f443d = false;
            x.e eVarV = k0Var2.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                w0 w0Var = ((k0) objArr[i5]).G.f470q;
                p3.g.b(w0Var);
                w0Var.f554t.getClass();
            }
            if (this.f549o) {
                j5 = this.f3855f;
            } else {
                long j6 = Integer.MIN_VALUE;
                j5 = (j6 & 4294967295L) | (j6 << 32);
            }
            this.f549o = true;
            s0 s0VarQ0 = n0Var.a().q0();
            if (!(s0VarQ0 != null)) {
                y0.a.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            n0Var.c(j4);
            P((s0VarQ0.f3854e & 4294967295L) | (s0VarQ0.f3853d << 32));
            return (((int) (j5 >> 32)) == s0VarQ0.f3853d && ((int) (j5 & 4294967295L)) == s0VarQ0.f3854e) ? false : true;
        } catch (Throwable th) {
            k0Var.V(th);
            throw null;
        }
    }

    @Override // b1.b
    public final l0 a() {
        return this.f554t;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // z0.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final z0.d0 c(long r6) {
        /*
            r5 = this;
            b1.n0 r0 = r5.f543i
            b1.k0 r1 = r0.f454a
            b1.k0 r1 = r1.r()
            r2 = 0
            if (r1 == 0) goto L10
            b1.n0 r1 = r1.G
            b1.e0 r1 = r1.f457d
            goto L11
        L10:
            r1 = r2
        L11:
            b1.e0 r3 = b1.e0.f343e
            if (r1 == r3) goto L25
            b1.k0 r1 = r0.f454a
            b1.k0 r1 = r1.r()
            if (r1 == 0) goto L21
            b1.n0 r1 = r1.G
            b1.e0 r2 = r1.f457d
        L21:
            b1.e0 r1 = b1.e0.f345g
            if (r2 != r1) goto L28
        L25:
            r1 = 0
            r0.f455b = r1
        L28:
            b1.k0 r1 = r0.f454a
            b1.k0 r2 = r1.r()
            if (r2 == 0) goto L72
            b1.n0 r2 = r2.G
            b1.g0 r3 = r5.f547m
            b1.g0 r4 = b1.g0.f374f
            if (r3 == r4) goto L42
            boolean r1 = r1.E
            if (r1 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r1 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            y0.a.b(r1)
        L42:
            b1.e0 r1 = r2.f457d
            int r1 = r1.ordinal()
            if (r1 == 0) goto L6d
            r3 = 1
            if (r1 == r3) goto L6d
            r3 = 2
            if (r1 == r3) goto L6a
            r3 = 3
            if (r1 != r3) goto L54
            goto L6a
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            r7.<init>(r0)
            b1.e0 r0 = r2.f457d
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L6a:
            b1.g0 r1 = b1.g0.f373e
            goto L6f
        L6d:
            b1.g0 r1 = b1.g0.f372d
        L6f:
            r5.f547m = r1
            goto L76
        L72:
            b1.g0 r1 = b1.g0.f374f
            r5.f547m = r1
        L76:
            b1.k0 r0 = r0.f454a
            b1.g0 r1 = r0.C
            b1.g0 r2 = b1.g0.f374f
            if (r1 != r2) goto L81
            r0.e()
        L81:
            r5.W(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.w0.c(long):z0.d0");
    }

    @Override // b1.b
    public final b e() {
        n0 n0Var;
        k0 k0VarR = this.f543i.f454a.r();
        if (k0VarR == null || (n0Var = k0VarR.G) == null) {
            return null;
        }
        return n0Var.f470q;
    }

    @Override // b1.b
    public final void h() {
        this.f557w = true;
        l0 l0Var = this.f554t;
        l0Var.h();
        n0 n0Var = this.f543i;
        boolean z4 = n0Var.f459f;
        k0 k0Var = n0Var.f454a;
        if (z4) {
            x.e eVarV = k0Var.v();
            Object[] objArr = eVarV.f3741d;
            int i4 = eVarV.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                k0 k0Var2 = (k0) objArr[i5];
                n0 n0Var2 = k0Var2.G;
                if (n0Var2.f458e && k0Var2.q() == g0.f372d) {
                    w0 w0Var = n0Var2.f470q;
                    p3.g.b(w0Var);
                    w0 w0Var2 = n0Var2.f470q;
                    w1.a aVar = w0Var2 != null ? w0Var2.f550p : null;
                    p3.g.b(aVar);
                    if (w0Var.W(aVar.f3628a)) {
                        k0.Q(k0Var, false, 7);
                    }
                }
            }
        }
        r rVar = E().Q;
        p3.g.b(rVar);
        if (n0Var.f460g || (!rVar.f503m && n0Var.f459f)) {
            n0Var.f459f = false;
            e0 e0Var = n0Var.f457d;
            n0Var.f457d = e0.f345g;
            r1 r1VarR = l.r(k0Var);
            n0Var.i(false);
            t1 snapshotObserver = ((c1.w) r1VarR).getSnapshotObserver();
            j0 j0Var = new j0(1, this, rVar);
            snapshotObserver.getClass();
            if (k0Var.f411j != null) {
                snapshotObserver.a(k0Var, snapshotObserver.f526h, j0Var);
            } else {
                snapshotObserver.a(k0Var, snapshotObserver.f523e, j0Var);
            }
            n0Var.f457d = e0Var;
            if (n0Var.f466m && rVar.f503m) {
                requestLayout();
            }
            n0Var.f460g = false;
        }
        if (l0Var.f441b && l0Var.e()) {
            l0Var.g();
        }
        this.f557w = false;
    }

    @Override // b1.b
    public final boolean j() {
        return this.f553s != t0.f517f;
    }

    @Override // z0.y
    public final Object n() {
        return null;
    }

    @Override // b1.b
    public final void p(a aVar) {
        x.e eVarV = this.f543i.f454a.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            w0 w0Var = ((k0) objArr[i5]).G.f470q;
            p3.g.b(w0Var);
            aVar.h(w0Var);
        }
    }

    @Override // b1.b
    public final void requestLayout() {
        this.f543i.f454a.P(false);
    }

    @Override // b1.c1
    public final void y() {
        n0 n0Var = this.f543i;
        if (Boolean.FALSE.equals(n0Var.a().q0() != null ? Boolean.FALSE : null)) {
            return;
        }
        n0Var.a().q0();
    }
}
