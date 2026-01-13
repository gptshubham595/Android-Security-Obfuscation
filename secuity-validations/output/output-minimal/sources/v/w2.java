package v;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w2 implements r3, u2 {

    /* renamed from: h, reason: collision with root package name */
    public static final a f5530h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    public static final int f5531i = 8;

    /* renamed from: a, reason: collision with root package name */
    private y2 f5532a;

    /* renamed from: b, reason: collision with root package name */
    private int f5533b;

    /* renamed from: c, reason: collision with root package name */
    private b f5534c;

    /* renamed from: d, reason: collision with root package name */
    private u3.p f5535d;

    /* renamed from: e, reason: collision with root package name */
    private int f5536e;

    /* renamed from: f, reason: collision with root package name */
    private i.i0 f5537f;

    /* renamed from: g, reason: collision with root package name */
    private i.m0 f5538g;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final void a(x3 x3Var, List list, y2 y2Var) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                Object objW0 = x3Var.W0((b) list.get(i5), 0);
                w2 w2Var = objW0 instanceof w2 ? (w2) objW0 : null;
                if (w2Var != null) {
                    w2Var.c(y2Var);
                }
            }
        }

        private a() {
        }
    }

    public w2(y2 y2Var) {
        this.f5532a = y2Var;
    }

    private final void J(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 32 : i5 & (-33);
    }

    private final void N(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 16 : i5 & (-17);
    }

    private final boolean d(s0 s0Var, i.m0 m0Var) {
        v3.n.c(s0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        j4 j4VarA = s0Var.a();
        if (j4VarA == null) {
            j4VarA = k4.i();
        }
        return !j4VarA.a(s0Var.n().a(), m0Var.e(s0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i3.x g(v.w2 r18, int r19, i.i0 r20, v.w r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            int r4 = r0.f5536e
            if (r4 != r1) goto L8a
            i.i0 r4 = r0.f5537f
            boolean r4 = v3.n.a(r2, r4)
            if (r4 == 0) goto L8a
            boolean r4 = r3 instanceof v.b0
            if (r4 == 0) goto L8a
            long[] r4 = r2.f2624a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L8a
            r7 = 0
        L20:
            r8 = r4[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L85
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L3a:
            if (r12 >= r10) goto L82
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L79
            int r13 = r7 << 3
            int r13 = r13 + r12
            java.lang.Object[] r14 = r2.f2625b
            r14 = r14[r13]
            int[] r15 = r2.f2626c
            r15 = r15[r13]
            if (r15 == r1) goto L54
            r15 = 1
            goto L55
        L54:
            r15 = 0
        L55:
            if (r15 == 0) goto L71
            r6 = r3
            v.b0 r6 = (v.b0) r6
            r6.W(r14, r0)
            r17 = r11
            boolean r11 = r14 instanceof v.s0
            if (r11 == 0) goto L73
            r11 = r14
            v.s0 r11 = (v.s0) r11
            r6.V(r11)
            i.m0 r6 = r0.f5538g
            if (r6 == 0) goto L73
            r6.t(r14)
            goto L73
        L71:
            r17 = r11
        L73:
            if (r15 == 0) goto L7b
            r2.s(r13)
            goto L7b
        L79:
            r17 = r11
        L7b:
            long r8 = r8 >> r17
            int r12 = r12 + 1
            r11 = r17
            goto L3a
        L82:
            r6 = r11
            if (r10 != r6) goto L8a
        L85:
            if (r7 == r5) goto L8a
            int r7 = r7 + 1
            goto L20
        L8a:
            i3.x r0 = i3.x.f2830a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v.w2.g(v.w2, int, i.i0, v.w):i3.x");
    }

    private final boolean o() {
        return (this.f5533b & 32) != 0;
    }

    public final void A() {
        y2 y2Var = this.f5532a;
        if (y2Var != null) {
            y2Var.e(this);
        }
        this.f5532a = null;
        this.f5537f = null;
        this.f5538g = null;
        this.f5535d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            r17 = this;
            r1 = r17
            v.y2 r0 = r1.f5532a
            if (r0 == 0) goto L60
            i.i0 r2 = r1.f5537f
            if (r2 == 0) goto L60
            r3 = 1
            r1.J(r3)
            r3 = 0
            java.lang.Object[] r4 = r2.f2625b     // Catch: java.lang.Throwable -> L4b
            int[] r5 = r2.f2626c     // Catch: java.lang.Throwable -> L4b
            long[] r2 = r2.f2624a     // Catch: java.lang.Throwable -> L4b
            int r6 = r2.length     // Catch: java.lang.Throwable -> L4b
            int r6 = r6 + (-2)
            if (r6 < 0) goto L58
            r7 = r3
        L1b:
            r8 = r2[r7]     // Catch: java.lang.Throwable -> L4b
            long r10 = ~r8     // Catch: java.lang.Throwable -> L4b
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L53
            int r10 = r7 - r6
            int r10 = ~r10     // Catch: java.lang.Throwable -> L4b
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r3
        L35:
            if (r12 >= r10) goto L51
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4d
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r4[r13]     // Catch: java.lang.Throwable -> L4b
            r13 = r5[r13]     // Catch: java.lang.Throwable -> L4b
            r0.b(r14)     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r0 = move-exception
            goto L5c
        L4d:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L35
        L51:
            if (r10 != r11) goto L58
        L53:
            if (r7 == r6) goto L58
            int r7 = r7 + 1
            goto L1b
        L58:
            r1.J(r3)
            return
        L5c:
            r1.J(r3)
            throw r0
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.w2.B():void");
    }

    public final void C() {
        if (r()) {
            return;
        }
        N(true);
    }

    public final void D(b bVar) {
        this.f5534c = bVar;
    }

    public final void E(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 2 : i5 & (-3);
    }

    public final void F(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 4 : i5 & (-5);
    }

    public final void G(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 64 : i5 & (-65);
    }

    public final void H(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 256 : i5 & (-257);
    }

    public final void I(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 8 : i5 & (-9);
    }

    public final void K(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 1024 : i5 & (-1025);
    }

    public final void L(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 512 : i5 & (-513);
    }

    public final void M(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 128 : i5 & (-129);
    }

    public final void O(boolean z4) {
        int i5 = this.f5533b;
        this.f5533b = z4 ? i5 | 1 : i5 & (-2);
    }

    public final void P(int i5) {
        this.f5536e = i5;
        N(false);
    }

    @Override // v.r3
    public void a(u3.p pVar) {
        this.f5535d = pVar;
    }

    public final void c(y2 y2Var) {
        this.f5532a = y2Var;
    }

    public final void e(l lVar) {
        u3.p pVar = this.f5535d;
        if (pVar == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        pVar.f(lVar, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final u3.l f(final int r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            i.i0 r2 = r0.f5537f
            r3 = 0
            if (r2 == 0) goto L5b
            boolean r4 = r0.s()
            if (r4 != 0) goto L5b
            java.lang.Object[] r4 = r2.f2625b
            int[] r5 = r2.f2626c
            long[] r6 = r2.f2624a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L5b
            r8 = 0
            r9 = r8
        L1c:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L56
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L36:
            if (r14 >= r12) goto L54
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L50
            int r15 = r9 << 3
            int r15 = r15 + r14
            r16 = r4[r15]
            r15 = r5[r15]
            if (r15 == r1) goto L50
            v.v2 r3 = new v.v2
            r3.<init>()
            return r3
        L50:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L36
        L54:
            if (r12 != r13) goto L5b
        L56:
            if (r9 == r7) goto L5b
            int r9 = r9 + 1
            goto L1c
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: v.w2.f(int):u3.l");
    }

    public final b h() {
        return this.f5534c;
    }

    public final boolean i() {
        return this.f5535d != null;
    }

    @Override // v.u2
    public void invalidate() {
        y2 y2Var = this.f5532a;
        if (y2Var != null) {
            y2Var.f(this, null);
        }
    }

    public final boolean j() {
        return (this.f5533b & 2) != 0;
    }

    public final boolean k() {
        return (this.f5533b & 4) != 0;
    }

    public final boolean l() {
        return (this.f5533b & 64) != 0;
    }

    public final boolean m() {
        return (this.f5533b & 256) != 0;
    }

    public final boolean n() {
        return (this.f5533b & 8) != 0;
    }

    public final boolean p() {
        return (this.f5533b & 1024) != 0;
    }

    public final boolean q() {
        return (this.f5533b & 512) != 0;
    }

    public final boolean r() {
        return (this.f5533b & 128) != 0;
    }

    public final boolean s() {
        return (this.f5533b & 16) != 0;
    }

    public final boolean t() {
        return (this.f5533b & 1) != 0;
    }

    public final boolean u() {
        if (this.f5532a != null) {
            b bVar = this.f5534c;
            if (bVar != null ? bVar.b() : false) {
                return true;
            }
        }
        return false;
    }

    public final g1 v(Object obj) {
        g1 g1VarF;
        y2 y2Var = this.f5532a;
        return (y2Var == null || (g1VarF = y2Var.f(this, obj)) == null) ? g1.f5281m : g1VarF;
    }

    public final boolean w() {
        return this.f5538g != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean x(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != 0) goto L8
            return r2
        L8:
            i.m0 r3 = r0.f5538g
            if (r3 != 0) goto Ld
            return r2
        Ld:
            boolean r4 = r1 instanceof v.s0
            if (r4 == 0) goto L18
            v.s0 r1 = (v.s0) r1
            boolean r1 = r0.d(r1, r3)
            return r1
        L18:
            boolean r4 = r1 instanceof i.y0
            if (r4 == 0) goto L72
            i.y0 r1 = (i.y0) r1
            boolean r4 = r1.e()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object[] r4 = r1.f2693b
            long[] r1 = r1.f2692a
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L71
            r7 = r5
        L2f:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6c
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L49:
            if (r12 >= r10) goto L6a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L66
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof v.s0
            if (r14 == 0) goto L65
            v.s0 r13 = (v.s0) r13
            boolean r13 = r0.d(r13, r3)
            if (r13 == 0) goto L66
        L65:
            return r2
        L66:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L49
        L6a:
            if (r10 != r11) goto L71
        L6c:
            if (r7 == r6) goto L71
            int r7 = r7 + 1
            goto L2f
        L71:
            return r5
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: v.w2.x(java.lang.Object):boolean");
    }

    public final void y(s0 s0Var, Object obj) {
        i.m0 m0Var = this.f5538g;
        if (m0Var == null) {
            m0Var = new i.m0(0, 1, null);
            this.f5538g = m0Var;
        }
        m0Var.w(s0Var, obj);
    }

    public final boolean z(Object obj) {
        int i5 = 0;
        if (o()) {
            return false;
        }
        i.i0 i0Var = this.f5537f;
        int i6 = 1;
        if (i0Var == null) {
            i0Var = new i.i0(i5, i6, null);
            this.f5537f = i0Var;
        }
        return i0Var.q(obj, this.f5536e, -1) == this.f5536e;
    }
}
