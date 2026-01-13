package l1;

import android.os.Trace;
import d1.a1;
import d1.c1;
import d1.g0;
import d1.j1;
import d1.t0;
import i.j0;
import i.m;
import i0.g;
import i3.x;
import o0.f;
import p0.g1;
import p0.h1;
import v3.o;
import y1.m;
import y1.n;
import y1.q;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final m f3376a;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3380e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3381f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3382g;

    /* renamed from: h, reason: collision with root package name */
    private Object f3383h;

    /* renamed from: b, reason: collision with root package name */
    private final l1.a f3377b = new l1.a();

    /* renamed from: c, reason: collision with root package name */
    private final d f3378c = new d();

    /* renamed from: d, reason: collision with root package name */
    private final j0 f3379d = new j0(0, 1, null);

    /* renamed from: i, reason: collision with root package name */
    private long f3384i = -1;

    /* renamed from: j, reason: collision with root package name */
    private final u3.a f3385j = new a();

    /* renamed from: k, reason: collision with root package name */
    private final o0.d f3386k = new o0.d(0.0f, 0.0f, 0.0f, 0.0f);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements u3.a {
        a() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return x.f2830a;
        }

        public final void c() {
            b.this.f3383h = null;
            b bVar = b.this;
            Trace.beginSection("OnPositionedDispatch");
            try {
                bVar.d();
                x xVar = x.f2830a;
            } finally {
                Trace.endSection();
            }
        }
    }

    public b(m mVar) {
        this.f3376a = mVar;
    }

    private final long b(a1 a1Var, long j5) {
        j1 j1VarA2 = a1Var.a2();
        if (j1VarA2 == null) {
            return j5;
        }
        float[] fArrH = j1VarA2.h();
        int iC = c.c(fArrH);
        if (iC == 3) {
            return j5;
        }
        if ((iC & 2) == 0) {
            return y1.m.f6131b.a();
        }
        float fG = y1.m.g(j5);
        float fH = y1.m.h(j5);
        return n.d(g1.f(fArrH, f.e((Float.floatToRawIntBits(fH) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32))));
    }

    private final void c(a1 a1Var, o0.d dVar) {
        while (a1Var != null) {
            j1 j1VarA2 = a1Var.a2();
            if (j1VarA2 != null) {
                float[] fArrH = j1VarA2.h();
                if (!h1.a(fArrH)) {
                    g1.g(fArrH, dVar);
                }
            }
            long jI1 = a1Var.i1();
            float fG = y1.m.g(jI1);
            float fH = y1.m.h(jI1);
            dVar.m(f.e((Float.floatToRawIntBits(fG) << 32) | (Float.floatToRawIntBits(fH) & 4294967295L)));
            a1Var = a1Var.i2();
        }
    }

    private final void f(g0 g0Var, boolean z4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int iY = g0Var.y();
        if (!z4) {
            i9 = i5;
            i10 = i6;
            i11 = i7;
            i12 = i8;
            if (!this.f3377b.f(iY, i9, i10, i11, i12)) {
            }
            i();
        }
        i9 = i5;
        i10 = i6;
        i11 = i7;
        i12 = i8;
        g0 g0VarX0 = g0Var.x0();
        this.f3377b.d(iY, i9, i10, i11, i12, g0VarX0 != null ? g0VarX0.y() : -1, g0Var.r0().p(c1.a(1024)), g0Var.r0().p(c1.a(16)));
        i();
    }

    private final void g(g0 g0Var, boolean z4) {
        a1 a1VarT0 = g0Var.t0();
        t0 t0VarK0 = g0Var.k0();
        int iA0 = t0VarK0.A0();
        int iU0 = t0VarK0.u0();
        o0.d dVar = this.f3386k;
        dVar.g(0.0f, 0.0f, iA0, iU0);
        c(a1VarT0, dVar);
        int iB = (int) dVar.b();
        int iD = (int) dVar.d();
        int iC = (int) dVar.c();
        int iA = (int) dVar.a();
        int iY = g0Var.y();
        if (z4 || !this.f3377b.i(iY, iB, iD, iC, iA)) {
            g0 g0VarX0 = g0Var.x0();
            this.f3377b.d(iY, iB, iD, iC, iA, g0VarX0 != null ? g0VarX0.y() : -1, g0Var.r0().p(c1.a(1024)), g0Var.r0().p(c1.a(16)));
        }
        i();
    }

    private final void h(g0 g0Var) {
        x.c cVarF0 = g0Var.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var2 = (g0) objArr[i5];
            g(g0Var2, false);
            h(g0Var2);
        }
    }

    private final long m(g0 g0Var) {
        a1 a1VarT0 = g0Var.t0();
        long jB = y1.m.f6131b.b();
        for (a1 a1VarX = g0Var.X(); a1VarX != null && a1VarX != a1VarT0; a1VarX = a1VarX.i2()) {
            long jB2 = b(a1VarX, jB);
            m.a aVar = y1.m.f6131b;
            if (y1.m.f(jB2, aVar.a())) {
                return aVar.a();
            }
            jB = y1.m.k(jB2, a1VarX.i1());
        }
        return jB;
    }

    private final void n(g0 g0Var) {
        long jU0;
        a1 a1VarT0 = g0Var.t0();
        m.a aVar = y1.m.f6131b;
        long jB = b(a1VarT0, aVar.b());
        if (!c.d(jB)) {
            g0Var.I1(aVar.a());
            return;
        }
        long jK = y1.m.k(jB, a1VarT0.i1());
        g0 g0VarX0 = g0Var.x0();
        if (g0VarX0 != null) {
            if (!c.d(g0VarX0.s0())) {
                n(g0VarX0);
            }
            long jS0 = g0VarX0.s0();
            if (c.d(jS0)) {
                if (g0VarX0.v0()) {
                    jU0 = m(g0VarX0);
                    g0VarX0.J1(jU0);
                    g0VarX0.K1(false);
                } else {
                    jU0 = g0VarX0.u0();
                }
                jK = !c.d(jU0) ? aVar.a() : y1.m.k(y1.m.k(jS0, jU0), jK);
            } else {
                jK = aVar.a();
            }
        }
        g0Var.I1(jK);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.b.d():void");
    }

    public final l1.a e() {
        return this.f3377b;
    }

    public final void i() {
        this.f3380e = true;
    }

    public final void j(g0 g0Var) {
        this.f3380e = true;
        this.f3377b.e(g0Var.y());
        p(true);
    }

    public final void k(g0 g0Var) {
        if (g.f2729b) {
            long jM = m(g0Var);
            if (!c.d(jM)) {
                h(g0Var);
                return;
            }
            g0Var.J1(jM);
            g0Var.K1(false);
            x.c cVarF0 = g0Var.F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                l((g0) objArr[i5], false);
            }
            j(g0Var);
        }
    }

    public final void l(g0 g0Var, boolean z4) {
        if (g.f2729b) {
            t0 t0VarK0 = g0Var.k0();
            int iA0 = t0VarK0.A0();
            int iU0 = t0VarK0.u0();
            long jS0 = g0Var.s0();
            long jB0 = g0Var.b0();
            int i5 = (int) (jB0 >> 32);
            int i6 = (int) (jB0 & 4294967295L);
            n(g0Var);
            long jS02 = g0Var.s0();
            if (!c.d(jS02)) {
                g(g0Var, z4);
                return;
            }
            g0Var.F1(q.c((iA0 << 32) | (4294967295L & iU0)));
            int iG = y1.m.g(jS02);
            int iH = y1.m.h(jS02);
            int i7 = iG + iA0;
            int i8 = iH + iU0;
            if (!z4 && y1.m.f(jS02, jS0) && i5 == iA0 && i6 == iU0) {
                return;
            }
            f(g0Var, z4, iG, iH, i7, i8);
        }
    }

    public final void o(g0 g0Var) {
        this.f3377b.g(g0Var.y());
        i();
        this.f3382g = true;
    }

    public final void p(boolean z4) {
        boolean z5 = (z4 && this.f3383h == null) ? false : true;
        long jD = this.f3378c.d();
        if (jD >= 0 || !z5) {
            if (this.f3384i == jD && z5) {
                return;
            }
            Object obj = this.f3383h;
            if (obj != null) {
                i0.b.e(obj);
            }
            long jB = i0.b.b();
            long jMax = Math.max(jD, 16 + jB);
            this.f3384i = jMax;
            this.f3383h = i0.b.c(jMax - jB, this.f3385j);
        }
    }

    public final void q(g0 g0Var, boolean z4, boolean z5) {
        if (g0Var.w()) {
            this.f3377b.j(g0Var.y(), z4, z5);
        }
    }

    public final void r(long j5, long j6, float[] fArr, int i5, int i6) {
        int iC = c.c(fArr);
        d dVar = this.f3378c;
        if ((iC & 2) != 0) {
            fArr = null;
        }
        this.f3381f = dVar.g(j5, j6, fArr, i5, i6) || this.f3381f;
    }
}
