package f0;

import f0.l;
import v.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: e, reason: collision with root package name */
    public static final a f2063e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final int f2064f = 8;

    /* renamed from: a, reason: collision with root package name */
    private p f2065a;

    /* renamed from: b, reason: collision with root package name */
    private long f2066b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2067c;

    /* renamed from: d, reason: collision with root package name */
    private int f2068d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(u3.p pVar) {
            synchronized (v.O()) {
                v.f2124i = j3.q.S(v.f2124i, pVar);
                i3.x xVar = i3.x.f2830a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(u3.l lVar) {
            synchronized (v.O()) {
                v.f2125j = j3.q.S(v.f2125j, lVar);
                i3.x xVar = i3.x.f2830a;
            }
            v.G();
        }

        public final l c() {
            return v.M();
        }

        public final l d() {
            return (l) v.f2118c.a();
        }

        public final l e(l lVar) {
            if (lVar instanceof o0) {
                o0 o0Var = (o0) lVar;
                if (o0Var.V() == d0.t.a()) {
                    o0Var.Y(null);
                    return lVar;
                }
            }
            if (lVar instanceof p0) {
                p0 p0Var = (p0) lVar;
                if (p0Var.C() == d0.t.a()) {
                    p0Var.F(null);
                    return lVar;
                }
            }
            l lVarJ = v.J(lVar, null, false, 6, null);
            lVarJ.l();
            return lVarJ;
        }

        public final void f() {
            v.M().o();
        }

        public final Object g(u3.l lVar, u3.l lVar2, u3.a aVar) {
            l o0Var;
            if (lVar == null && lVar2 == null) {
                return aVar.a();
            }
            l lVar3 = (l) v.f2118c.a();
            if (lVar3 instanceof o0) {
                o0 o0Var2 = (o0) lVar3;
                if (o0Var2.V() == d0.t.a()) {
                    u3.l lVarH = o0Var2.g();
                    u3.l lVarK = o0Var2.k();
                    try {
                        ((o0) lVar3).Y(v.Q(lVar, lVarH, false, 4, null));
                        ((o0) lVar3).Z(v.S(lVar2, lVarK));
                        return aVar.a();
                    } finally {
                        o0Var2.Y(lVarH);
                        o0Var2.Z(lVarK);
                    }
                }
            }
            if (lVar3 == null || (lVar3 instanceof d)) {
                o0Var = new o0(lVar3 instanceof d ? (d) lVar3 : null, lVar, lVar2, true, false);
            } else {
                if (lVar == null) {
                    return aVar.a();
                }
                o0Var = lVar3.x(lVar);
            }
            try {
                l lVarL = o0Var.l();
                try {
                    Object objA = aVar.a();
                    o0Var.s(lVarL);
                    o0Var.d();
                    return objA;
                } catch (Throwable th) {
                    o0Var.s(lVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                o0Var.d();
                throw th2;
            }
        }

        public final g h(final u3.p pVar) {
            v.F(v.f2116a);
            synchronized (v.O()) {
                v.f2124i = j3.q.U(v.f2124i, pVar);
                i3.x xVar = i3.x.f2830a;
            }
            return new g() { // from class: f0.k
                @Override // f0.g
                public final void a() {
                    l.a.i(pVar);
                }
            };
        }

        public final g j(final u3.l lVar) {
            synchronized (v.O()) {
                v.f2125j = j3.q.U(v.f2125j, lVar);
                i3.x xVar = i3.x.f2830a;
            }
            v.G();
            return new g() { // from class: f0.j
                @Override // f0.g
                public final void a() {
                    l.a.k(lVar);
                }
            };
        }

        public final void l(l lVar, l lVar2, u3.l lVar3) {
            if (lVar != lVar2) {
                lVar2.s(lVar);
                lVar2.d();
            } else if (lVar instanceof o0) {
                ((o0) lVar).Y(lVar3);
            } else {
                if (lVar instanceof p0) {
                    ((p0) lVar).F(lVar3);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + lVar).toString());
            }
        }

        public final void m() {
            boolean zI;
            synchronized (v.O()) {
                zI = v.f2126k.I();
            }
            if (zI) {
                v.G();
            }
        }

        public final d n(u3.l lVar, u3.l lVar2) {
            d dVarR;
            l lVarM = v.M();
            d dVar = lVarM instanceof d ? (d) lVarM : null;
            if (dVar == null || (dVarR = dVar.R(lVar, lVar2)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return dVarR;
        }

        private a() {
        }
    }

    public /* synthetic */ l(long j5, p pVar, v3.h hVar) {
        this(j5, pVar);
    }

    public final void b() {
        synchronized (v.O()) {
            c();
            r();
            i3.x xVar = i3.x.f2830a;
        }
    }

    public void c() {
        v.f2120e = v.f2120e.k(i());
    }

    public void d() {
        this.f2067c = true;
        synchronized (v.O()) {
            q();
            i3.x xVar = i3.x.f2830a;
        }
    }

    public final boolean e() {
        return this.f2067c;
    }

    public p f() {
        return this.f2065a;
    }

    public abstract u3.l g();

    public abstract boolean h();

    public long i() {
        return this.f2066b;
    }

    public int j() {
        return 0;
    }

    public abstract u3.l k();

    public l l() {
        l lVar = (l) v.f2118c.a();
        v.f2118c.b(this);
        return lVar;
    }

    public abstract void m(l lVar);

    public abstract void n(l lVar);

    public abstract void o();

    public abstract void p(k0 k0Var);

    public final void q() {
        int i5 = this.f2068d;
        if (i5 >= 0) {
            v.f0(i5);
            this.f2068d = -1;
        }
    }

    public void r() {
        q();
    }

    public void s(l lVar) {
        v.f2118c.b(lVar);
    }

    public final void t(boolean z4) {
        this.f2067c = z4;
    }

    public void u(p pVar) {
        this.f2065a = pVar;
    }

    public void v(long j5) {
        this.f2066b = j5;
    }

    public void w(int i5) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract l x(u3.l lVar);

    public final int y() {
        int i5 = this.f2068d;
        this.f2068d = -1;
        return i5;
    }

    public final void z() {
        if (this.f2067c) {
            o2.a("Cannot use a disposed snapshot");
        }
    }

    private l(long j5, p pVar) {
        this.f2065a = pVar;
        this.f2066b = j5;
        this.f2068d = j5 != v.f2117b ? v.k0(j5, f()) : -1;
    }
}
