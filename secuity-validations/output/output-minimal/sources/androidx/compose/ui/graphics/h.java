package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.l;
import b1.q;
import d1.a1;
import d1.b0;
import d1.c1;
import d1.u1;
import i0.k;
import i3.x;
import p0.s1;
import p0.v1;
import p0.x0;
import p0.y0;
import u3.l;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class h extends k.c implements b0, u1 {
    private float A;
    private float B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private float I;
    private float J;
    private long K;
    private v1 L;
    private boolean M;
    private long N;
    private long O;
    private int P;
    private int Q;
    private y0 R;
    private final boolean S;
    private l T;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements l {
        a() {
            super(1);
        }

        public final void c(f fVar) {
            fVar.l(h.this.f());
            fVar.u(h.this.A());
            fVar.a(h.this.x1());
            fVar.r(h.this.o());
            fVar.j(h.this.h());
            fVar.g(h.this.E1());
            fVar.B(h.this.q());
            fVar.e(h.this.x());
            fVar.i(h.this.D());
            fVar.y(h.this.n());
            fVar.p0(h.this.j0());
            fVar.P(h.this.F1());
            fVar.p(h.this.A1());
            h.this.D1();
            fVar.C(null);
            fVar.k(h.this.y1());
            fVar.t(h.this.G1());
            fVar.v0(h.this.C1());
            fVar.b(h.this.z1());
            fVar.c(h.this.B1());
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((f) obj);
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f299n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ h f300o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.l lVar, h hVar) {
            super(1);
            this.f299n = lVar;
            this.f300o = hVar;
        }

        public final void c(l.a aVar) {
            l.a.b0(aVar, this.f299n, 0, 0, 0.0f, this.f300o.T, 4, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public /* synthetic */ h(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j5, v1 v1Var, boolean z4, s1 s1Var, long j6, long j7, int i5, int i6, y0 y0Var, v3.h hVar) {
        this(f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, j5, v1Var, z4, s1Var, j6, j7, i5, i6, y0Var);
    }

    public final float A() {
        return this.B;
    }

    public final boolean A1() {
        return this.M;
    }

    public final void B(float f5) {
        this.G = f5;
    }

    public final y0 B1() {
        return this.R;
    }

    public final int C1() {
        return this.P;
    }

    public final float D() {
        return this.I;
    }

    public final s1 D1() {
        return null;
    }

    public final float E1() {
        return this.F;
    }

    public final v1 F1() {
        return this.L;
    }

    public final long G1() {
        return this.O;
    }

    public final void H1() {
        a1 a1VarH2 = d1.k.i(this, c1.a(2)).h2();
        if (a1VarH2 != null) {
            a1VarH2.W2(this.T, true);
        }
    }

    public final void P(v1 v1Var) {
        this.L = v1Var;
    }

    @Override // d1.b0
    public q W(androidx.compose.ui.layout.i iVar, b1.o oVar, long j5) {
        androidx.compose.ui.layout.l lVarF = oVar.F(j5);
        return androidx.compose.ui.layout.i.Z(iVar, lVarF.C0(), lVarF.s0(), null, new b(lVarF, this), 4, null);
    }

    public final void a(float f5) {
        this.C = f5;
    }

    @Override // i0.k.c
    public boolean a1() {
        return false;
    }

    public final void b(int i5) {
        this.Q = i5;
    }

    public final void c(y0 y0Var) {
        this.R = y0Var;
    }

    public final void e(float f5) {
        this.H = f5;
    }

    public final float f() {
        return this.A;
    }

    public final void g(float f5) {
        this.F = f5;
    }

    public final float h() {
        return this.E;
    }

    public final void i(float f5) {
        this.I = f5;
    }

    public final void j(float f5) {
        this.E = f5;
    }

    public final long j0() {
        return this.K;
    }

    public final void k(long j5) {
        this.N = j5;
    }

    public final void l(float f5) {
        this.A = f5;
    }

    public final float n() {
        return this.J;
    }

    public final float o() {
        return this.D;
    }

    public final void p(boolean z4) {
        this.M = z4;
    }

    public final void p0(long j5) {
        this.K = j5;
    }

    public final float q() {
        return this.G;
    }

    public final void r(float f5) {
        this.D = f5;
    }

    public final void t(long j5) {
        this.O = j5;
    }

    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.A + ", scaleY=" + this.B + ", alpha = " + this.C + ", translationX=" + this.D + ", translationY=" + this.E + ", shadowElevation=" + this.F + ", rotationX=" + this.G + ", rotationY=" + this.H + ", rotationZ=" + this.I + ", cameraDistance=" + this.J + ", transformOrigin=" + ((Object) i.g(this.K)) + ", shape=" + this.L + ", clip=" + this.M + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) x0.s(this.N)) + ", spotShadowColor=" + ((Object) x0.s(this.O)) + ", compositingStrategy=" + ((Object) d.g(this.P)) + ", blendMode=" + ((Object) c.G(this.Q)) + ", colorFilter=" + this.R + ')';
    }

    public final void u(float f5) {
        this.B = f5;
    }

    @Override // d1.u1
    public boolean v() {
        return this.S;
    }

    public final void v0(int i5) {
        this.P = i5;
    }

    public final float x() {
        return this.H;
    }

    public final float x1() {
        return this.C;
    }

    public final void y(float f5) {
        this.J = f5;
    }

    public final long y1() {
        return this.N;
    }

    public final int z1() {
        return this.Q;
    }

    private h(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j5, v1 v1Var, boolean z4, s1 s1Var, long j6, long j7, int i5, int i6, y0 y0Var) {
        this.A = f5;
        this.B = f6;
        this.C = f7;
        this.D = f8;
        this.E = f9;
        this.F = f10;
        this.G = f11;
        this.H = f12;
        this.I = f13;
        this.J = f14;
        this.K = j5;
        this.L = v1Var;
        this.M = z4;
        this.N = j6;
        this.O = j7;
        this.P = i5;
        this.Q = i6;
        this.R = y0Var;
        this.T = new a();
    }

    public final void C(s1 s1Var) {
    }

    @Override // d1.u1
    public void q0(k1.b0 b0Var) {
    }
}
