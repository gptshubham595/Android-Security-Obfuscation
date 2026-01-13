package androidx.compose.ui.graphics;

import o0.k;
import p0.e1;
import p0.i1;
import p0.r1;
import p0.s1;
import p0.v1;
import p0.x0;
import p0.y0;
import v3.n;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g implements f {
    private boolean B;
    private y0 G;
    private i1 I;

    /* renamed from: m, reason: collision with root package name */
    private int f284m;

    /* renamed from: q, reason: collision with root package name */
    private float f288q;

    /* renamed from: r, reason: collision with root package name */
    private float f289r;

    /* renamed from: s, reason: collision with root package name */
    private float f290s;

    /* renamed from: v, reason: collision with root package name */
    private float f293v;

    /* renamed from: w, reason: collision with root package name */
    private float f294w;

    /* renamed from: x, reason: collision with root package name */
    private float f295x;

    /* renamed from: n, reason: collision with root package name */
    private float f285n = 1.0f;

    /* renamed from: o, reason: collision with root package name */
    private float f286o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    private float f287p = 1.0f;

    /* renamed from: t, reason: collision with root package name */
    private long f291t = e1.a();

    /* renamed from: u, reason: collision with root package name */
    private long f292u = e1.a();

    /* renamed from: y, reason: collision with root package name */
    private float f296y = 8.0f;

    /* renamed from: z, reason: collision with root package name */
    private long f297z = i.f301a.a();
    private v1 A = r1.a();
    private int C = d.f280a.a();
    private long D = k.f3837b.a();
    private y1.d E = y1.f.b(1.0f, 0.0f, 2, null);
    private s F = s.f6144m;
    private int H = c.f254a.B();

    @Override // androidx.compose.ui.graphics.f
    public float A() {
        return this.f286o;
    }

    @Override // androidx.compose.ui.graphics.f
    public void B(float f5) {
        if (this.f293v == f5) {
            return;
        }
        this.f284m |= 256;
        this.f293v = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void C(s1 s1Var) {
        if (n.a(null, s1Var)) {
            return;
        }
        this.f284m |= 131072;
    }

    @Override // androidx.compose.ui.graphics.f
    public float D() {
        return this.f295x;
    }

    public y0 F() {
        return this.G;
    }

    public int G() {
        return this.C;
    }

    public final y1.d I() {
        return this.E;
    }

    @Override // y1.k
    public float J() {
        return this.E.J();
    }

    public final s K() {
        return this.F;
    }

    public final int L() {
        return this.f284m;
    }

    public final i1 M() {
        return this.I;
    }

    public s1 N() {
        return null;
    }

    @Override // androidx.compose.ui.graphics.f
    public void P(v1 v1Var) {
        if (n.a(this.A, v1Var)) {
            return;
        }
        this.f284m |= 8192;
        this.A = v1Var;
    }

    public float Q() {
        return this.f290s;
    }

    public v1 T() {
        return this.A;
    }

    public long U() {
        return this.f292u;
    }

    public final void W() {
        l(1.0f);
        u(1.0f);
        a(1.0f);
        r(0.0f);
        j(0.0f);
        g(0.0f);
        k(e1.a());
        t(e1.a());
        B(0.0f);
        e(0.0f);
        i(0.0f);
        y(8.0f);
        p0(i.f301a.a());
        P(r1.a());
        p(false);
        C(null);
        c(null);
        b(c.f254a.B());
        v0(d.f280a.a());
        c0(k.f3837b.a());
        this.I = null;
        this.f284m = 0;
    }

    public final void X(y1.d dVar) {
        this.E = dVar;
    }

    @Override // androidx.compose.ui.graphics.f
    public void a(float f5) {
        if (this.f287p == f5) {
            return;
        }
        this.f284m |= 4;
        this.f287p = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void b(int i5) {
        if (c.E(this.H, i5)) {
            return;
        }
        this.f284m |= 524288;
        this.H = i5;
    }

    public final void b0(s sVar) {
        this.F = sVar;
    }

    @Override // androidx.compose.ui.graphics.f
    public void c(y0 y0Var) {
        if (n.a(this.G, y0Var)) {
            return;
        }
        this.f284m |= 262144;
        this.G = y0Var;
    }

    public void c0(long j5) {
        this.D = j5;
    }

    public float d() {
        return this.f287p;
    }

    public final void d0() {
        this.I = T().a(m(), this.F, this.E);
    }

    @Override // androidx.compose.ui.graphics.f
    public void e(float f5) {
        if (this.f294w == f5) {
            return;
        }
        this.f284m |= 512;
        this.f294w = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public float f() {
        return this.f285n;
    }

    @Override // androidx.compose.ui.graphics.f
    public void g(float f5) {
        if (this.f290s == f5) {
            return;
        }
        this.f284m |= 32;
        this.f290s = f5;
    }

    @Override // y1.d
    public float getDensity() {
        return this.E.getDensity();
    }

    @Override // androidx.compose.ui.graphics.f
    public float h() {
        return this.f289r;
    }

    @Override // androidx.compose.ui.graphics.f
    public void i(float f5) {
        if (this.f295x == f5) {
            return;
        }
        this.f284m |= 1024;
        this.f295x = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void j(float f5) {
        if (this.f289r == f5) {
            return;
        }
        this.f284m |= 16;
        this.f289r = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public long j0() {
        return this.f297z;
    }

    @Override // androidx.compose.ui.graphics.f
    public void k(long j5) {
        if (x0.l(this.f291t, j5)) {
            return;
        }
        this.f284m |= 64;
        this.f291t = j5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void l(float f5) {
        if (this.f285n == f5) {
            return;
        }
        this.f284m |= 1;
        this.f285n = f5;
    }

    public long m() {
        return this.D;
    }

    @Override // androidx.compose.ui.graphics.f
    public float n() {
        return this.f296y;
    }

    @Override // androidx.compose.ui.graphics.f
    public float o() {
        return this.f288q;
    }

    @Override // androidx.compose.ui.graphics.f
    public void p(boolean z4) {
        if (this.B != z4) {
            this.f284m |= 16384;
            this.B = z4;
        }
    }

    @Override // androidx.compose.ui.graphics.f
    public void p0(long j5) {
        if (i.c(this.f297z, j5)) {
            return;
        }
        this.f284m |= 4096;
        this.f297z = j5;
    }

    @Override // androidx.compose.ui.graphics.f
    public float q() {
        return this.f293v;
    }

    @Override // androidx.compose.ui.graphics.f
    public void r(float f5) {
        if (this.f288q == f5) {
            return;
        }
        this.f284m |= 8;
        this.f288q = f5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void t(long j5) {
        if (x0.l(this.f292u, j5)) {
            return;
        }
        this.f284m |= 128;
        this.f292u = j5;
    }

    @Override // androidx.compose.ui.graphics.f
    public void u(float f5) {
        if (this.f286o == f5) {
            return;
        }
        this.f284m |= 2;
        this.f286o = f5;
    }

    public long v() {
        return this.f291t;
    }

    @Override // androidx.compose.ui.graphics.f
    public void v0(int i5) {
        if (d.e(this.C, i5)) {
            return;
        }
        this.f284m |= 32768;
        this.C = i5;
    }

    public int w() {
        return this.H;
    }

    @Override // androidx.compose.ui.graphics.f
    public float x() {
        return this.f294w;
    }

    @Override // androidx.compose.ui.graphics.f
    public void y(float f5) {
        if (this.f296y == f5) {
            return;
        }
        this.f284m |= 2048;
        this.f296y = f5;
    }

    public boolean z() {
        return this.B;
    }
}
