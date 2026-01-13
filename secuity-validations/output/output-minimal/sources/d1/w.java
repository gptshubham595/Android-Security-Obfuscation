package d1;

import d1.g0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class w extends a1 {

    /* renamed from: k0, reason: collision with root package name */
    public static final a f1844k0 = new a(null);

    /* renamed from: l0, reason: collision with root package name */
    private static final p0.k1 f1845l0;

    /* renamed from: i0, reason: collision with root package name */
    private final y1 f1846i0;

    /* renamed from: j0, reason: collision with root package name */
    private q0 f1847j0;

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
            super(w.this);
        }

        @Override // d1.q0
        protected void D1() {
            r0 r0VarH0 = e1().h0();
            v3.n.b(r0VarH0);
            r0VarH0.u1();
        }

        @Override // b1.o
        public androidx.compose.ui.layout.l F(long j5) {
            N0(j5);
            x.c cVarF0 = e1().F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                r0 r0VarH0 = ((g0) objArr[i5]).h0();
                v3.n.b(r0VarH0);
                r0VarH0.E1(g0.g.f1677o);
            }
            I1(e1().m0().a(this, e1().M(), j5));
            return this;
        }

        @Override // d1.p0
        public int U0(b1.a aVar) {
            Integer num = (Integer) x1().G().get(aVar);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            z1().u(aVar, iIntValue);
            return iIntValue;
        }
    }

    static {
        p0.k1 k1VarA = p0.k0.a();
        k1VarA.C(p0.x0.f4075b.c());
        k1VarA.H(1.0f);
        k1VarA.A(p0.l1.f4033a.b());
        f1845l0 = k1VarA;
    }

    public w(g0 g0Var) {
        super(g0Var);
        this.f1846i0 = new y1();
        g2().v1(this);
        this.f1847j0 = g0Var.i0() != null ? new b() : null;
    }

    private final void c3() {
        if (o1()) {
            return;
        }
        e1().k0().y1();
    }

    @Override // b1.o
    public androidx.compose.ui.layout.l F(long j5) {
        if (X1()) {
            q0 q0VarB2 = b2();
            v3.n.b(q0VarB2);
            j5 = q0VarB2.A1();
        }
        N0(j5);
        x.c cVarF0 = e1().F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((g0) objArr[i5]).k0().G1(g0.g.f1677o);
        }
        M2(e1().m0().a(this, e1().N(), j5));
        A2();
        return this;
    }

    @Override // d1.a1
    public void F2(p0.q0 q0Var, s0.c cVar) throws Throwable {
        k1 k1VarB = k0.b(e1());
        x.c cVarE0 = e1().E0();
        Object[] objArr = cVarE0.f5856m;
        int iK = cVarE0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.v()) {
                g0Var.H(q0Var, cVar);
            }
        }
        if (k1VarB.getShowLayoutBounds()) {
            O1(q0Var, f1845l0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.a1, androidx.compose.ui.layout.l
    public void G0(long j5, float f5, s0.c cVar) {
        super.G0(j5, f5, cVar);
        c3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d1.a1, androidx.compose.ui.layout.l
    public void I0(long j5, float f5, u3.l lVar) {
        super.I0(j5, f5, lVar);
        c3();
    }

    @Override // d1.a1
    public void Q1() {
        if (b2() == null) {
            d3(new b());
        }
    }

    @Override // d1.p0
    public int U0(b1.a aVar) {
        q0 q0VarB2 = b2();
        if (q0VarB2 != null) {
            return q0VarB2.U0(aVar);
        }
        Integer num = (Integer) V1().G().get(aVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // d1.a1
    public q0 b2() {
        return this.f1847j0;
    }

    @Override // d1.a1
    /* renamed from: b3, reason: merged with bridge method [inline-methods] */
    public y1 g2() {
        return this.f1846i0;
    }

    protected void d3(q0 q0Var) {
        this.f1847j0 = q0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // d1.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q2(d1.a1.f r11, long r12, d1.u r14, int r15, boolean r16) {
        /*
            r10 = this;
            d1.g0 r0 = r10.e1()
            boolean r0 = r11.d(r0)
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L39
            boolean r0 = r10.a3(r12)
            if (r0 == 0) goto L17
            r6 = r15
            r5 = r16
        L15:
            r0 = r4
            goto L3d
        L17:
            x0.f0$a r0 = x0.f0.f5905a
            int r0 = r0.d()
            r6 = r15
            boolean r0 = x0.f0.g(r15, r0)
            if (r0 == 0) goto L3a
            long r7 = r10.c2()
            float r0 = r10.M1(r12, r7)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r7 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r7
            r7 = 2139095040(0x7f800000, float:Infinity)
            if (r0 >= r7) goto L3a
            goto L15
        L39:
            r6 = r15
        L3a:
            r0 = r5
            r5 = r16
        L3d:
            if (r0 == 0) goto L87
            int r7 = d1.u.d(r14)
            d1.g0 r0 = r10.e1()
            x.c r0 = r0.E0()
            java.lang.Object[] r8 = r0.f5856m
            int r0 = r0.k()
            int r0 = r0 - r4
            r9 = r0
        L53:
            if (r9 < 0) goto L84
            r0 = r8[r9]
            d1.g0 r0 = (d1.g0) r0
            boolean r4 = r0.v()
            if (r4 == 0) goto L7e
            r1 = r6
            r6 = r5
            r5 = r1
            r2 = r12
            r4 = r14
            r1 = r0
            r0 = r11
            r0.c(r1, r2, r4, r5, r6)
            boolean r0 = r14.o()
            if (r0 != 0) goto L70
            goto L7f
        L70:
            d1.a1 r0 = r1.t0()
            boolean r0 = r0.Q2()
            if (r0 == 0) goto L84
            r14.b()
            goto L7f
        L7e:
            r6 = r5
        L7f:
            int r9 = r9 + (-1)
            r5 = r6
            r6 = r15
            goto L53
        L84:
            d1.u.j(r14, r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.w.q2(d1.a1$f, long, d1.u, int, boolean):void");
    }
}
