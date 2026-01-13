package d1;

import androidx.compose.ui.layout.l;
import d1.g0;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p0 extends androidx.compose.ui.layout.l implements androidx.compose.ui.layout.i, v0 {
    public static final b A = new b(null);
    private static final u3.l B = a.f1754n;

    /* renamed from: r, reason: collision with root package name */
    private c f1745r;

    /* renamed from: s, reason: collision with root package name */
    private u3.l f1746s;

    /* renamed from: t, reason: collision with root package name */
    private p1 f1747t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1748u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1749v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1750w;

    /* renamed from: x, reason: collision with root package name */
    private final l.a f1751x = androidx.compose.ui.layout.m.a(this);

    /* renamed from: y, reason: collision with root package name */
    private t1 f1752y;

    /* renamed from: z, reason: collision with root package name */
    private i.m0 f1753z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final a f1754n = new a();

        a() {
            super(1);
        }

        public final void c(p1 p1Var) {
            if (p1Var.T()) {
                p1Var.a().X0(p1Var);
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((p1) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class c implements b1.r {

        /* renamed from: m, reason: collision with root package name */
        private boolean f1755m;

        /* renamed from: n, reason: collision with root package name */
        private long f1756n = y1.m.f6131b.a();

        /* renamed from: o, reason: collision with root package name */
        private long f1757o = y1.q.f6141b.a();

        public c() {
        }

        public final void F(long j5) {
            this.f1756n = j5;
        }

        public final void G(long j5) {
            this.f1757o = j5;
        }

        @Override // y1.k
        public float J() {
            return p0.this.J();
        }

        public final boolean d() {
            return this.f1755m;
        }

        @Override // y1.d
        public float getDensity() {
            return p0.this.getDensity();
        }

        @Override // b1.r
        public b1.i s() {
            this.f1755m = true;
            b1.i iVarS = p0.this.s();
            if (y1.m.f(this.f1756n, y1.m.f6131b.a())) {
                this.f1756n = y1.n.d(b1.j.f(iVarS));
                this.f1757o = iVarS.d0();
            }
            p0.this.e1().c0().H();
            return iVarS;
        }

        public final long v() {
            return this.f1756n;
        }

        public final long w() {
            return this.f1757o;
        }

        @Override // b1.r
        public void y0(androidx.compose.ui.layout.r rVar, float f5) {
            p0.this.q1(rVar, f5);
        }

        public final void z(boolean z4) {
            this.f1755m = z4;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ long f1760o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f1761p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ p1 f1762q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j5, long j6, p1 p1Var) {
            super(0);
            this.f1760o = j5;
            this.f1761p = j6;
            this.f1762q = p1Var;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            p0.this.j1().z(false);
            p0.this.j1().F(this.f1760o);
            p0.this.j1().G(this.f1761p);
            u3.l lVarB = this.f1762q.b().B();
            if (lVarB != null) {
                lVarB.i(p0.this.j1());
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e implements b1.q {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1763a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1764b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f1765c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ u3.l f1766d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3.l f1767e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ p0 f1768f;

        e(int i5, int i6, Map map, u3.l lVar, u3.l lVar2, p0 p0Var) {
            this.f1763a = i5;
            this.f1764b = i6;
            this.f1765c = map;
            this.f1766d = lVar;
            this.f1767e = lVar2;
            this.f1768f = p0Var;
        }

        @Override // b1.q
        public void A() {
            this.f1767e.i(this.f1768f.h1());
        }

        @Override // b1.q
        public u3.l B() {
            return this.f1766d;
        }

        @Override // b1.q
        public int a() {
            return this.f1764b;
        }

        @Override // b1.q
        public int b() {
            return this.f1763a;
        }

        @Override // b1.q
        public Map z() {
            return this.f1765c;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void T0(d1.g0 r32, androidx.compose.ui.layout.r r33) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.p0.T0(d1.g0, androidx.compose.ui.layout.r):void");
    }

    private final void V0(p1 p1Var, long j5, long j6) {
        m1 snapshotObserver;
        i.m0 m0Var = this.f1753z;
        t1 t1Var = this.f1752y;
        if (t1Var == null) {
            t1Var = new t1();
            this.f1752y = t1Var;
        }
        k1 k1VarW0 = e1().w0();
        if (k1VarW0 != null && (snapshotObserver = k1VarW0.getSnapshotObserver()) != null) {
            snapshotObserver.h(p1Var, B, new d(j5, j6, p1Var));
        }
        t1Var.d(O(), this, m0Var);
    }

    static /* synthetic */ void W0(p0 p0Var, p1 p1Var, long j5, long j6, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i5 & 2) != 0) {
            j5 = y1.m.f6131b.a();
        }
        long j7 = j5;
        if ((i5 & 4) != 0) {
            j6 = y1.q.f6141b.a();
        }
        p0Var.V0(p1Var, j7, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0(d1.p1 r15) {
        /*
            r14 = this;
            boolean r0 = r14.f1750w
            if (r0 == 0) goto L5
            goto L5b
        L5:
            b1.q r0 = r15.b()
            u3.l r0 = r0.B()
            i.m0 r1 = r14.f1753z
            if (r0 != 0) goto L5c
            if (r1 == 0) goto L5b
            java.lang.Object[] r15 = r1.f2676c
            long[] r0 = r1.f2674a
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L58
            r3 = 0
            r4 = r3
        L1e:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L53
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L38:
            if (r9 >= r7) goto L51
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4d
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            i.n0 r10 = (i.n0) r10
            r14.p1(r10)
        L4d:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L38
        L51:
            if (r7 != r8) goto L58
        L53:
            if (r4 == r2) goto L58
            int r4 = r4 + 1
            goto L1e
        L58:
            r1.k()
        L5b:
            return
        L5c:
            r11 = 6
            r12 = 0
            r7 = 0
            r9 = 0
            r5 = r14
            r6 = r15
            W0(r5, r6, r7, r9, r11, r12)
            r5.f1746s = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.p0.X0(d1.p1):void");
    }

    private final p0 Z0(androidx.compose.ui.layout.r rVar) {
        p0 p0Var = this;
        while (true) {
            t1 t1Var = p0Var.f1752y;
            if (t1Var != null && t1Var.b(rVar)) {
                return p0Var;
            }
            p0 p0VarG1 = p0Var.g1();
            if (p0VarG1 == null) {
                return p0Var;
            }
            p0Var = p0VarG1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c j1() {
        c cVar = this.f1745r;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f1745r = cVar2;
        return cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p1(i.n0 n0Var) {
        g0 g0Var;
        Object[] objArr = n0Var.f2693b;
        long[] jArr = n0Var.f2692a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128 && (g0Var = (g0) ((f2) objArr[(i5 << 3) + i7]).get()) != null) {
                        if (O()) {
                            g0Var.q1(false);
                        } else {
                            g0Var.u1(false);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    @Override // d1.v0
    public void N(boolean z4) {
        p0 p0VarG1 = g1();
        g0 g0VarE1 = p0VarG1 != null ? p0VarG1.e1() : null;
        if (v3.n.a(g0VarE1, e1())) {
            s1(z4);
            return;
        }
        if ((g0VarE1 != null ? g0VarE1.e0() : null) != g0.e.f1669o) {
            if ((g0VarE1 != null ? g0VarE1.e0() : null) != g0.e.f1670p) {
                return;
            }
        }
        s1(z4);
    }

    @Override // b1.h
    public boolean O() {
        return false;
    }

    public abstract int U0(b1.a aVar);

    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y0(b1.q r24) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.p0.Y0(b1.q):void");
    }

    public final float a1(androidx.compose.ui.layout.r rVar, float f5) {
        if (this.f1750w) {
            return f5;
        }
        p0 p0Var = this;
        while (true) {
            t1 t1Var = p0Var.f1752y;
            float fC = t1Var != null ? t1Var.c(rVar, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                p0Var.T0(e1(), rVar);
                return rVar.a(fC, p0Var.s(), s());
            }
            p0 p0VarG1 = p0Var.g1();
            if (p0VarG1 == null) {
                p0Var.T0(e1(), rVar);
                return f5;
            }
            p0Var = p0VarG1;
        }
    }

    public final int b1(b1.a aVar) {
        int iU0;
        if (d1() && (iU0 = U0(aVar)) != Integer.MIN_VALUE) {
            return iU0 + y1.m.h(r0());
        }
        return Integer.MIN_VALUE;
    }

    public abstract p0 c1();

    public abstract boolean d1();

    public abstract g0 e1();

    @Override // androidx.compose.ui.layout.i
    public b1.q f0(int i5, int i6, Map map, u3.l lVar, u3.l lVar2) {
        if (!((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0)) {
            a1.a.b("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(i5, i6, map, lVar, lVar2, this);
    }

    public abstract b1.q f1();

    public abstract p0 g1();

    public final l.a h1() {
        return this.f1751x;
    }

    public abstract long i1();

    protected final void k1(a1 a1Var) {
        d1.a aVarZ;
        a1 a1VarH2 = a1Var.h2();
        if (!v3.n.a(a1VarH2 != null ? a1VarH2.e1() : null, a1Var.e1())) {
            a1Var.V1().z().m();
            return;
        }
        d1.b bVarW = a1Var.V1().W();
        if (bVarW == null || (aVarZ = bVarW.z()) == null) {
            return;
        }
        aVarZ.m();
    }

    public final void l1(androidx.compose.ui.layout.r rVar) {
        i.m0 m0Var = Z0(rVar).f1753z;
        i.n0 n0Var = m0Var != null ? (i.n0) m0Var.t(rVar) : null;
        if (n0Var != null) {
            p1(n0Var);
        }
    }

    public boolean m1() {
        return this.f1748u;
    }

    public final boolean n1() {
        return this.f1750w;
    }

    public final boolean o1() {
        return this.f1749v;
    }

    public final void q1(androidx.compose.ui.layout.r rVar, float f5) {
        t1 t1Var = this.f1752y;
        if (t1Var == null) {
            t1Var = new t1();
            this.f1752y = t1Var;
        }
        t1Var.e(rVar, f5);
    }

    public abstract void r1();

    public abstract b1.i s();

    public void s1(boolean z4) {
        this.f1748u = z4;
    }

    public final void t1(boolean z4) {
        this.f1750w = z4;
    }

    public final void u1(boolean z4) {
        this.f1749v = z4;
    }
}
