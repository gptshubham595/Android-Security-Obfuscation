package androidx.compose.ui.platform;

import android.os.Build;
import androidx.compose.ui.graphics.d;
import p0.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d2 implements d1.j1 {
    private p0.i1 B;
    private boolean C;
    private boolean D;
    private float F;
    private boolean G;
    private boolean H;

    /* renamed from: m, reason: collision with root package name */
    private s0.c f592m;

    /* renamed from: n, reason: collision with root package name */
    private final p0.d1 f593n;

    /* renamed from: o, reason: collision with root package name */
    private final AndroidComposeView f594o;

    /* renamed from: p, reason: collision with root package name */
    private u3.p f595p;

    /* renamed from: q, reason: collision with root package name */
    private u3.a f596q;

    /* renamed from: r, reason: collision with root package name */
    private long f597r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f598s;

    /* renamed from: u, reason: collision with root package name */
    private float[] f600u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f601v;

    /* renamed from: z, reason: collision with root package name */
    private int f605z;

    /* renamed from: t, reason: collision with root package name */
    private final float[] f599t = p0.g1.c(null, 1, null);

    /* renamed from: w, reason: collision with root package name */
    private y1.d f602w = y1.f.b(1.0f, 0.0f, 2, null);

    /* renamed from: x, reason: collision with root package name */
    private y1.s f603x = y1.s.f6144m;

    /* renamed from: y, reason: collision with root package name */
    private final r0.a f604y = new r0.a();
    private long A = androidx.compose.ui.graphics.i.f301a.a();
    private boolean E = true;
    private final u3.l I = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.l {
        a() {
            super(1);
        }

        public final void c(r0.f fVar) {
            d2 d2Var = d2.this;
            p0.q0 q0VarN = fVar.a0().n();
            u3.p pVar = d2Var.f595p;
            if (pVar != null) {
                pVar.f(q0VarN, fVar.a0().r());
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((r0.f) obj);
            return i3.x.f2830a;
        }
    }

    public d2(s0.c cVar, p0.d1 d1Var, AndroidComposeView androidComposeView, u3.p pVar, u3.a aVar) {
        this.f592m = cVar;
        this.f593n = d1Var;
        this.f594o = androidComposeView;
        this.f595p = pVar;
        this.f596q = aVar;
        long j5 = Integer.MAX_VALUE;
        this.f597r = y1.q.c((j5 & 4294967295L) | (j5 << 32));
    }

    private final float[] n() {
        float[] fArrC = this.f600u;
        if (fArrC == null) {
            fArrC = p0.g1.c(null, 1, null);
            this.f600u = fArrC;
        }
        if (!this.D) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.D = false;
        float[] fArrO = o();
        if (this.E) {
            return fArrO;
        }
        if (j2.a(fArrO, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] o() {
        t();
        return this.f599t;
    }

    private final void p(boolean z4) {
        if (z4 != this.f601v) {
            this.f601v = z4;
            this.f594o.F0(this, z4);
        }
    }

    private final void s() {
        if (Build.VERSION.SDK_INT >= 26) {
            n3.f745a.a(this.f594o);
        } else {
            this.f594o.invalidate();
        }
    }

    private final void t() {
        if (this.C) {
            s0.c cVar = this.f592m;
            long jB = (cVar.p() & 9223372034707292159L) == 9205357640488583168L ? o0.l.b(y1.r.c(this.f597r)) : cVar.p();
            p0.g1.i(this.f599t, Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), cVar.x(), cVar.y(), 1.0f, cVar.q(), cVar.r(), cVar.s(), cVar.t(), cVar.u(), 1.0f);
            this.C = false;
            this.E = p0.h1.a(this.f599t);
        }
    }

    private final void u() {
        u3.a aVar;
        p0.i1 i1Var = this.B;
        if (i1Var == null) {
            return;
        }
        s0.e.b(this.f592m, i1Var);
        if (!(i1Var instanceof i1.a) || Build.VERSION.SDK_INT >= 33 || (aVar = this.f596q) == null) {
            return;
        }
        aVar.a();
    }

    @Override // d1.j1
    public void a(u3.p pVar, u3.a aVar) {
        p0.d1 d1Var = this.f593n;
        if (d1Var == null) {
            a1.a.c("currently reuse is only supported when we manage the layer lifecycle");
            throw new i3.f();
        }
        if (!this.f592m.z()) {
            a1.a.a("layer should have been released before reuse");
        }
        this.f592m = d1Var.b();
        this.f598s = false;
        this.f595p = pVar;
        this.f596q = aVar;
        this.C = false;
        this.D = false;
        this.E = true;
        p0.g1.h(this.f599t);
        float[] fArr = this.f600u;
        if (fArr != null) {
            p0.g1.h(fArr);
        }
        this.A = androidx.compose.ui.graphics.i.f301a.a();
        this.H = false;
        long j5 = Integer.MAX_VALUE;
        this.f597r = y1.q.c((j5 & 4294967295L) | (j5 << 32));
        this.B = null;
        this.f605z = 0;
    }

    @Override // d1.j1
    public long b(long j5, boolean z4) {
        float[] fArrO;
        if (z4) {
            fArrO = n();
            if (fArrO == null) {
                return o0.f.f3816b.a();
            }
        } else {
            fArrO = o();
        }
        return this.E ? j5 : p0.g1.f(fArrO, j5);
    }

    @Override // d1.j1
    public void c(long j5) {
        if (y1.q.e(j5, this.f597r)) {
            return;
        }
        if (this.f594o.z0()) {
            this.f594o.y(i0.j.f2745a.a());
        }
        this.f597r = j5;
        invalidate();
    }

    @Override // d1.j1
    public void d(p0.q0 q0Var, s0.c cVar) {
        g();
        this.H = this.f592m.v() > 0.0f;
        r0.d dVarA0 = this.f604y.a0();
        dVarA0.o(q0Var);
        dVarA0.s(cVar);
        s0.e.a(this.f604y, this.f592m);
    }

    @Override // d1.j1
    public void e() {
        q(0.0f);
        r(false);
        this.f595p = null;
        this.f596q = null;
        this.f598s = true;
        p(false);
        p0.d1 d1Var = this.f593n;
        if (d1Var != null) {
            d1Var.a(this.f592m);
            this.f594o.K0(this);
        }
    }

    @Override // d1.j1
    public void f(long j5) {
        if (this.f594o.z0()) {
            this.f594o.y(i0.j.f2745a.a());
        }
        this.f592m.e0(j5);
        s();
    }

    @Override // d1.j1
    public void g() {
        if (this.f594o.z0() && m() != 0.0f) {
            this.f594o.y(m());
        }
        if (this.f601v) {
            if (!androidx.compose.ui.graphics.i.c(this.A, androidx.compose.ui.graphics.i.f301a.a()) && !y1.q.e(this.f592m.w(), this.f597r)) {
                s0.c cVar = this.f592m;
                float fD = androidx.compose.ui.graphics.i.d(this.A) * ((int) (this.f597r >> 32));
                float fE = androidx.compose.ui.graphics.i.e(this.A) * ((int) (this.f597r & 4294967295L));
                cVar.R(o0.f.e((Float.floatToRawIntBits(fE) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)));
            }
            this.f592m.E(this.f602w, this.f603x, this.f597r, this.I);
            p(false);
        }
    }

    @Override // d1.j1
    public float[] h() {
        return o();
    }

    @Override // d1.j1
    public boolean i(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        if (this.f592m.l()) {
            return t2.c(this.f592m.o(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // d1.j1
    public void invalidate() {
        if (this.f601v || this.f598s) {
            return;
        }
        this.f594o.invalidate();
        p(true);
    }

    @Override // d1.j1
    public void j(o0.d dVar, boolean z4) {
        float[] fArrN = z4 ? n() : o();
        if (this.E) {
            return;
        }
        if (fArrN == null) {
            dVar.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            p0.g1.g(fArrN, dVar);
        }
    }

    @Override // d1.j1
    public void k(androidx.compose.ui.graphics.g gVar) {
        int iB;
        u3.a aVar;
        int iL = gVar.L() | this.f605z;
        this.f603x = gVar.K();
        this.f602w = gVar.I();
        int i5 = iL & 4096;
        if (i5 != 0) {
            this.A = gVar.j0();
        }
        if ((iL & 1) != 0) {
            this.f592m.Z(gVar.f());
        }
        if ((iL & 2) != 0) {
            this.f592m.a0(gVar.A());
        }
        if ((iL & 4) != 0) {
            this.f592m.J(gVar.d());
        }
        if ((iL & 8) != 0) {
            this.f592m.f0(gVar.o());
        }
        if ((iL & 16) != 0) {
            this.f592m.g0(gVar.h());
        }
        if ((iL & 32) != 0) {
            this.f592m.b0(gVar.Q());
            if (gVar.Q() > 0.0f && !this.H && (aVar = this.f596q) != null) {
                aVar.a();
            }
        }
        if ((iL & 64) != 0) {
            this.f592m.K(gVar.v());
        }
        if ((iL & 128) != 0) {
            this.f592m.d0(gVar.U());
        }
        if ((iL & 1024) != 0) {
            this.f592m.X(gVar.D());
        }
        if ((iL & 256) != 0) {
            this.f592m.V(gVar.q());
        }
        if ((iL & 512) != 0) {
            this.f592m.W(gVar.x());
        }
        if ((iL & 2048) != 0) {
            this.f592m.M(gVar.n());
        }
        if (i5 != 0) {
            if (androidx.compose.ui.graphics.i.c(this.A, androidx.compose.ui.graphics.i.f301a.a())) {
                this.f592m.R(o0.f.f3816b.b());
            } else {
                s0.c cVar = this.f592m;
                float fD = androidx.compose.ui.graphics.i.d(this.A) * ((int) (this.f597r >> 32));
                cVar.R(o0.f.e((Float.floatToRawIntBits(androidx.compose.ui.graphics.i.e(this.A) * ((int) (this.f597r & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)));
            }
        }
        if ((iL & 16384) != 0) {
            this.f592m.N(gVar.z());
        }
        if ((131072 & iL) != 0) {
            s0.c cVar2 = this.f592m;
            gVar.N();
            cVar2.U(null);
        }
        if ((262144 & iL) != 0) {
            this.f592m.O(gVar.F());
        }
        if ((524288 & iL) != 0) {
            this.f592m.L(gVar.w());
        }
        if ((32768 & iL) != 0) {
            s0.c cVar3 = this.f592m;
            int iG = gVar.G();
            d.a aVar2 = androidx.compose.ui.graphics.d.f280a;
            if (androidx.compose.ui.graphics.d.e(iG, aVar2.a())) {
                iB = s0.b.f4747a.a();
            } else if (androidx.compose.ui.graphics.d.e(iG, aVar2.c())) {
                iB = s0.b.f4747a.c();
            } else {
                if (!androidx.compose.ui.graphics.d.e(iG, aVar2.b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iB = s0.b.f4747a.b();
            }
            cVar3.P(iB);
        }
        boolean z4 = true;
        if ((iL & 7963) != 0) {
            this.C = true;
            this.D = true;
        }
        if (v3.n.a(this.B, gVar.M())) {
            z4 = false;
        } else {
            this.B = gVar.M();
            u();
        }
        this.f605z = gVar.L();
        if (iL != 0 || z4) {
            s();
            if (this.f594o.z0()) {
                this.f594o.y(m());
            }
        }
    }

    public float m() {
        return this.F;
    }

    public void q(float f5) {
        this.F = f5;
    }

    public void r(boolean z4) {
        this.G = z4;
    }
}
