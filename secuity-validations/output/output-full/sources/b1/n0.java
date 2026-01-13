package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f454a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f455b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f456c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f458e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f459f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f460g;

    /* renamed from: h, reason: collision with root package name */
    public int f461h;

    /* renamed from: i, reason: collision with root package name */
    public int f462i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f463j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f464k;

    /* renamed from: l, reason: collision with root package name */
    public int f465l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f466m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f467n;

    /* renamed from: o, reason: collision with root package name */
    public int f468o;

    /* renamed from: q, reason: collision with root package name */
    public w0 f470q;

    /* renamed from: d, reason: collision with root package name */
    public e0 f457d = e0.f346h;

    /* renamed from: p, reason: collision with root package name */
    public final a1 f469p = new a1(this);

    public n0(k0 k0Var) {
        this.f454a = k0Var;
    }

    public final k1 a() {
        return this.f454a.F.f379d;
    }

    public final void b() {
        e0 e0Var = this.f454a.G.f457d;
        e0 e0Var2 = e0.f344f;
        e0 e0Var3 = e0.f345g;
        if (e0Var == e0Var2 || e0Var == e0Var3) {
            if (this.f469p.f326z) {
                g(true);
            } else {
                f(true);
            }
        }
        if (e0Var == e0Var3) {
            w0 w0Var = this.f470q;
            if (w0Var == null || !w0Var.f557w) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j4) {
        w0 w0Var = this.f470q;
        if (w0Var != null) {
            n0 n0Var = w0Var.f543i;
            n0Var.f457d = e0.f343e;
            a1 a1Var = n0Var.f469p;
            k0 k0Var = n0Var.f454a;
            n0Var.f458e = false;
            t1 snapshotObserver = ((c1.w) l.r(k0Var)).getSnapshotObserver();
            u0 u0Var = new u0(w0Var, j4);
            snapshotObserver.getClass();
            if (k0Var.f411j != null) {
                snapshotObserver.a(k0Var, snapshotObserver.f520b, u0Var);
            } else {
                snapshotObserver.a(k0Var, snapshotObserver.f521c, u0Var);
            }
            n0Var.f459f = true;
            n0Var.f460g = true;
            if (l.m(k0Var)) {
                a1Var.f321u = true;
                a1Var.f322v = true;
            } else {
                a1Var.f320t = true;
            }
            n0Var.f457d = e0.f346h;
        }
    }

    public final void d(int i4) {
        int i5 = this.f465l;
        this.f465l = i4;
        if ((i5 == 0) != (i4 == 0)) {
            k0 k0VarR = this.f454a.r();
            n0 n0Var = k0VarR != null ? k0VarR.G : null;
            if (n0Var != null) {
                if (i4 == 0) {
                    n0Var.d(n0Var.f465l - 1);
                } else {
                    n0Var.d(n0Var.f465l + 1);
                }
            }
        }
    }

    public final void e(int i4) {
        int i5 = this.f468o;
        this.f468o = i4;
        if ((i5 == 0) != (i4 == 0)) {
            k0 k0VarR = this.f454a.r();
            n0 n0Var = k0VarR != null ? k0VarR.G : null;
            if (n0Var != null) {
                if (i4 == 0) {
                    n0Var.e(n0Var.f468o - 1);
                } else {
                    n0Var.e(n0Var.f468o + 1);
                }
            }
        }
    }

    public final void f(boolean z4) {
        if (this.f464k != z4) {
            this.f464k = z4;
            if (z4 && !this.f463j) {
                d(this.f465l + 1);
            } else {
                if (z4 || this.f463j) {
                    return;
                }
                d(this.f465l - 1);
            }
        }
    }

    public final void g(boolean z4) {
        if (this.f463j != z4) {
            this.f463j = z4;
            if (z4 && !this.f464k) {
                d(this.f465l + 1);
            } else {
                if (z4 || this.f464k) {
                    return;
                }
                d(this.f465l - 1);
            }
        }
    }

    public final void h(boolean z4) {
        if (this.f467n != z4) {
            this.f467n = z4;
            if (z4 && !this.f466m) {
                e(this.f468o + 1);
            } else {
                if (z4 || this.f466m) {
                    return;
                }
                e(this.f468o - 1);
            }
        }
    }

    public final void i(boolean z4) {
        if (this.f466m != z4) {
            this.f466m = z4;
            if (z4 && !this.f467n) {
                e(this.f468o + 1);
            } else {
                if (z4 || this.f467n) {
                    return;
                }
                e(this.f468o - 1);
            }
        }
    }

    public final void j() {
        this.f469p.f309i.a().n();
        w0 w0Var = this.f470q;
        if (w0Var != null) {
            s0 s0VarQ0 = w0Var.f543i.a().q0();
            p3.g.b(s0VarQ0);
            s0VarQ0.n();
        }
    }
}
