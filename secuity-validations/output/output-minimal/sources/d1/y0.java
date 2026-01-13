package d1;

import i0.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    private final g0 f1859a;

    /* renamed from: b, reason: collision with root package name */
    private final c f1860b;

    /* renamed from: c, reason: collision with root package name */
    private final w f1861c;

    /* renamed from: d, reason: collision with root package name */
    private a1 f1862d;

    /* renamed from: e, reason: collision with root package name */
    private final k.c f1863e;

    /* renamed from: f, reason: collision with root package name */
    private k.c f1864f;

    /* renamed from: g, reason: collision with root package name */
    private x.c f1865g;

    /* renamed from: h, reason: collision with root package name */
    private x.c f1866h;

    /* renamed from: i, reason: collision with root package name */
    private final x.c f1867i;

    /* renamed from: j, reason: collision with root package name */
    private a f1868j;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements p {

        /* renamed from: a, reason: collision with root package name */
        private k.c f1869a;

        /* renamed from: b, reason: collision with root package name */
        private int f1870b;

        /* renamed from: c, reason: collision with root package name */
        private x.c f1871c;

        /* renamed from: d, reason: collision with root package name */
        private x.c f1872d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f1873e;

        public a(k.c cVar, int i5, x.c cVar2, x.c cVar3, boolean z4) {
            this.f1869a = cVar;
            this.f1870b = i5;
            this.f1871c = cVar2;
            this.f1872d = cVar3;
            this.f1873e = z4;
        }

        public final void a(x.c cVar) {
            this.f1872d = cVar;
        }

        @Override // d1.p
        public void b(int i5, int i6) {
            k.c cVarT0 = this.f1869a.T0();
            v3.n.b(cVarT0);
            y0.d(y0.this);
            if ((c1.a(2) & cVarT0.X0()) != 0) {
                a1 a1VarU0 = cVarT0.U0();
                v3.n.b(a1VarU0);
                a1 a1VarI2 = a1VarU0.i2();
                a1 a1VarH2 = a1VarU0.h2();
                v3.n.b(a1VarH2);
                if (a1VarI2 != null) {
                    a1VarI2.O2(a1VarH2);
                }
                a1VarH2.P2(a1VarI2);
                y0.this.v(this.f1869a, a1VarH2);
            }
            this.f1869a = y0.this.h(cVarT0);
        }

        @Override // d1.p
        public boolean c(int i5, int i6) {
            x.c cVar = this.f1871c;
            int i7 = this.f1870b;
            return z0.c((k.b) cVar.f5856m[i5 + i7], (k.b) this.f1872d.f5856m[i7 + i6]) != 0;
        }

        @Override // d1.p
        public void d(int i5, int i6) {
            k.c cVarT0 = this.f1869a.T0();
            v3.n.b(cVarT0);
            this.f1869a = cVarT0;
            x.c cVar = this.f1871c;
            int i7 = this.f1870b;
            k.b bVar = (k.b) cVar.f5856m[i5 + i7];
            k.b bVar2 = (k.b) this.f1872d.f5856m[i7 + i6];
            if (v3.n.a(bVar, bVar2)) {
                y0.d(y0.this);
            } else {
                y0.this.F(bVar, bVar2, this.f1869a);
                y0.d(y0.this);
            }
        }

        @Override // d1.p
        public void e(int i5) {
            int i6 = this.f1870b + i5;
            this.f1869a = y0.this.g((k.b) this.f1872d.f5856m[i6], this.f1869a);
            y0.d(y0.this);
            if (!this.f1873e) {
                this.f1869a.p1(true);
                return;
            }
            k.c cVarT0 = this.f1869a.T0();
            v3.n.b(cVarT0);
            a1 a1VarU0 = cVarT0.U0();
            v3.n.b(a1VarU0);
            b0 b0VarD = k.d(this.f1869a);
            if (b0VarD != null) {
                c0 c0Var = new c0(y0.this.m(), b0VarD);
                this.f1869a.v1(c0Var);
                y0.this.v(this.f1869a, c0Var);
                c0Var.P2(a1VarU0.i2());
                c0Var.O2(a1VarU0);
                a1VarU0.P2(c0Var);
            } else {
                this.f1869a.v1(a1VarU0);
            }
            this.f1869a.d1();
            this.f1869a.j1();
            d1.a(this.f1869a);
        }

        public final void f(x.c cVar) {
            this.f1871c = cVar;
        }

        public final void g(k.c cVar) {
            this.f1869a = cVar;
        }

        public final void h(int i5) {
            this.f1870b = i5;
        }

        public final void i(boolean z4) {
            this.f1873e = z4;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b {
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends k.c {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public y0(g0 g0Var) {
        this.f1859a = g0Var;
        c cVar = new c();
        cVar.l1(-1);
        this.f1860b = cVar;
        w wVar = new w(g0Var);
        this.f1861c = wVar;
        this.f1862d = wVar;
        y1 y1VarB3 = wVar.g2();
        this.f1863e = y1VarB3;
        this.f1864f = y1VarB3;
        this.f1867i = new x.c(new i0.k[16], 0);
    }

    private final void A(int i5, x.c cVar, x.c cVar2, k.c cVar3, boolean z4) {
        x0.e(cVar.k() - i5, cVar2.k() - i5, j(cVar3, i5, cVar, cVar2, z4));
        B();
    }

    private final void B() {
        int iX0 = 0;
        for (k.c cVarZ0 = this.f1863e.Z0(); cVarZ0 != null && cVarZ0 != this.f1860b; cVarZ0 = cVarZ0.Z0()) {
            iX0 |= cVarZ0.X0();
            cVarZ0.l1(iX0);
        }
    }

    private final k.c D(k.c cVar) {
        if (!(cVar == this.f1860b)) {
            a1.a.b("trimChain called on already trimmed chain");
        }
        k.c cVarT0 = this.f1860b.T0();
        if (cVarT0 == null) {
            cVarT0 = this.f1863e;
        }
        cVarT0.s1(null);
        this.f1860b.n1(null);
        this.f1860b.l1(-1);
        this.f1860b.v1(null);
        if (!(cVarT0 != this.f1860b)) {
            a1.a.b("trimChain did not update the head");
        }
        return cVarT0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(k.b bVar, k.b bVar2, k.c cVar) {
        if ((bVar instanceof u0) && (bVar2 instanceof u0)) {
            z0.e((u0) bVar2, cVar);
            if (cVar.c1()) {
                d1.e(cVar);
                return;
            } else {
                cVar.t1(true);
                return;
            }
        }
        if (!(cVar instanceof d1.c)) {
            a1.a.b("Unknown Modifier.Node type");
            return;
        }
        ((d1.c) cVar).z1(bVar2);
        if (cVar.c1()) {
            d1.e(cVar);
        } else {
            cVar.t1(true);
        }
    }

    public static final /* synthetic */ b d(y0 y0Var) {
        y0Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k.c g(k.b bVar, k.c cVar) {
        k.c cVar2;
        if (bVar instanceof u0) {
            cVar2 = ((u0) bVar).f();
            cVar2.q1(d1.h(cVar2));
        } else {
            cVar2 = new d1.c(bVar);
        }
        if (cVar2.c1()) {
            a1.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVar2.p1(true);
        return q(cVar2, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k.c h(k.c cVar) {
        if (cVar.c1()) {
            d1.d(cVar);
            cVar.k1();
            cVar.e1();
        }
        return w(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i() {
        return this.f1864f.S0();
    }

    private final a j(k.c cVar, int i5, x.c cVar2, x.c cVar3, boolean z4) {
        a aVar = this.f1868j;
        if (aVar == null) {
            a aVar2 = new a(cVar, i5, cVar2, cVar3, z4);
            this.f1868j = aVar2;
            return aVar2;
        }
        aVar.g(cVar);
        aVar.h(i5);
        aVar.f(cVar2);
        aVar.a(cVar3);
        aVar.i(z4);
        return aVar;
    }

    private final k.c q(k.c cVar, k.c cVar2) {
        k.c cVarT0 = cVar2.T0();
        if (cVarT0 != null) {
            cVarT0.s1(cVar);
            cVar.n1(cVarT0);
        }
        cVar2.n1(cVar);
        cVar.s1(cVar2);
        return cVar;
    }

    private final k.c u() {
        if (!(this.f1864f != this.f1860b)) {
            a1.a.b("padChain called on already padded chain");
        }
        k.c cVar = this.f1864f;
        cVar.s1(this.f1860b);
        this.f1860b.n1(cVar);
        return this.f1860b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(k.c cVar, a1 a1Var) {
        for (k.c cVarZ0 = cVar.Z0(); cVarZ0 != null; cVarZ0 = cVarZ0.Z0()) {
            if (cVarZ0 == this.f1860b) {
                g0 g0VarX0 = this.f1859a.x0();
                a1Var.P2(g0VarX0 != null ? g0VarX0.X() : null);
                this.f1862d = a1Var;
                return;
            } else {
                if ((c1.a(2) & cVarZ0.X0()) != 0) {
                    return;
                }
                cVarZ0.v1(a1Var);
            }
        }
    }

    private final k.c w(k.c cVar) {
        k.c cVarT0 = cVar.T0();
        k.c cVarZ0 = cVar.Z0();
        if (cVarT0 != null) {
            cVarT0.s1(cVarZ0);
            cVar.n1(null);
        }
        if (cVarZ0 != null) {
            cVarZ0.n1(cVarT0);
            cVar.s1(null);
        }
        v3.n.b(cVarZ0);
        return cVarZ0;
    }

    public final void C() {
        a1 c0Var;
        a1 a1Var = this.f1861c;
        for (k.c cVarZ0 = this.f1863e.Z0(); cVarZ0 != null; cVarZ0 = cVarZ0.Z0()) {
            b0 b0VarD = k.d(cVarZ0);
            if (b0VarD != null) {
                if (cVarZ0.U0() != null) {
                    a1 a1VarU0 = cVarZ0.U0();
                    v3.n.c(a1VarU0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    c0Var = (c0) a1VarU0;
                    b0 b0VarC3 = c0Var.c3();
                    c0Var.f3(b0VarD);
                    if (b0VarC3 != cVarZ0) {
                        c0Var.x2();
                    }
                } else {
                    c0Var = new c0(this.f1859a, b0VarD);
                    cVarZ0.v1(c0Var);
                }
                a1Var.P2(c0Var);
                c0Var.O2(a1Var);
                a1Var = c0Var;
            } else {
                cVarZ0.v1(a1Var);
            }
        }
        g0 g0VarX0 = this.f1859a.x0();
        a1Var.P2(g0VarX0 != null ? g0VarX0.X() : null);
        this.f1862d = a1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (r6 >= r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r7 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r9 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        r5 = r13;
        r5.A(r6, r7, r8, r9, !r13.f1859a.K());
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        a1.a.c("structuralUpdate requires a non-null tail");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        throw new i3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        a1.a.c("expected prior modifier list to be non-empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
    
        throw new i3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
    
        r5 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E(i0.k r14) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.y0.E(i0.k):void");
    }

    public final k.c k() {
        return this.f1864f;
    }

    public final w l() {
        return this.f1861c;
    }

    public final g0 m() {
        return this.f1859a;
    }

    public final a1 n() {
        return this.f1862d;
    }

    public final k.c o() {
        return this.f1863e;
    }

    public final boolean p(int i5) {
        return (i5 & i()) != 0;
    }

    public final boolean r() {
        return this.f1860b.T0() != null;
    }

    public final void s() {
        for (k.c cVarK = k(); cVarK != null; cVarK = cVarK.T0()) {
            cVarK.d1();
        }
    }

    public final void t() {
        for (k.c cVarO = o(); cVarO != null; cVarO = cVarO.Z0()) {
            if (cVarO.c1()) {
                cVarO.e1();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (this.f1864f == this.f1863e) {
            sb.append("]");
        } else {
            k.c cVarK = k();
            while (true) {
                if (cVarK == null || cVarK == o()) {
                    break;
                }
                sb.append(String.valueOf(cVarK));
                if (cVarK.T0() == this.f1863e) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                cVarK = cVarK.T0();
            }
        }
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }

    public final void x() {
        for (k.c cVarO = o(); cVarO != null; cVarO = cVarO.Z0()) {
            if (cVarO.c1()) {
                cVarO.i1();
            }
        }
        z();
        t();
    }

    public final void y() {
        for (k.c cVarK = k(); cVarK != null; cVarK = cVarK.T0()) {
            cVarK.j1();
            if (cVarK.W0()) {
                d1.a(cVarK);
            }
            if (cVarK.b1()) {
                d1.e(cVarK);
            }
            cVarK.p1(false);
            cVarK.t1(false);
        }
    }

    public final void z() {
        for (k.c cVarO = o(); cVarO != null; cVarO = cVarO.Z0()) {
            if (cVarO.c1()) {
                cVarO.k1();
            }
        }
    }
}
