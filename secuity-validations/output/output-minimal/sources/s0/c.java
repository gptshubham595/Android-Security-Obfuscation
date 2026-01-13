package s0;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import java.util.Locale;
import o0.f;
import p0.i1;
import p0.k1;
import p0.m1;
import p0.s1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {
    private static final k0 A;

    /* renamed from: y, reason: collision with root package name */
    public static final a f4751y = new a(null);

    /* renamed from: z, reason: collision with root package name */
    private static final boolean f4752z;

    /* renamed from: a, reason: collision with root package name */
    private final d f4753a;

    /* renamed from: f, reason: collision with root package name */
    private Outline f4758f;

    /* renamed from: h, reason: collision with root package name */
    private long f4760h;

    /* renamed from: i, reason: collision with root package name */
    private long f4761i;

    /* renamed from: j, reason: collision with root package name */
    private float f4762j;

    /* renamed from: k, reason: collision with root package name */
    private i1 f4763k;

    /* renamed from: l, reason: collision with root package name */
    private m1 f4764l;

    /* renamed from: m, reason: collision with root package name */
    private m1 f4765m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4766n;

    /* renamed from: o, reason: collision with root package name */
    private r0.a f4767o;

    /* renamed from: p, reason: collision with root package name */
    private k1 f4768p;

    /* renamed from: q, reason: collision with root package name */
    private int f4769q;

    /* renamed from: r, reason: collision with root package name */
    private final s0.a f4770r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4771s;

    /* renamed from: t, reason: collision with root package name */
    private long f4772t;

    /* renamed from: u, reason: collision with root package name */
    private long f4773u;

    /* renamed from: v, reason: collision with root package name */
    private long f4774v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4775w;

    /* renamed from: x, reason: collision with root package name */
    private RectF f4776x;

    /* renamed from: b, reason: collision with root package name */
    private y1.d f4754b = r0.e.a();

    /* renamed from: c, reason: collision with root package name */
    private y1.s f4755c = y1.s.f6144m;

    /* renamed from: d, reason: collision with root package name */
    private u3.l f4756d = C0085c.f4778n;

    /* renamed from: e, reason: collision with root package name */
    private final u3.l f4757e = new b();

    /* renamed from: g, reason: collision with root package name */
    private boolean f4759g = true;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {
        b() {
            super(1);
        }

        public final void c(r0.f fVar) {
            m1 m1Var = c.this.f4764l;
            if (!c.this.f4766n || !c.this.l() || m1Var == null) {
                c.this.i(fVar);
                return;
            }
            c cVar = c.this;
            int iB = p0.w0.f4068a.b();
            r0.d dVarA0 = fVar.a0();
            long jM = dVarA0.m();
            dVarA0.n().i();
            try {
                dVarA0.p().a(m1Var, iB);
                cVar.i(fVar);
            } finally {
                dVarA0.n().h();
                dVarA0.q(jM);
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((r0.f) obj);
            return i3.x.f2830a;
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        v3.n.d(lowerCase, "toLowerCase(...)");
        boolean zA = v3.n.a(lowerCase, "robolectric");
        f4752z = zA;
        A = zA ? l0.f4859a : Build.VERSION.SDK_INT >= 28 ? n0.f4861a : v0.f4867a.a() ? m0.f4860a : l0.f4859a;
    }

    public c(d dVar) {
        this.f4753a = dVar;
        f.a aVar = o0.f.f3816b;
        this.f4760h = aVar.c();
        this.f4761i = o0.k.f3837b.a();
        this.f4770r = new s0.a();
        dVar.p(false);
        this.f4772t = y1.m.f6131b.b();
        this.f4773u = y1.q.f6141b.a();
        this.f4774v = aVar.b();
    }

    private final Outline A() {
        Outline outline = this.f4758f;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.f4758f = outline2;
        return outline2;
    }

    private final RectF B() {
        RectF rectF = this.f4776x;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.f4776x = rectF2;
        return rectF2;
    }

    private final void C() {
        this.f4769q++;
    }

    private final void D() {
        this.f4769q--;
        f();
    }

    private final void F() {
        this.f4753a.O(this.f4754b, this.f4755c, this, this.f4757e);
    }

    private final void G() {
        if (this.f4753a.N()) {
            return;
        }
        try {
            F();
        } catch (Throwable unused) {
        }
    }

    private final void I() {
        this.f4763k = null;
        this.f4764l = null;
        this.f4761i = o0.k.f3837b.a();
        this.f4760h = o0.f.f3816b.c();
        this.f4762j = 0.0f;
        this.f4759g = true;
        this.f4766n = false;
    }

    private final void S(long j5, long j6) {
        this.f4753a.K(y1.m.g(j5), y1.m.h(j5), j6);
    }

    private final void c0(long j5) {
        if (y1.q.e(this.f4773u, j5)) {
            return;
        }
        this.f4773u = j5;
        S(this.f4772t, j5);
        if (this.f4761i == 9205357640488583168L) {
            this.f4759g = true;
            e();
        }
    }

    private final void d(c cVar) {
        if (this.f4770r.i(cVar)) {
            cVar.C();
        }
    }

    private final void e() {
        if (this.f4759g) {
            Outline outline = null;
            if (this.f4775w || v() > 0.0f) {
                m1 m1Var = this.f4764l;
                if (m1Var != null) {
                    RectF rectFB = B();
                    if (!(m1Var instanceof p0.l0)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((p0.l0) m1Var).i().computeBounds(rectFB, false);
                    Outline outlineI0 = i0(m1Var);
                    if (outlineI0 != null) {
                        outlineI0.setAlpha(j());
                        outline = outlineI0;
                    }
                    this.f4753a.E(outline, y1.q.c((4294967295L & Math.round(rectFB.height())) | (Math.round(rectFB.width()) << 32)));
                    if (this.f4766n && this.f4775w) {
                        this.f4753a.p(false);
                        this.f4753a.G();
                    } else {
                        this.f4753a.p(this.f4775w);
                    }
                } else {
                    this.f4753a.p(this.f4775w);
                    o0.k.f3837b.b();
                    Outline outlineA = A();
                    long jC = y1.r.c(this.f4773u);
                    long j5 = this.f4760h;
                    long j6 = this.f4761i;
                    long j7 = j6 == 9205357640488583168L ? jC : j6;
                    int i5 = (int) (j5 >> 32);
                    int i6 = (int) (j5 & 4294967295L);
                    outlineA.setRoundRect(Math.round(Float.intBitsToFloat(i5)), Math.round(Float.intBitsToFloat(i6)), Math.round(Float.intBitsToFloat(i5) + Float.intBitsToFloat((int) (j7 >> 32))), Math.round(Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j7 & 4294967295L))), this.f4762j);
                    outlineA.setAlpha(j());
                    this.f4753a.E(outlineA, y1.r.b(j7));
                }
            } else {
                this.f4753a.p(false);
                this.f4753a.E(null, y1.q.f6141b.a());
            }
        }
        this.f4759g = false;
    }

    private final void f() {
        if (this.f4771s && this.f4769q == 0) {
            g();
        }
    }

    private final void h0(Canvas canvas) {
        Canvas canvas2;
        float fG = y1.m.g(this.f4772t);
        float fH = y1.m.h(this.f4772t);
        float fG2 = y1.m.g(this.f4772t) + ((int) (this.f4773u >> 32));
        float fH2 = y1.m.h(this.f4772t) + ((int) (this.f4773u & 4294967295L));
        float fJ = j();
        p0.y0 y0VarM = m();
        int iK = k();
        if (fJ < 1.0f || !androidx.compose.ui.graphics.c.E(iK, androidx.compose.ui.graphics.c.f254a.B()) || s0.b.e(n(), s0.b.f4747a.c())) {
            k1 k1VarA = this.f4768p;
            if (k1VarA == null) {
                k1VarA = p0.k0.a();
                this.f4768p = k1VarA;
            }
            k1VarA.a(fJ);
            k1VarA.b(iK);
            k1VarA.c(y0VarM);
            canvas2 = canvas;
            canvas2.saveLayer(fG, fH, fG2, fH2, k1VarA.E());
        } else {
            canvas.save();
            canvas2 = canvas;
        }
        canvas2.translate(fG, fH);
        canvas2.concat(this.f4753a.J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(r0.f r15) {
        /*
            r14 = this;
            s0.a r0 = r14.f4770r
            s0.c r1 = s0.a.b(r0)
            s0.a.g(r0, r1)
            i.n0 r1 = s0.a.a(r0)
            if (r1 == 0) goto L28
            boolean r2 = r1.e()
            if (r2 == 0) goto L28
            i.n0 r2 = s0.a.c(r0)
            if (r2 != 0) goto L22
            i.n0 r2 = i.z0.b()
            s0.a.f(r0, r2)
        L22:
            r2.i(r1)
            r1.m()
        L28:
            r1 = 1
            s0.a.h(r0, r1)
            u3.l r1 = r14.f4756d
            r1.i(r15)
            r15 = 0
            s0.a.h(r0, r15)
            s0.c r1 = s0.a.d(r0)
            if (r1 == 0) goto L3e
            r1.D()
        L3e:
            i.n0 r0 = s0.a.c(r0)
            if (r0 == 0) goto L91
            boolean r1 = r0.e()
            if (r1 == 0) goto L91
            java.lang.Object[] r1 = r0.f2693b
            long[] r2 = r0.f2692a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L8e
            r4 = r15
        L54:
            r5 = r2[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L89
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r15
        L6e:
            if (r9 >= r7) goto L87
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L83
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            s0.c r10 = (s0.c) r10
            r10.D()
        L83:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L6e
        L87:
            if (r7 != r8) goto L8e
        L89:
            if (r4 == r3) goto L8e
            int r4 = r4 + 1
            goto L54
        L8e:
            r0.m()
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.c.i(r0.f):void");
    }

    private final Outline i0(m1 m1Var) {
        Outline outline;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 28 || m1Var.c()) {
            Outline outlineA = A();
            if (i5 >= 30) {
                q0.f4863a.a(outlineA, m1Var);
            } else {
                if (!(m1Var instanceof p0.l0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineA.setConvexPath(((p0.l0) m1Var).i());
            }
            this.f4766n = !outlineA.canClip();
            outline = outlineA;
        } else {
            Outline outline2 = this.f4758f;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.f4766n = true;
            this.f4753a.v(true);
            outline = null;
        }
        this.f4764l = m1Var;
        return outline;
    }

    public final void E(y1.d dVar, y1.s sVar, long j5, u3.l lVar) {
        c0(j5);
        this.f4754b = dVar;
        this.f4755c = sVar;
        this.f4756d = lVar;
        this.f4753a.v(true);
        F();
    }

    public final void H() {
        if (this.f4771s) {
            return;
        }
        this.f4771s = true;
        f();
    }

    public final void J(float f5) {
        if (this.f4753a.d() == f5) {
            return;
        }
        this.f4753a.a(f5);
    }

    public final void K(long j5) {
        if (p0.x0.l(j5, this.f4753a.Q())) {
            return;
        }
        this.f4753a.k(j5);
    }

    public final void L(int i5) {
        if (androidx.compose.ui.graphics.c.E(this.f4753a.s(), i5)) {
            return;
        }
        this.f4753a.b(i5);
    }

    public final void M(float f5) {
        if (this.f4753a.n() == f5) {
            return;
        }
        this.f4753a.y(f5);
    }

    public final void N(boolean z4) {
        if (this.f4775w != z4) {
            this.f4775w = z4;
            this.f4759g = true;
            e();
        }
    }

    public final void O(p0.y0 y0Var) {
        if (v3.n.a(this.f4753a.m(), y0Var)) {
            return;
        }
        this.f4753a.c(y0Var);
    }

    public final void P(int i5) {
        if (s0.b.e(this.f4753a.H(), i5)) {
            return;
        }
        this.f4753a.I(i5);
    }

    public final void Q(m1 m1Var) {
        I();
        this.f4764l = m1Var;
        e();
    }

    public final void R(long j5) {
        if (o0.f.i(this.f4774v, j5)) {
            return;
        }
        this.f4774v = j5;
        this.f4753a.P(j5);
    }

    public final void T(long j5, long j6) {
        Y(j5, j6, 0.0f);
    }

    public final void U(s1 s1Var) {
        this.f4753a.w();
        if (v3.n.a(null, s1Var)) {
            return;
        }
        this.f4753a.C(s1Var);
    }

    public final void V(float f5) {
        if (this.f4753a.q() == f5) {
            return;
        }
        this.f4753a.B(f5);
    }

    public final void W(float f5) {
        if (this.f4753a.x() == f5) {
            return;
        }
        this.f4753a.e(f5);
    }

    public final void X(float f5) {
        if (this.f4753a.D() == f5) {
            return;
        }
        this.f4753a.i(f5);
    }

    public final void Y(long j5, long j6, float f5) {
        if (o0.f.i(this.f4760h, j5) && o0.k.f(this.f4761i, j6) && this.f4762j == f5 && this.f4764l == null) {
            return;
        }
        I();
        this.f4760h = j5;
        this.f4761i = j6;
        this.f4762j = f5;
        e();
    }

    public final void Z(float f5) {
        if (this.f4753a.f() == f5) {
            return;
        }
        this.f4753a.l(f5);
    }

    public final void a0(float f5) {
        if (this.f4753a.A() == f5) {
            return;
        }
        this.f4753a.u(f5);
    }

    public final void b0(float f5) {
        if (this.f4753a.M() == f5) {
            return;
        }
        this.f4753a.g(f5);
        this.f4759g = true;
        e();
    }

    public final void d0(long j5) {
        if (p0.x0.l(j5, this.f4753a.z())) {
            return;
        }
        this.f4753a.t(j5);
    }

    public final void e0(long j5) {
        if (y1.m.f(this.f4772t, j5)) {
            return;
        }
        this.f4772t = j5;
        S(j5, this.f4773u);
    }

    public final void f0(float f5) {
        if (this.f4753a.o() == f5) {
            return;
        }
        this.f4753a.r(f5);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            r15 = this;
            s0.a r0 = r15.f4770r
            s0.c r1 = s0.a.b(r0)
            if (r1 == 0) goto Lf
            r1.D()
            r1 = 0
            s0.a.e(r0, r1)
        Lf:
            i.n0 r0 = s0.a.a(r0)
            if (r0 == 0) goto L5d
            java.lang.Object[] r1 = r0.f2693b
            long[] r2 = r0.f2692a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5a
            r4 = 0
            r5 = r4
        L20:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L55
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3a:
            if (r10 >= r8) goto L53
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L4f
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            s0.c r11 = (s0.c) r11
            r11.D()
        L4f:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3a
        L53:
            if (r8 != r9) goto L5a
        L55:
            if (r5 == r3) goto L5a
            int r5 = r5 + 1
            goto L20
        L5a:
            r0.m()
        L5d:
            s0.d r0 = r15.f4753a
            r0.G()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.c.g():void");
    }

    public final void g0(float f5) {
        if (this.f4753a.h() == f5) {
            return;
        }
        this.f4753a.j(f5);
    }

    public final void h(p0.q0 q0Var, c cVar) {
        boolean z4;
        boolean z5;
        if (this.f4771s) {
            return;
        }
        e();
        G();
        boolean z6 = v() > 0.0f;
        if (z6) {
            q0Var.m();
        }
        Canvas canvasC = p0.e0.c(q0Var);
        boolean zIsHardwareAccelerated = canvasC.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            h0(canvasC);
        }
        boolean z7 = !zIsHardwareAccelerated && this.f4775w;
        if (z7) {
            q0Var.i();
            i1 i1VarO = o();
            if (i1VarO instanceof i1.b) {
                p0.q0.g(q0Var, ((i1.b) i1VarO).a(), 0, 2, null);
            } else if (i1VarO instanceof i1.c) {
                m1 m1VarA = this.f4765m;
                if (m1VarA != null) {
                    m1VarA.e();
                } else {
                    m1VarA = p0.m0.a();
                    this.f4765m = m1VarA;
                }
                m1.f(m1VarA, ((i1.c) i1VarO).b(), null, 2, null);
                p0.q0.k(q0Var, m1VarA, 0, 2, null);
            } else {
                if (!(i1VarO instanceof i1.a)) {
                    throw new i3.l();
                }
                p0.q0.k(q0Var, ((i1.a) i1VarO).b(), 0, 2, null);
            }
        }
        if (cVar != null) {
            cVar.d(this);
        }
        if (p0.e0.c(q0Var).isHardwareAccelerated() || this.f4753a.L()) {
            z4 = z6;
            z5 = z7;
            this.f4753a.F(q0Var);
        } else {
            r0.a aVar = this.f4767o;
            if (aVar == null) {
                aVar = new r0.a();
                this.f4767o = aVar;
            }
            r0.a aVar2 = aVar;
            y1.d dVar = this.f4754b;
            y1.s sVar = this.f4755c;
            long jC = y1.r.c(this.f4773u);
            y1.d density = aVar2.a0().getDensity();
            y1.s layoutDirection = aVar2.a0().getLayoutDirection();
            p0.q0 q0VarN = aVar2.a0().n();
            long jM = aVar2.a0().m();
            z4 = z6;
            c cVarR = aVar2.a0().r();
            z5 = z7;
            r0.d dVarA0 = aVar2.a0();
            dVarA0.b(dVar);
            dVarA0.a(sVar);
            dVarA0.o(q0Var);
            dVarA0.q(jC);
            dVarA0.s(this);
            q0Var.i();
            try {
                i(aVar2);
            } finally {
                q0Var.h();
                r0.d dVarA02 = aVar2.a0();
                dVarA02.b(density);
                dVarA02.a(layoutDirection);
                dVarA02.o(q0VarN);
                dVarA02.q(jM);
                dVarA02.s(cVarR);
            }
        }
        if (z5) {
            q0Var.h();
        }
        if (z4) {
            q0Var.j();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasC.restore();
    }

    public final float j() {
        return this.f4753a.d();
    }

    public final int k() {
        return this.f4753a.s();
    }

    public final boolean l() {
        return this.f4775w;
    }

    public final p0.y0 m() {
        return this.f4753a.m();
    }

    public final int n() {
        return this.f4753a.H();
    }

    public final i1 o() {
        i1 bVar;
        i1 i1Var = this.f4763k;
        m1 m1Var = this.f4764l;
        if (i1Var != null) {
            return i1Var;
        }
        if (m1Var != null) {
            i1.a aVar = new i1.a(m1Var);
            this.f4763k = aVar;
            return aVar;
        }
        long jC = y1.r.c(this.f4773u);
        long j5 = this.f4760h;
        long j6 = this.f4761i;
        if (j6 != 9205357640488583168L) {
            jC = j6;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jC >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jC & 4294967295L));
        if (this.f4762j > 0.0f) {
            bVar = new i1.c(o0.j.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, o0.a.b((Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0)))));
        } else {
            bVar = new i1.b(new o0.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f4763k = bVar;
        return bVar;
    }

    public final long p() {
        return this.f4774v;
    }

    public final float q() {
        return this.f4753a.q();
    }

    public final float r() {
        return this.f4753a.x();
    }

    public final float s() {
        return this.f4753a.D();
    }

    public final float t() {
        return this.f4753a.f();
    }

    public final float u() {
        return this.f4753a.A();
    }

    public final float v() {
        return this.f4753a.M();
    }

    public final long w() {
        return this.f4773u;
    }

    public final float x() {
        return this.f4753a.o();
    }

    public final float y() {
        return this.f4753a.h();
    }

    public final boolean z() {
        return this.f4771s;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: s0.c$c, reason: collision with other inner class name */
    static final class C0085c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final C0085c f4778n = new C0085c();

        C0085c() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((r0.f) obj);
            return i3.x.f2830a;
        }

        public final void c(r0.f fVar) {
        }
    }
}
