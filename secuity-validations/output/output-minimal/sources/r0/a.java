package r0;

import i3.l;
import p0.b1;
import p0.k0;
import p0.k1;
import p0.l1;
import p0.m1;
import p0.o0;
import p0.q0;
import p0.w1;
import p0.x0;
import p0.x1;
import p0.y0;
import v3.n;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: m, reason: collision with root package name */
    private final C0081a f4360m = new C0081a(null, null, null, 0, 15, null);

    /* renamed from: n, reason: collision with root package name */
    private final d f4361n = new b();

    /* renamed from: o, reason: collision with root package name */
    private k1 f4362o;

    /* renamed from: p, reason: collision with root package name */
    private k1 f4363p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: r0.a$a, reason: collision with other inner class name */
    public static final class C0081a {

        /* renamed from: a, reason: collision with root package name */
        private y1.d f4364a;

        /* renamed from: b, reason: collision with root package name */
        private s f4365b;

        /* renamed from: c, reason: collision with root package name */
        private q0 f4366c;

        /* renamed from: d, reason: collision with root package name */
        private long f4367d;

        public /* synthetic */ C0081a(y1.d dVar, s sVar, q0 q0Var, long j5, v3.h hVar) {
            this(dVar, sVar, q0Var, j5);
        }

        public final y1.d a() {
            return this.f4364a;
        }

        public final s b() {
            return this.f4365b;
        }

        public final q0 c() {
            return this.f4366c;
        }

        public final long d() {
            return this.f4367d;
        }

        public final q0 e() {
            return this.f4366c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0081a)) {
                return false;
            }
            C0081a c0081a = (C0081a) obj;
            return n.a(this.f4364a, c0081a.f4364a) && this.f4365b == c0081a.f4365b && n.a(this.f4366c, c0081a.f4366c) && o0.k.f(this.f4367d, c0081a.f4367d);
        }

        public final y1.d f() {
            return this.f4364a;
        }

        public final s g() {
            return this.f4365b;
        }

        public final long h() {
            return this.f4367d;
        }

        public int hashCode() {
            return (((((this.f4364a.hashCode() * 31) + this.f4365b.hashCode()) * 31) + this.f4366c.hashCode()) * 31) + o0.k.h(this.f4367d);
        }

        public final void i(q0 q0Var) {
            this.f4366c = q0Var;
        }

        public final void j(y1.d dVar) {
            this.f4364a = dVar;
        }

        public final void k(s sVar) {
            this.f4365b = sVar;
        }

        public final void l(long j5) {
            this.f4367d = j5;
        }

        public String toString() {
            return "DrawParams(density=" + this.f4364a + ", layoutDirection=" + this.f4365b + ", canvas=" + this.f4366c + ", size=" + ((Object) o0.k.j(this.f4367d)) + ')';
        }

        private C0081a(y1.d dVar, s sVar, q0 q0Var, long j5) {
            this.f4364a = dVar;
            this.f4365b = sVar;
            this.f4366c = q0Var;
            this.f4367d = j5;
        }

        public /* synthetic */ C0081a(y1.d dVar, s sVar, q0 q0Var, long j5, int i5, v3.h hVar) {
            this((i5 & 1) != 0 ? e.a() : dVar, (i5 & 2) != 0 ? s.f6144m : sVar, (i5 & 4) != 0 ? i.f4377a : q0Var, (i5 & 8) != 0 ? o0.k.f3837b.b() : j5, null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements d {

        /* renamed from: a, reason: collision with root package name */
        private final h f4368a = r0.b.b(this);

        /* renamed from: b, reason: collision with root package name */
        private s0.c f4369b;

        b() {
        }

        @Override // r0.d
        public void a(s sVar) {
            a.this.F().k(sVar);
        }

        @Override // r0.d
        public void b(y1.d dVar) {
            a.this.F().j(dVar);
        }

        @Override // r0.d
        public y1.d getDensity() {
            return a.this.F().f();
        }

        @Override // r0.d
        public s getLayoutDirection() {
            return a.this.F().g();
        }

        @Override // r0.d
        public long m() {
            return a.this.F().h();
        }

        @Override // r0.d
        public q0 n() {
            return a.this.F().e();
        }

        @Override // r0.d
        public void o(q0 q0Var) {
            a.this.F().i(q0Var);
        }

        @Override // r0.d
        public h p() {
            return this.f4368a;
        }

        @Override // r0.d
        public void q(long j5) {
            a.this.F().l(j5);
        }

        @Override // r0.d
        public s0.c r() {
            return this.f4369b;
        }

        @Override // r0.d
        public void s(s0.c cVar) {
            this.f4369b = cVar;
        }
    }

    private final long G(long j5, float f5) {
        return f5 == 1.0f ? j5 : x0.j(j5, x0.m(j5) * f5, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final k1 I() {
        k1 k1Var = this.f4362o;
        if (k1Var != null) {
            return k1Var;
        }
        k1 k1VarA = k0.a();
        k1VarA.A(l1.f4033a.a());
        this.f4362o = k1VarA;
        return k1VarA;
    }

    private final k1 K() {
        k1 k1Var = this.f4363p;
        if (k1Var != null) {
            return k1Var;
        }
        k1 k1VarA = k0.a();
        k1VarA.A(l1.f4033a.b());
        this.f4363p = k1VarA;
        return k1VarA;
    }

    private final k1 L(g gVar) {
        if (n.a(gVar, j.f4378a)) {
            return I();
        }
        if (!(gVar instanceof k)) {
            throw new l();
        }
        k1 k1VarK = K();
        k kVar = (k) gVar;
        if (k1VarK.J() != kVar.e()) {
            k1VarK.H(kVar.e());
        }
        if (!w1.e(k1VarK.w(), kVar.a())) {
            k1VarK.y(kVar.a());
        }
        if (k1VarK.B() != kVar.c()) {
            k1VarK.I(kVar.c());
        }
        if (!x1.e(k1VarK.t(), kVar.b())) {
            k1VarK.z(kVar.b());
        }
        k1VarK.D();
        kVar.d();
        if (!n.a(null, null)) {
            kVar.d();
            k1VarK.x(null);
        }
        return k1VarK;
    }

    private final k1 d(long j5, g gVar, float f5, y0 y0Var, int i5, int i6) {
        k1 k1VarL = L(gVar);
        long jG = G(j5, f5);
        if (!x0.l(k1VarL.e(), jG)) {
            k1VarL.C(jG);
        }
        if (k1VarL.G() != null) {
            k1VarL.F(null);
        }
        if (!n.a(k1VarL.m(), y0Var)) {
            k1VarL.c(y0Var);
        }
        if (!androidx.compose.ui.graphics.c.E(k1VarL.s(), i5)) {
            k1VarL.b(i5);
        }
        if (!b1.d(k1VarL.v(), i6)) {
            k1VarL.u(i6);
        }
        return k1VarL;
    }

    static /* synthetic */ k1 v(a aVar, long j5, g gVar, float f5, y0 y0Var, int i5, int i6, int i7, Object obj) {
        return aVar.d(j5, gVar, f5, y0Var, i5, (i7 & 32) != 0 ? f.f4373j.b() : i6);
    }

    private final k1 w(o0 o0Var, g gVar, float f5, y0 y0Var, int i5, int i6) {
        k1 k1VarL = L(gVar);
        if (o0Var != null) {
            o0Var.a(m(), k1VarL, f5);
        } else {
            if (k1VarL.G() != null) {
                k1VarL.F(null);
            }
            long jE = k1VarL.e();
            x0.a aVar = x0.f4075b;
            if (!x0.l(jE, aVar.a())) {
                k1VarL.C(aVar.a());
            }
            if (k1VarL.d() != f5) {
                k1VarL.a(f5);
            }
        }
        if (!n.a(k1VarL.m(), y0Var)) {
            k1VarL.c(y0Var);
        }
        if (!androidx.compose.ui.graphics.c.E(k1VarL.s(), i5)) {
            k1VarL.b(i5);
        }
        if (!b1.d(k1VarL.v(), i6)) {
            k1VarL.u(i6);
        }
        return k1VarL;
    }

    static /* synthetic */ k1 z(a aVar, o0 o0Var, g gVar, float f5, y0 y0Var, int i5, int i6, int i7, Object obj) {
        if ((i7 & 32) != 0) {
            i6 = f.f4373j.b();
        }
        return aVar.w(o0Var, gVar, f5, y0Var, i5, i6);
    }

    @Override // r0.f
    public void D0(long j5, long j6, long j7, long j8, g gVar, float f5, y0 y0Var, int i5) {
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        this.f4360m.e().b(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j7 & 4294967295L)), Float.intBitsToFloat((int) (j8 >> 32)), Float.intBitsToFloat((int) (j8 & 4294967295L)), v(this, j5, gVar, f5, y0Var, i5, 0, 32, null));
    }

    @Override // r0.f
    public void E(long j5, long j6, long j7, float f5, g gVar, y0 y0Var, int i5) {
        int i6 = (int) (j6 >> 32);
        int i7 = (int) (j6 & 4294967295L);
        this.f4360m.e().l(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j7 & 4294967295L)), v(this, j5, gVar, f5, y0Var, i5, 0, 32, null));
    }

    public final C0081a F() {
        return this.f4360m;
    }

    @Override // r0.f
    public void H(m1 m1Var, o0 o0Var, float f5, g gVar, y0 y0Var, int i5) {
        this.f4360m.e().n(m1Var, z(this, o0Var, gVar, f5, y0Var, i5, 0, 32, null));
    }

    @Override // r0.f
    public void H0(o0 o0Var, long j5, long j6, long j7, float f5, g gVar, y0 y0Var, int i5) {
        int i6 = (int) (j5 >> 32);
        int i7 = (int) (j5 & 4294967295L);
        this.f4360m.e().b(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j6 & 4294967295L)), Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)), z(this, o0Var, gVar, f5, y0Var, i5, 0, 32, null));
    }

    @Override // y1.k
    public float J() {
        return this.f4360m.f().J();
    }

    @Override // r0.f
    public void R0(m1 m1Var, long j5, float f5, g gVar, y0 y0Var, int i5) {
        this.f4360m.e().n(m1Var, v(this, j5, gVar, f5, y0Var, i5, 0, 32, null));
    }

    @Override // r0.f
    public d a0() {
        return this.f4361n;
    }

    @Override // r0.f
    public void e0(o0 o0Var, long j5, long j6, float f5, g gVar, y0 y0Var, int i5) {
        int i6 = (int) (j5 >> 32);
        int i7 = (int) (j5 & 4294967295L);
        this.f4360m.e().l(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j6 & 4294967295L)), z(this, o0Var, gVar, f5, y0Var, i5, 0, 32, null));
    }

    @Override // y1.d
    public float getDensity() {
        return this.f4360m.f().getDensity();
    }

    @Override // r0.f
    public s getLayoutDirection() {
        return this.f4360m.g();
    }
}
