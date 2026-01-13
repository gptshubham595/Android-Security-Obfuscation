package d1;

import androidx.compose.ui.layout.l;
import d1.g0;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r0 extends androidx.compose.ui.layout.l implements b1.o, d1.b, v0 {
    private float B;
    private u3.l C;
    private s0.c D;
    private boolean I;
    private boolean L;
    private boolean M;

    /* renamed from: r, reason: collision with root package name */
    private final l0 f1771r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1772s;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1776w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1777x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1778y;

    /* renamed from: z, reason: collision with root package name */
    private y1.b f1779z;

    /* renamed from: t, reason: collision with root package name */
    private int f1773t = Integer.MAX_VALUE;

    /* renamed from: u, reason: collision with root package name */
    private int f1774u = Integer.MAX_VALUE;

    /* renamed from: v, reason: collision with root package name */
    private g0.g f1775v = g0.g.f1677o;
    private long A = y1.m.f6131b.b();
    private a E = a.f1782o;
    private final d1.a F = new o0(this);
    private final x.c G = new x.c(new r0[16], 0);
    private boolean H = true;
    private boolean J = true;
    private Object K = g1().K();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: m, reason: collision with root package name */
        public static final a f1780m = new a("IsPlacedInLookahead", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final a f1781n = new a("IsPlacedInApproach", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final a f1782o = new a("IsNotPlaced", 2);

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ a[] f1783p;

        /* renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ p3.a f1784q;

        static {
            a[] aVarArrA = a();
            f1783p = aVarArrA;
            f1784q = p3.b.a(aVarArrA);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f1780m, f1781n, f1782o};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f1783p.clone();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1785a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1786b;

        static {
            int[] iArr = new int[g0.e.values().length];
            try {
                iArr[g0.e.f1668n.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g0.e.f1667m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g0.e.f1669o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g0.e.f1670p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1785a = iArr;
            int[] iArr2 = new int[g0.g.values().length];
            try {
                iArr2[g0.g.f1675m.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[g0.g.f1676n.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f1786b = iArr2;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ q0 f1788o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final a f1789n = new a();

            a() {
                super(1);
            }

            public final void c(d1.b bVar) {
                bVar.z().t(false);
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((d1.b) obj);
                return i3.x.f2830a;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final b f1790n = new b();

            b() {
                super(1);
            }

            public final void c(d1.b bVar) {
                bVar.z().q(bVar.z().l());
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((d1.b) obj);
                return i3.x.f2830a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(q0 q0Var) {
            super(0);
            this.f1788o = q0Var;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            r0.this.X0();
            r0.this.b0(a.f1789n);
            q0 q0VarB2 = r0.this.Q().b2();
            if (q0VarB2 != null) {
                boolean zN1 = q0VarB2.n1();
                List listO = r0.this.c1().O();
                int size = listO.size();
                for (int i5 = 0; i5 < size; i5++) {
                    q0 q0VarB22 = ((g0) listO.get(i5)).t0().b2();
                    if (q0VarB22 != null) {
                        q0VarB22.t1(zN1);
                    }
                }
            }
            this.f1788o.f1().A();
            q0 q0VarB23 = r0.this.Q().b2();
            if (q0VarB23 != null) {
                q0VarB23.n1();
                List listO2 = r0.this.c1().O();
                int size2 = listO2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    q0 q0VarB24 = ((g0) listO2.get(i6)).t0().b2();
                    if (q0VarB24 != null) {
                        q0VarB24.t1(false);
                    }
                }
            }
            r0.this.W0();
            r0.this.b0(b.f1790n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ long f1792o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j5) {
            super(0);
            this.f1792o = j5;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            q0 q0VarB2 = r0.this.j1().b2();
            v3.n.b(q0VarB2);
            q0VarB2.F(this.f1792o);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ k1 f1794o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f1795p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(k1 k1Var, long j5) {
            super(0);
            this.f1794o = k1Var;
            this.f1795p = j5;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            q0 q0VarB2;
            l.a aVarH1 = null;
            if (m0.a(r0.this.c1()) || r0.this.f1771r.h()) {
                a1 a1VarI2 = r0.this.j1().i2();
                if (a1VarI2 != null) {
                    aVarH1 = a1VarI2.h1();
                }
            } else {
                a1 a1VarI22 = r0.this.j1().i2();
                if (a1VarI22 != null && (q0VarB2 = a1VarI22.b2()) != null) {
                    aVarH1 = q0VarB2.h1();
                }
            }
            if (aVarH1 == null) {
                aVarH1 = this.f1794o.getPlacementScope();
            }
            r0 r0Var = r0.this;
            long j5 = this.f1795p;
            q0 q0VarB22 = r0Var.j1().b2();
            v3.n.b(q0VarB22);
            l.a.N(aVarH1, q0VarB22, j5, 0.0f, 2, null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final f f1796n = new f();

        f() {
            super(1);
        }

        public final void c(d1.b bVar) {
            bVar.z().u(false);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((d1.b) obj);
            return i3.x.f2830a;
        }
    }

    public r0(l0 l0Var) {
        this.f1771r = l0Var;
    }

    private final void A1(boolean z4) {
        this.f1771r.U(z4);
    }

    private final void B1(boolean z4) {
        this.f1771r.V(z4);
    }

    private final void C1(g0.e eVar) {
        this.f1771r.R(eVar);
    }

    private final void D1(boolean z4) {
        this.f1771r.W(z4);
    }

    private final void H1(g0 g0Var) {
        g0.g gVar;
        g0 g0VarX0 = g0Var.x0();
        if (g0VarX0 == null) {
            this.f1775v = g0.g.f1677o;
            return;
        }
        if (!(this.f1775v == g0.g.f1677o || g0Var.L())) {
            a1.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i5 = b.f1785a[g0VarX0.e0().ordinal()];
        if (i5 == 1 || i5 == 2) {
            gVar = g0.g.f1675m;
        } else {
            if (i5 != 3 && i5 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + g0VarX0.e0());
            }
            gVar = g0.g.f1676n;
        }
        this.f1775v = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W0() {
        x.c cVarF0 = c1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            r0 r0VarU = ((g0) objArr[i5]).c0().u();
            v3.n.b(r0VarU);
            int i6 = r0VarU.f1773t;
            int i7 = r0VarU.f1774u;
            if (i6 != i7 && i7 == Integer.MAX_VALUE) {
                r0VarU.o1(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X0() {
        this.f1771r.X(0);
        x.c cVarF0 = c1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            r0 r0VarU = ((g0) objArr[i5]).c0().u();
            v3.n.b(r0VarU);
            r0VarU.f1773t = r0VarU.f1774u;
            r0VarU.f1774u = Integer.MAX_VALUE;
            if (r0VarU.f1775v == g0.g.f1676n) {
                r0VarU.f1775v = g0.g.f1677o;
            }
        }
    }

    private final boolean Z0() {
        return this.f1771r.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0 c1() {
        return this.f1771r.l();
    }

    private final boolean d1() {
        return this.f1771r.r();
    }

    private final boolean e1() {
        return this.f1771r.s();
    }

    private final g0.e f1() {
        return this.f1771r.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a1 j1() {
        return this.f1771r.z();
    }

    private final void p1() {
        a aVar = this.E;
        if (Z0()) {
            this.E = a.f1781n;
        } else {
            this.E = a.f1780m;
        }
        if (aVar != a.f1780m && this.f1771r.t()) {
            g0.t1(c1(), true, false, false, 6, null);
        }
        x.c cVarF0 = c1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            r0 r0VarH0 = g0Var.h0();
            if (r0VarH0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (r0VarH0.f1774u != Integer.MAX_VALUE) {
                r0VarH0.p1();
                g0Var.y1(g0Var);
            }
        }
    }

    private final void s1() {
        x.c cVarF0 = c1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.g0() && g0Var.o0() == g0.g.f1675m) {
                r0 r0VarU = g0Var.c0().u();
                v3.n.b(r0VarU);
                y1.b bVarK = g0Var.c0().k();
                v3.n.b(bVarK);
                if (r0VarU.x1(bVarK.q())) {
                    g0.t1(c1(), false, false, false, 7, null);
                }
            }
        }
    }

    private final void w1(long j5, float f5, u3.l lVar, s0.c cVar) throws Throwable {
        g0 g0VarC1 = c1();
        try {
            g0 g0VarX0 = c1().x0();
            g0.e eVarE0 = g0VarX0 != null ? g0VarX0.e0() : null;
            g0.e eVar = g0.e.f1670p;
            if (eVarE0 == eVar) {
                this.f1771r.Q(false);
            }
            if (c1().x()) {
                a1.a.a("place is called on a deactivated node");
            }
            C1(eVar);
            this.f1777x = true;
            this.M = false;
            if (!y1.m.f(j5, this.A)) {
                if (this.f1771r.p() || this.f1771r.q()) {
                    A1(true);
                }
                q1();
            }
            k1 k1VarB = k0.b(c1());
            if (d1() || !v()) {
                this.f1771r.S(false);
                z().r(false);
                m1.c(k1VarB.getSnapshotObserver(), c1(), false, new e(k1VarB, j5), 2, null);
            } else {
                q0 q0VarB2 = j1().b2();
                v3.n.b(q0VarB2);
                q0VarB2.F1(j5);
                u1();
            }
            this.A = j5;
            this.B = f5;
            this.C = lVar;
            this.D = cVar;
            C1(g0.e.f1671q);
            i3.x xVar = i3.x.f2830a;
        } catch (Throwable th) {
            g0VarC1.B1(th);
            throw new i3.f();
        }
    }

    public final void E1(g0.g gVar) {
        this.f1775v = gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // b1.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.l F(long r4) throws java.lang.Throwable {
        /*
            r3 = this;
            d1.g0 r0 = r3.c1()
            d1.g0 r0 = r0.x0()
            r1 = 0
            if (r0 == 0) goto L10
            d1.g0$e r0 = r0.e0()
            goto L11
        L10:
            r0 = r1
        L11:
            d1.g0$e r2 = d1.g0.e.f1668n
            if (r0 == r2) goto L27
            d1.g0 r0 = r3.c1()
            d1.g0 r0 = r0.x0()
            if (r0 == 0) goto L23
            d1.g0$e r1 = r0.e0()
        L23:
            d1.g0$e r0 = d1.g0.e.f1670p
            if (r1 != r0) goto L2d
        L27:
            d1.l0 r0 = r3.f1771r
            r1 = 0
            r0.P(r1)
        L2d:
            d1.g0 r0 = r3.c1()
            r3.H1(r0)
            d1.g0 r0 = r3.c1()
            d1.g0$g r0 = r0.a0()
            d1.g0$g r1 = d1.g0.g.f1677o
            if (r0 != r1) goto L47
            d1.g0 r0 = r3.c1()
            r0.B()
        L47:
            r3.x1(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.r0.F(long):androidx.compose.ui.layout.l");
    }

    public final void F1(int i5) {
        this.f1774u = i5;
    }

    @Override // d1.b
    public Map G() {
        if (!this.f1776w) {
            if (f1() == g0.e.f1668n) {
                z().s(true);
                if (z().g()) {
                    this.f1771r.E();
                }
            } else {
                z().r(true);
            }
        }
        q0 q0VarB2 = Q().b2();
        if (q0VarB2 != null) {
            q0VarB2.t1(true);
        }
        X();
        q0 q0VarB22 = Q().b2();
        if (q0VarB22 != null) {
            q0VarB22.t1(false);
        }
        return z().h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void G0(long j5, float f5, s0.c cVar) throws Throwable {
        w1(j5, f5, null, cVar);
    }

    public void G1(boolean z4) {
        this.L = z4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public void I0(long j5, float f5, u3.l lVar) throws Throwable {
        w1(j5, f5, lVar, null);
    }

    public final boolean I1() {
        if (K() == null) {
            q0 q0VarB2 = j1().b2();
            v3.n.b(q0VarB2);
            if (q0VarB2.K() == null) {
                return false;
            }
        }
        if (!this.J) {
            return false;
        }
        this.J = false;
        q0 q0VarB22 = j1().b2();
        v3.n.b(q0VarB22);
        this.K = q0VarB22.K();
        return true;
    }

    @Override // b1.g
    public Object K() {
        return this.K;
    }

    @Override // d1.v0
    public void N(boolean z4) {
        q0 q0VarB2;
        q0 q0VarB22 = j1().b2();
        if (!v3.n.a(Boolean.valueOf(z4), q0VarB22 != null ? Boolean.valueOf(q0VarB22.m1()) : null) && (q0VarB2 = j1().b2()) != null) {
            q0VarB2.s1(z4);
        }
        G1(z4);
    }

    @Override // d1.b
    public a1 Q() {
        return c1().X();
    }

    @Override // d1.b
    public d1.b W() {
        l0 l0VarC0;
        g0 g0VarX0 = c1().x0();
        if (g0VarX0 == null || (l0VarC0 = g0VarX0.c0()) == null) {
            return null;
        }
        return l0VarC0.o();
    }

    @Override // d1.b
    public void X() {
        this.I = true;
        z().o();
        if (d1()) {
            s1();
        }
        q0 q0VarB2 = Q().b2();
        v3.n.b(q0VarB2);
        if (e1() || (!this.f1776w && !q0VarB2.n1() && d1())) {
            A1(false);
            g0.e eVarF1 = f1();
            C1(g0.e.f1670p);
            k1 k1VarB = k0.b(c1());
            this.f1771r.T(false);
            m1.e(k1VarB.getSnapshotObserver(), c1(), false, new c(q0VarB2), 2, null);
            C1(eVarF1);
            if (this.f1771r.q() && q0VarB2.n1()) {
                requestLayout();
            }
            B1(false);
        }
        if (z().l()) {
            z().q(true);
        }
        if (z().g() && z().k()) {
            z().n();
        }
        this.I = false;
    }

    public final List Y0() {
        c1().O();
        if (!this.H) {
            return this.G.g();
        }
        g0 g0VarC1 = c1();
        x.c cVar = this.G;
        x.c cVarF0 = g0VarC1.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (cVar.k() <= i5) {
                r0 r0VarU = g0Var.c0().u();
                v3.n.b(r0VarU);
                cVar.b(r0VarU);
            } else {
                r0 r0VarU2 = g0Var.c0().u();
                v3.n.b(r0VarU2);
                cVar.t(i5, r0VarU2);
            }
        }
        cVar.q(g0VarC1.O().size(), cVar.k());
        this.H = false;
        return this.G.g();
    }

    public final y1.b a1() {
        return this.f1779z;
    }

    @Override // d1.b
    public void b0(u3.l lVar) {
        x.c cVarF0 = c1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            d1.b bVarO = ((g0) objArr[i5]).c0().o();
            v3.n.b(bVarO);
            lVar.i(bVarO);
        }
    }

    public final boolean b1() {
        return this.I;
    }

    public final t0 g1() {
        return this.f1771r.v();
    }

    public final g0.g h1() {
        return this.f1775v;
    }

    @Override // d1.b
    public void i0() {
        g0.t1(c1(), false, false, false, 7, null);
    }

    public final boolean i1() {
        if (m0.a(c1())) {
            return true;
        }
        if (this.E == a.f1782o && !this.f1771r.g()) {
            this.f1771r.Q(true);
        }
        return Z0();
    }

    public final boolean k1() {
        return this.f1777x;
    }

    public final void l1(boolean z4) {
        g0 g0Var;
        g0 g0VarX0 = c1().x0();
        g0.g gVarA0 = c1().a0();
        if (g0VarX0 == null || gVarA0 == g0.g.f1677o) {
            return;
        }
        do {
            g0Var = g0VarX0;
            if (g0Var.a0() != gVarA0) {
                break;
            } else {
                g0VarX0 = g0Var.x0();
            }
        } while (g0VarX0 != null);
        int i5 = b.f1786b[gVarA0.ordinal()];
        if (i5 == 1) {
            if (g0Var.i0() != null) {
                g0.t1(g0Var, z4, false, false, 6, null);
                return;
            } else {
                g0.x1(g0Var, z4, false, false, 6, null);
                return;
            }
        }
        if (i5 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (g0Var.i0() != null) {
            g0Var.q1(z4);
        } else {
            g0Var.u1(z4);
        }
    }

    public final void m1() {
        this.J = true;
    }

    public final void n1() {
        A1(true);
        B1(true);
    }

    public final void o1(boolean z4) {
        if (z4 && Z0()) {
            return;
        }
        if (z4 || Z0()) {
            this.E = a.f1782o;
            x.c cVarF0 = c1().F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                r0 r0VarU = ((g0) objArr[i5]).c0().u();
                v3.n.b(r0VarU);
                r0VarU.o1(true);
            }
        }
    }

    public final void q1() {
        if (this.f1771r.d() > 0) {
            x.c cVarF0 = c1().F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                g0 g0Var = (g0) objArr[i5];
                l0 l0VarC0 = g0Var.c0();
                if ((l0VarC0.q() || l0VarC0.p()) && !l0VarC0.r()) {
                    g0.r1(g0Var, false, 1, null);
                }
                r0 r0VarU = l0VarC0.u();
                if (r0VarU != null) {
                    r0VarU.q1();
                }
            }
        }
    }

    public final void r1() {
        this.E = a.f1780m;
    }

    @Override // d1.b
    public void requestLayout() {
        g0.r1(c1(), false, 1, null);
    }

    public final void t1() {
        this.f1774u = Integer.MAX_VALUE;
        this.f1773t = Integer.MAX_VALUE;
        this.E = a.f1782o;
    }

    public final void u1() {
        this.M = true;
        g0 g0VarX0 = c1().x0();
        if ((this.E != a.f1780m && !Z0()) || (this.E != a.f1781n && Z0())) {
            p1();
            if (this.f1772s && g0VarX0 != null) {
                g0.r1(g0VarX0, false, 1, null);
            }
        }
        if (g0VarX0 == null) {
            this.f1774u = 0;
        } else if (!this.f1772s && (g0VarX0.e0() == g0.e.f1669o || g0VarX0.e0() == g0.e.f1670p)) {
            if (!(this.f1774u == Integer.MAX_VALUE)) {
                a1.a.b("Place was called on a node which was placed already");
            }
            this.f1774u = g0VarX0.c0().x();
            l0 l0VarC0 = g0VarX0.c0();
            l0VarC0.X(l0VarC0.x() + 1);
        }
        X();
    }

    @Override // d1.b
    public boolean v() {
        return this.E != a.f1782o;
    }

    public final void v1(long j5) {
        C1(g0.e.f1668n);
        D1(false);
        m1.g(k0.b(c1()).getSnapshotObserver(), c1(), false, new d(j5), 2, null);
        n1();
        if (m0.a(c1())) {
            g1().r1();
        } else {
            g1().s1();
        }
        C1(g0.e.f1671q);
    }

    public final boolean x1(long j5) throws Throwable {
        long jC;
        g0 g0VarC1 = c1();
        try {
            if (c1().x()) {
                a1.a.a("measure is called on a deactivated node");
            }
            g0 g0VarX0 = c1().x0();
            c1().C1(c1().L() || (g0VarX0 != null && g0VarX0.L()));
            if (!c1().g0()) {
                y1.b bVar = this.f1779z;
                if (bVar == null ? false : y1.b.f(bVar.q(), j5)) {
                    k1 k1VarW0 = c1().w0();
                    if (k1VarW0 != null) {
                        k1VarW0.m(c1(), true);
                    }
                    c1().A1();
                    return false;
                }
            }
            this.f1779z = y1.b.a(j5);
            N0(j5);
            z().s(false);
            b0(f.f1796n);
            if (this.f1778y) {
                jC = w0();
            } else {
                long j6 = Integer.MIN_VALUE;
                jC = y1.q.c((j6 & 4294967295L) | (j6 << 32));
            }
            this.f1778y = true;
            q0 q0VarB2 = j1().b2();
            if (!(q0VarB2 != null)) {
                a1.a.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.f1771r.J(j5);
            L0(y1.q.c((q0VarB2.s0() & 4294967295L) | (q0VarB2.C0() << 32)));
            return (((int) (jC >> 32)) == q0VarB2.C0() && ((int) (jC & 4294967295L)) == q0VarB2.s0()) ? false : true;
        } catch (Throwable th) {
            g0VarC1.B1(th);
            throw new i3.f();
        }
    }

    public final void y1() {
        r0 r0Var;
        g0 g0VarX0;
        try {
            this.f1772s = true;
            if (!this.f1777x) {
                a1.a.b("replace() called on item that was not placed");
            }
            this.M = false;
            boolean zV = v();
            r0Var = this;
            try {
                r0Var.w1(this.A, 0.0f, this.C, this.D);
                if (zV && !r0Var.M && (g0VarX0 = c1().x0()) != null) {
                    g0.r1(g0VarX0, false, 1, null);
                }
                r0Var.f1772s = false;
            } catch (Throwable th) {
                th = th;
                r0Var.f1772s = false;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r0Var = this;
        }
    }

    @Override // d1.b
    public d1.a z() {
        return this.F;
    }

    public final void z1(boolean z4) {
        this.H = z4;
    }
}
