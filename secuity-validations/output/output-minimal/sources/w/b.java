package w;

import java.util.ArrayList;
import java.util.List;
import u3.l;
import u3.p;
import v.e1;
import v.n3;
import v.q1;
import v.r;
import v.r1;
import v.s4;
import v.t3;
import v.u3;
import v.v;
import v.w;
import v.w2;
import v.x;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: m, reason: collision with root package name */
    public static final a f5629m = new a(null);

    /* renamed from: n, reason: collision with root package name */
    public static final int f5630n = 8;

    /* renamed from: a, reason: collision with root package name */
    private final r f5631a;

    /* renamed from: b, reason: collision with root package name */
    private w.a f5632b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5633c;

    /* renamed from: f, reason: collision with root package name */
    private int f5636f;

    /* renamed from: g, reason: collision with root package name */
    private int f5637g;

    /* renamed from: l, reason: collision with root package name */
    private int f5642l;

    /* renamed from: d, reason: collision with root package name */
    private final e1 f5634d = new e1();

    /* renamed from: e, reason: collision with root package name */
    private boolean f5635e = true;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList f5638h = s4.c(null, 1, null);

    /* renamed from: i, reason: collision with root package name */
    private int f5639i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f5640j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f5641k = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public b(r rVar, w.a aVar) {
        this.f5631a = rVar;
        this.f5632b = aVar;
    }

    private final void B() {
        C();
    }

    private final void C() {
        int i5 = this.f5637g;
        if (i5 > 0) {
            this.f5632b.J(i5);
            this.f5637g = 0;
        }
        if (s4.f(this.f5638h)) {
            this.f5632b.k(s4.k(this.f5638h));
            s4.a(this.f5638h);
        }
    }

    private final void D() {
        J(this, false, 1, null);
        L();
    }

    private final void E(boolean z4) {
        I(z4);
    }

    static /* synthetic */ void F(b bVar, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        bVar.E(z4);
    }

    private final void G(int i5, int i6, int i7) {
        B();
        this.f5632b.v(i5, i6, i7);
    }

    private final void H() {
        int i5 = this.f5642l;
        if (i5 > 0) {
            int i6 = this.f5639i;
            if (i6 >= 0) {
                K(i6, i5);
                this.f5639i = -1;
            } else {
                G(this.f5641k, this.f5640j, i5);
                this.f5640j = -1;
                this.f5641k = -1;
            }
            this.f5642l = 0;
        }
    }

    private final void I(boolean z4) {
        int iU = z4 ? r().u() : r().k();
        int i5 = iU - this.f5636f;
        if (!(i5 >= 0)) {
            v.t("Tried to seek backward");
        }
        if (i5 > 0) {
            this.f5632b.e(i5);
            this.f5636f = iU;
        }
    }

    static /* synthetic */ void J(b bVar, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        bVar.I(z4);
    }

    private final void K(int i5, int i6) {
        B();
        this.f5632b.z(i5, i6);
    }

    private final void l(v.b bVar) {
        F(this, false, 1, null);
        this.f5632b.p(bVar);
        this.f5633c = true;
    }

    private final void m() {
        if (this.f5633c || !this.f5635e) {
            return;
        }
        F(this, false, 1, null);
        this.f5632b.q();
        this.f5633c = true;
    }

    private final t3 r() {
        return this.f5631a.K0();
    }

    public final void A() {
        H();
        if (s4.f(this.f5638h)) {
            s4.i(this.f5638h);
        } else {
            this.f5637g++;
        }
    }

    public final void L() {
        t3 t3VarR;
        int iU;
        if (r().x() <= 0 || this.f5634d.f(-2) == (iU = (t3VarR = r()).u())) {
            return;
        }
        m();
        if (iU > 0) {
            v.b bVarA = t3VarR.a(iU);
            this.f5634d.h(iU);
            l(bVarA);
        }
    }

    public final void M() {
        C();
        if (this.f5633c) {
            W();
            k();
        }
    }

    public final void N(n3 n3Var) {
        this.f5632b.w(n3Var);
    }

    public final void O(w2 w2Var) {
        this.f5632b.x(w2Var);
    }

    public final void P() {
        D();
        this.f5632b.y();
        this.f5636f += r().p();
    }

    public final void Q(int i5, int i6) {
        if (i6 > 0) {
            if (!(i5 >= 0)) {
                v.t("Invalid remove index " + i5);
            }
            if (this.f5639i == i5) {
                this.f5642l += i6;
                return;
            }
            H();
            this.f5639i = i5;
            this.f5642l = i6;
        }
    }

    public final void R() {
        this.f5632b.A();
    }

    public final void S() {
        this.f5633c = false;
        this.f5634d.a();
        this.f5636f = 0;
        this.f5635e = true;
        this.f5637g = 0;
        s4.a(this.f5638h);
        this.f5639i = -1;
        this.f5640j = -1;
        this.f5641k = -1;
        this.f5642l = 0;
    }

    public final void T(w.a aVar) {
        this.f5632b = aVar;
    }

    public final void U(boolean z4) {
        this.f5635e = z4;
    }

    public final void V(u3.a aVar) {
        this.f5632b.B(aVar);
    }

    public final void W() {
        this.f5632b.C();
    }

    public final void X(w2 w2Var) {
        this.f5632b.D(w2Var);
    }

    public final void Y(int i5) {
        if (i5 > 0) {
            D();
            this.f5632b.E(i5);
        }
    }

    public final void Z(Object obj, v.b bVar, int i5) {
        this.f5632b.F(obj, bVar, i5);
    }

    public final void a(v.b bVar, Object obj) {
        this.f5632b.f(bVar, obj);
    }

    public final void a0(Object obj) {
        F(this, false, 1, null);
        this.f5632b.G(obj);
    }

    public final void b(List list, d0.h hVar) {
        this.f5632b.g(list, hVar);
    }

    public final void b0(Object obj, p pVar) {
        B();
        this.f5632b.H(obj, pVar);
    }

    public final void c(q1 q1Var, x xVar, r1 r1Var, r1 r1Var2) {
        this.f5632b.h(q1Var, xVar, r1Var, r1Var2);
    }

    public final void c0(Object obj, int i5) {
        E(true);
        this.f5632b.I(obj, i5);
    }

    public final void d() {
        F(this, false, 1, null);
        this.f5632b.i();
    }

    public final void d0(Object obj) {
        B();
        this.f5632b.K(obj);
    }

    public final void e(d0.h hVar, v.b bVar) {
        C();
        this.f5632b.j(hVar, bVar);
    }

    public final void f(l lVar, w wVar) {
        this.f5632b.l(lVar, wVar);
    }

    public final void g() {
        int iU = r().u();
        if (!(this.f5634d.f(-1) <= iU)) {
            v.t("Missed recording an endGroup");
        }
        if (this.f5634d.f(-1) == iU) {
            F(this, false, 1, null);
            this.f5634d.g();
            this.f5632b.m();
        }
    }

    public final void h() {
        this.f5632b.n();
        this.f5636f = 0;
    }

    public final void i() {
        H();
    }

    public final void j(w2 w2Var) {
        this.f5632b.o(w2Var);
    }

    public final void k() {
        if (this.f5633c) {
            F(this, false, 1, null);
            F(this, false, 1, null);
            this.f5632b.m();
            this.f5633c = false;
        }
    }

    public final void n() {
        C();
        if (this.f5634d.f5201b == 0) {
            return;
        }
        v.t("Missed recording an endGroup()");
    }

    public final w.a o() {
        return this.f5632b;
    }

    public final boolean p() {
        return this.f5635e;
    }

    public final boolean q() {
        return r().u() - this.f5636f < 0;
    }

    public final void s(w.a aVar, d0.h hVar) {
        this.f5632b.r(aVar, hVar);
    }

    public final void t(v.b bVar, u3 u3Var) {
        C();
        D();
        H();
        this.f5632b.s(bVar, u3Var);
    }

    public final void u(v.b bVar, u3 u3Var, c cVar) {
        C();
        D();
        H();
        this.f5632b.t(bVar, u3Var, cVar);
    }

    public final void v(int i5) {
        D();
        this.f5632b.u(i5);
    }

    public final void w(Object obj) {
        H();
        s4.j(this.f5638h, obj);
    }

    public final void x(int i5, int i6, int i7) {
        if (i7 > 0) {
            int i8 = this.f5642l;
            if (i8 > 0 && this.f5640j == i5 - i8 && this.f5641k == i6 - i8) {
                this.f5642l = i8 + i7;
                return;
            }
            H();
            this.f5640j = i5;
            this.f5641k = i6;
            this.f5642l = i7;
        }
    }

    public final void y(int i5) {
        this.f5636f += i5 - r().k();
    }

    public final void z(int i5) {
        this.f5636f = i5;
    }
}
