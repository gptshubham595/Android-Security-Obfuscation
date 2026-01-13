package d1;

import d1.g0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    private final g0 f1700a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1701b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1702c;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1704e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1705f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1706g;

    /* renamed from: h, reason: collision with root package name */
    private int f1707h;

    /* renamed from: i, reason: collision with root package name */
    private int f1708i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1709j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1710k;

    /* renamed from: l, reason: collision with root package name */
    private int f1711l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1712m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1713n;

    /* renamed from: o, reason: collision with root package name */
    private int f1714o;

    /* renamed from: q, reason: collision with root package name */
    private r0 f1716q;

    /* renamed from: d, reason: collision with root package name */
    private g0.e f1703d = g0.e.f1671q;

    /* renamed from: p, reason: collision with root package name */
    private final t0 f1715p = new t0(this);

    public l0(g0 g0Var) {
        this.f1700a = g0Var;
    }

    public final int A() {
        return this.f1715p.C0();
    }

    public final void B() {
        this.f1715p.o1();
        r0 r0Var = this.f1716q;
        if (r0Var != null) {
            r0Var.m1();
        }
    }

    public final void C() {
        this.f1715p.E1(true);
        r0 r0Var = this.f1716q;
        if (r0Var != null) {
            r0Var.z1(true);
        }
    }

    public final void D() {
        this.f1715p.r1();
    }

    public final void E() {
        this.f1705f = true;
        this.f1706g = true;
    }

    public final void F() {
        this.f1704e = true;
    }

    public final void G() {
        this.f1715p.s1();
    }

    public final void H() {
        g0.e eVarE0 = this.f1700a.e0();
        if (eVarE0 == g0.e.f1669o || eVarE0 == g0.e.f1670p) {
            if (this.f1715p.c1()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarE0 == g0.e.f1670p) {
            r0 r0Var = this.f1716q;
            if (r0Var == null || !r0Var.b1()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.f1716q = null;
        this.f1705f = false;
        this.f1704e = false;
    }

    public final void J(long j5) {
        r0 r0Var = this.f1716q;
        if (r0Var != null) {
            r0Var.v1(j5);
        }
    }

    public final void K() {
        a aVarZ;
        this.f1715p.z().p();
        r0 r0Var = this.f1716q;
        if (r0Var == null || (aVarZ = r0Var.z()) == null) {
            return;
        }
        aVarZ.p();
    }

    public final void L(int i5) {
        int i6 = this.f1711l;
        this.f1711l = i5;
        if ((i6 == 0) != (i5 == 0)) {
            g0 g0VarX0 = this.f1700a.x0();
            l0 l0VarC0 = g0VarX0 != null ? g0VarX0.c0() : null;
            if (l0VarC0 != null) {
                if (i5 == 0) {
                    l0VarC0.L(l0VarC0.f1711l - 1);
                } else {
                    l0VarC0.L(l0VarC0.f1711l + 1);
                }
            }
        }
    }

    public final void M(int i5) {
        int i6 = this.f1714o;
        this.f1714o = i5;
        if ((i6 == 0) != (i5 == 0)) {
            g0 g0VarX0 = this.f1700a.x0();
            l0 l0VarC0 = g0VarX0 != null ? g0VarX0.c0() : null;
            if (l0VarC0 != null) {
                if (i5 == 0) {
                    l0VarC0.M(l0VarC0.f1714o - 1);
                } else {
                    l0VarC0.M(l0VarC0.f1714o + 1);
                }
            }
        }
    }

    public final void N(boolean z4) {
        if (this.f1710k != z4) {
            this.f1710k = z4;
            if (z4 && !this.f1709j) {
                L(this.f1711l + 1);
            } else {
                if (z4 || this.f1709j) {
                    return;
                }
                L(this.f1711l - 1);
            }
        }
    }

    public final void O(boolean z4) {
        if (this.f1709j != z4) {
            this.f1709j = z4;
            if (z4 && !this.f1710k) {
                L(this.f1711l + 1);
            } else {
                if (z4 || this.f1710k) {
                    return;
                }
                L(this.f1711l - 1);
            }
        }
    }

    public final void P(boolean z4) {
        this.f1701b = z4;
    }

    public final void Q(boolean z4) {
        this.f1702c = z4;
    }

    public final void R(g0.e eVar) {
        this.f1703d = eVar;
    }

    public final void S(boolean z4) {
        if (this.f1713n != z4) {
            this.f1713n = z4;
            if (z4 && !this.f1712m) {
                M(this.f1714o + 1);
            } else {
                if (z4 || this.f1712m) {
                    return;
                }
                M(this.f1714o - 1);
            }
        }
    }

    public final void T(boolean z4) {
        if (this.f1712m != z4) {
            this.f1712m = z4;
            if (z4 && !this.f1713n) {
                M(this.f1714o + 1);
            } else {
                if (z4 || this.f1713n) {
                    return;
                }
                M(this.f1714o - 1);
            }
        }
    }

    public final void U(boolean z4) {
        this.f1705f = z4;
    }

    public final void V(boolean z4) {
        this.f1706g = z4;
    }

    public final void W(boolean z4) {
        this.f1704e = z4;
    }

    public final void X(int i5) {
        this.f1707h = i5;
    }

    public final void Y(int i5) {
        this.f1708i = i5;
    }

    public final void Z() {
        g0 g0VarX0;
        if (this.f1715p.K1() && (g0VarX0 = this.f1700a.x0()) != null) {
            g0.x1(g0VarX0, false, false, false, 7, null);
        }
        r0 r0Var = this.f1716q;
        if (r0Var == null || !r0Var.I1()) {
            return;
        }
        if (m0.a(this.f1700a)) {
            g0 g0VarX02 = this.f1700a.x0();
            if (g0VarX02 != null) {
                g0.x1(g0VarX02, false, false, false, 7, null);
                return;
            }
            return;
        }
        g0 g0VarX03 = this.f1700a.x0();
        if (g0VarX03 != null) {
            g0.t1(g0VarX03, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.f1716q == null) {
            this.f1716q = new r0(this);
        }
    }

    public final b b() {
        return this.f1715p;
    }

    public final int c() {
        return this.f1711l;
    }

    public final int d() {
        return this.f1714o;
    }

    public final boolean e() {
        return this.f1710k;
    }

    public final boolean f() {
        return this.f1709j;
    }

    public final boolean g() {
        return this.f1701b;
    }

    public final boolean h() {
        return this.f1702c;
    }

    public final int i() {
        return this.f1715p.s0();
    }

    public final y1.b j() {
        return this.f1715p.b1();
    }

    public final y1.b k() {
        r0 r0Var = this.f1716q;
        if (r0Var != null) {
            return r0Var.a1();
        }
        return null;
    }

    public final g0 l() {
        return this.f1700a;
    }

    public final boolean m() {
        return this.f1715p.e1();
    }

    public final g0.e n() {
        return this.f1703d;
    }

    public final b o() {
        return this.f1716q;
    }

    public final boolean p() {
        return this.f1713n;
    }

    public final boolean q() {
        return this.f1712m;
    }

    public final boolean r() {
        return this.f1705f;
    }

    public final boolean s() {
        return this.f1706g;
    }

    public final boolean t() {
        return this.f1704e;
    }

    public final r0 u() {
        return this.f1716q;
    }

    public final t0 v() {
        return this.f1715p;
    }

    public final boolean w() {
        return this.f1715p.h1();
    }

    public final int x() {
        return this.f1707h;
    }

    public final int y() {
        return this.f1708i;
    }

    public final a1 z() {
        return this.f1700a.r0().n();
    }
}
