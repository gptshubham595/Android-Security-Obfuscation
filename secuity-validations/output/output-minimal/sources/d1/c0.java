package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 extends a1 {

    /* renamed from: m0, reason: collision with root package name */
    public static final a f1610m0 = new a(null);

    /* renamed from: n0, reason: collision with root package name */
    private static final p0.k1 f1611n0;

    /* renamed from: i0, reason: collision with root package name */
    private b0 f1612i0;

    /* renamed from: j0, reason: collision with root package name */
    private y1.b f1613j0;

    /* renamed from: k0, reason: collision with root package name */
    private q0 f1614k0;

    /* renamed from: l0, reason: collision with root package name */
    private androidx.compose.ui.layout.b f1615l0;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class b extends q0 {
        public b() {
            super(c0.this);
        }

        @Override // b1.o
        public androidx.compose.ui.layout.l F(long j5) {
            c0 c0Var = c0.this;
            N0(j5);
            c0Var.g3(y1.b.a(j5));
            b0 b0VarC3 = c0Var.c3();
            q0 q0VarB2 = c0Var.d3().b2();
            v3.n.b(q0VarB2);
            I1(b0VarC3.W(this, q0VarB2, j5));
            return this;
        }

        @Override // d1.p0
        public int U0(b1.a aVar) {
            int iB = d0.b(this, aVar);
            z1().u(aVar, iB);
            return iB;
        }
    }

    static {
        p0.k1 k1VarA = p0.k0.a();
        k1VarA.C(p0.x0.f4075b.b());
        k1VarA.H(1.0f);
        k1VarA.A(p0.l1.f4033a.b());
        f1611n0 = k1VarA;
    }

    public c0(g0 g0Var, b0 b0Var) {
        super(g0Var);
        this.f1612i0 = b0Var;
        androidx.compose.ui.layout.b bVar = null;
        this.f1614k0 = g0Var.i0() != null ? new b() : null;
        if ((b0Var.X().X0() & c1.a(512)) != 0) {
            v3.n.c(b0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            e.b.a(b0Var);
            bVar = new androidx.compose.ui.layout.b(this, null);
        }
        this.f1615l0 = bVar;
    }

    private final void e3() {
        if (o1()) {
            return;
        }
        B2();
        androidx.compose.ui.layout.b bVar = this.f1615l0;
        if (bVar == null) {
            f1().A();
            d3().L2(false);
            return;
        }
        bVar.d();
        h1();
        q0 q0VarB2 = b2();
        v3.n.b(q0VarB2);
        q0VarB2.C1();
        throw null;
    }

    @Override // b1.o
    public androidx.compose.ui.layout.l F(long j5) {
        if (X1()) {
            y1.b bVar = this.f1613j0;
            if (bVar == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j5 = bVar.q();
        }
        N0(j5);
        androidx.compose.ui.layout.b bVar2 = this.f1615l0;
        if (bVar2 == null) {
            M2(c3().W(this, d3(), j5));
            A2();
            return this;
        }
        bVar2.d();
        bVar2.w();
        throw null;
    }

    @Override // d1.a1
    public void F2(p0.q0 q0Var, s0.c cVar) {
        a1 a1VarH2;
        d3().N1(q0Var, cVar);
        if (!k0.b(e1()).getShowLayoutBounds() || (a1VarH2 = h2()) == null) {
            return;
        }
        if (y1.q.e(d0(), a1VarH2.d0()) && y1.m.f(a1VarH2.i1(), y1.m.f6131b.b())) {
            return;
        }
        O1(q0Var, f1611n0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.a1, androidx.compose.ui.layout.l
    public void G0(long j5, float f5, s0.c cVar) {
        super.G0(j5, f5, cVar);
        e3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.a1, androidx.compose.ui.layout.l
    public void I0(long j5, float f5, u3.l lVar) {
        super.I0(j5, f5, lVar);
        e3();
    }

    @Override // d1.a1
    public void Q1() {
        if (b2() == null) {
            h3(new b());
        }
    }

    @Override // d1.p0
    public int U0(b1.a aVar) {
        q0 q0VarB2 = b2();
        return q0VarB2 != null ? q0VarB2.y1(aVar) : d0.b(this, aVar);
    }

    @Override // d1.a1
    public q0 b2() {
        return this.f1614k0;
    }

    public final b0 c3() {
        return this.f1612i0;
    }

    public final a1 d3() {
        a1 a1VarH2 = h2();
        v3.n.b(a1VarH2);
        return a1VarH2;
    }

    public final void f3(b0 b0Var) {
        if (!v3.n.a(b0Var, this.f1612i0)) {
            k.c cVarX = b0Var.X();
            if ((cVarX.X0() & c1.a(512)) != 0) {
                v3.n.c(b0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                e.b.a(b0Var);
                androidx.compose.ui.layout.b bVar = this.f1615l0;
                if (bVar != null) {
                    e.b.a(b0Var);
                    bVar.z(null);
                } else {
                    e.b.a(b0Var);
                    bVar = new androidx.compose.ui.layout.b(this, null);
                }
                this.f1615l0 = bVar;
            } else {
                this.f1615l0 = null;
            }
        }
        this.f1612i0 = b0Var;
    }

    @Override // d1.a1
    public k.c g2() {
        return this.f1612i0.X();
    }

    public final void g3(y1.b bVar) {
        this.f1613j0 = bVar;
    }

    protected void h3(q0 q0Var) {
        this.f1614k0 = q0Var;
    }
}
