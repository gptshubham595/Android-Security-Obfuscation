package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o2 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f3681d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final o2 f3682e = new o2(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, 16777215, null);

    /* renamed from: a, reason: collision with root package name */
    private final f2 f3683a;

    /* renamed from: b, reason: collision with root package name */
    private final z f3684b;

    /* renamed from: c, reason: collision with root package name */
    private final e0 f3685c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final o2 a() {
            return o2.f3682e;
        }

        private a() {
        }
    }

    public /* synthetic */ o2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, e0 e0Var, x1.g gVar2, int i7, int i8, x1.r rVar2, v3.h hVar2) {
        this(j5, j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, gVar, i5, i6, j9, qVar2, e0Var, gVar2, i7, i8, rVar2);
    }

    public static /* synthetic */ o2 c(o2 o2Var, long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, e0 e0Var, x1.g gVar2, int i7, int i8, x1.r rVar2, int i9, Object obj) {
        x1.r rVarK;
        int i10;
        long jG = (i9 & 1) != 0 ? o2Var.f3683a.g() : j5;
        long jK = (i9 & 2) != 0 ? o2Var.f3683a.k() : j6;
        q1.r rVarN = (i9 & 4) != 0 ? o2Var.f3683a.n() : rVar;
        q1.p pVarL = (i9 & 8) != 0 ? o2Var.f3683a.l() : pVar;
        q1.q qVarM = (i9 & 16) != 0 ? o2Var.f3683a.m() : qVar;
        q1.h hVarI = (i9 & 32) != 0 ? o2Var.f3683a.i() : hVar;
        String strJ = (i9 & 64) != 0 ? o2Var.f3683a.j() : str;
        long jO = (i9 & 128) != 0 ? o2Var.f3683a.o() : j7;
        x1.a aVarE = (i9 & 256) != 0 ? o2Var.f3683a.e() : aVar;
        x1.p pVarU = (i9 & 512) != 0 ? o2Var.f3683a.u() : pVar2;
        t1.e eVarP = (i9 & 1024) != 0 ? o2Var.f3683a.p() : eVar;
        long j10 = jG;
        long jD = (i9 & 2048) != 0 ? o2Var.f3683a.d() : j8;
        x1.j jVarS = (i9 & 4096) != 0 ? o2Var.f3683a.s() : jVar;
        p0.u1 u1VarR = (i9 & 8192) != 0 ? o2Var.f3683a.r() : u1Var;
        x1.j jVar2 = jVarS;
        r0.g gVarH = (i9 & 16384) != 0 ? o2Var.f3683a.h() : gVar;
        int iH = (i9 & 32768) != 0 ? o2Var.f3684b.h() : i5;
        int i11 = (i9 & 65536) != 0 ? o2Var.f3684b.i() : i6;
        long jE = (i9 & 131072) != 0 ? o2Var.f3684b.e() : j9;
        x1.q qVarJ = (i9 & 262144) != 0 ? o2Var.f3684b.j() : qVar2;
        e0 e0Var2 = (i9 & 524288) != 0 ? o2Var.f3685c : e0Var;
        x1.g gVarF = (i9 & 1048576) != 0 ? o2Var.f3684b.f() : gVar2;
        int iD = (i9 & 2097152) != 0 ? o2Var.f3684b.d() : i7;
        int iC = (i9 & 4194304) != 0 ? o2Var.f3684b.c() : i8;
        if ((i9 & 8388608) != 0) {
            i10 = iC;
            rVarK = o2Var.f3684b.k();
        } else {
            rVarK = rVar2;
            i10 = iC;
        }
        return o2Var.b(j10, jK, rVarN, pVarL, qVarM, hVarI, strJ, jO, aVarE, pVarU, eVarP, jD, jVar2, u1VarR, gVarH, iH, i11, jE, qVarJ, e0Var2, gVarF, iD, i10, rVarK);
    }

    public final x1.j A() {
        return this.f3683a.s();
    }

    public final int B() {
        return this.f3684b.i();
    }

    public final x1.p C() {
        return this.f3683a.u();
    }

    public final x1.q D() {
        return this.f3684b.j();
    }

    public final x1.r E() {
        return this.f3684b.k();
    }

    public final boolean F(o2 o2Var) {
        return this == o2Var || this.f3683a.w(o2Var.f3683a);
    }

    public final boolean G(o2 o2Var) {
        if (this != o2Var) {
            return v3.n.a(this.f3684b, o2Var.f3684b) && this.f3683a.v(o2Var.f3683a);
        }
        return true;
    }

    public final o2 H(z zVar) {
        return new o2(M(), L().l(zVar));
    }

    public final o2 I(o2 o2Var) {
        return (o2Var == null || v3.n.a(o2Var, f3682e)) ? this : new o2(M().x(o2Var.M()), L().l(o2Var.L()));
    }

    public final o2 J(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, x1.g gVar2, int i7, int i8, e0 e0Var, x1.r rVar2) {
        f2 f2Var = this.f3683a;
        if (e0Var != null) {
            e0Var.b();
        }
        f2 f2VarB = h2.b(f2Var, j5, null, Float.NaN, j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, null, gVar);
        z zVarA = a0.a(this.f3684b, i5, i6, j9, qVar2, e0Var != null ? e0Var.a() : null, gVar2, i7, i8, rVar2);
        return (this.f3683a == f2VarB && this.f3684b == zVarA) ? this : new o2(f2VarB, zVarA);
    }

    public final z L() {
        return this.f3684b;
    }

    public final f2 M() {
        return this.f3683a;
    }

    public final o2 b(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, e0 e0Var, x1.g gVar2, int i7, int i8, x1.r rVar2) {
        x1.o oVarT = p0.x0.l(j5, this.f3683a.g()) ? this.f3683a.t() : x1.o.f6072a.b(j5);
        if (e0Var != null) {
            e0Var.b();
        }
        return new o2(new f2(oVarT, j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, (d0) null, gVar, (v3.h) null), new z(i5, i6, j9, qVar2, e0Var != null ? e0Var.a() : null, gVar2, i7, i8, rVar2, null), e0Var);
    }

    public final float d() {
        return this.f3683a.c();
    }

    public final long e() {
        return this.f3683a.d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return v3.n.a(this.f3683a, o2Var.f3683a) && v3.n.a(this.f3684b, o2Var.f3684b) && v3.n.a(this.f3685c, o2Var.f3685c);
    }

    public final x1.a f() {
        return this.f3683a.e();
    }

    public final p0.o0 g() {
        return this.f3683a.f();
    }

    public final long h() {
        return this.f3683a.g();
    }

    public int hashCode() {
        int iHashCode = ((this.f3683a.hashCode() * 31) + this.f3684b.hashCode()) * 31;
        e0 e0Var = this.f3685c;
        return iHashCode + (e0Var != null ? e0Var.hashCode() : 0);
    }

    public final r0.g i() {
        return this.f3683a.h();
    }

    public final q1.h j() {
        return this.f3683a.i();
    }

    public final String k() {
        return this.f3683a.j();
    }

    public final long l() {
        return this.f3683a.k();
    }

    public final q1.p m() {
        return this.f3683a.l();
    }

    public final q1.q n() {
        return this.f3683a.m();
    }

    public final q1.r o() {
        return this.f3683a.n();
    }

    public final int p() {
        return this.f3684b.c();
    }

    public final long q() {
        return this.f3683a.o();
    }

    public final int r() {
        return this.f3684b.d();
    }

    public final long s() {
        return this.f3684b.e();
    }

    public final x1.g t() {
        return this.f3684b.f();
    }

    public String toString() {
        return "TextStyle(color=" + ((Object) p0.x0.s(h())) + ", brush=" + g() + ", alpha=" + d() + ", fontSize=" + ((Object) y1.u.j(l())) + ", fontWeight=" + o() + ", fontStyle=" + m() + ", fontSynthesis=" + n() + ", fontFamily=" + j() + ", fontFeatureSettings=" + k() + ", letterSpacing=" + ((Object) y1.u.j(q())) + ", baselineShift=" + f() + ", textGeometricTransform=" + C() + ", localeList=" + u() + ", background=" + ((Object) p0.x0.s(e())) + ", textDecoration=" + A() + ", shadow=" + x() + ", drawStyle=" + i() + ", textAlign=" + ((Object) x1.i.m(z())) + ", textDirection=" + ((Object) x1.k.l(B())) + ", lineHeight=" + ((Object) y1.u.j(s())) + ", textIndent=" + D() + ", platformStyle=" + this.f3685c + ", lineHeightStyle=" + t() + ", lineBreak=" + ((Object) x1.e.k(r())) + ", hyphens=" + ((Object) x1.d.i(p())) + ", textMotion=" + E() + ')';
    }

    public final t1.e u() {
        return this.f3683a.p();
    }

    public final z v() {
        return this.f3684b;
    }

    public final e0 w() {
        return this.f3685c;
    }

    public final p0.u1 x() {
        return this.f3683a.r();
    }

    public final f2 y() {
        return this.f3683a;
    }

    public final int z() {
        return this.f3684b.h();
    }

    public o2(f2 f2Var, z zVar, e0 e0Var) {
        this.f3683a = f2Var;
        this.f3684b = zVar;
        this.f3685c = e0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o2(f2 f2Var, z zVar) {
        this(f2Var, zVar, p2.b(null, zVar.g()));
        f2Var.q();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ o2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, e0 e0Var, x1.g gVar2, int i7, int i8, x1.r rVar2, int i9, v3.h hVar2) {
        long jE = (i9 & 1) != 0 ? p0.x0.f4075b.e() : j5;
        long jA = (i9 & 2) != 0 ? y1.u.f6149b.a() : j6;
        q1.r rVar3 = (i9 & 4) != 0 ? null : rVar;
        q1.p pVar3 = (i9 & 8) != 0 ? null : pVar;
        q1.q qVar3 = (i9 & 16) != 0 ? null : qVar;
        q1.h hVar3 = (i9 & 32) != 0 ? null : hVar;
        String str2 = (i9 & 64) != 0 ? null : str;
        long jA2 = (i9 & 128) != 0 ? y1.u.f6149b.a() : j7;
        x1.a aVar2 = (i9 & 256) != 0 ? null : aVar;
        x1.p pVar4 = (i9 & 512) != 0 ? null : pVar2;
        t1.e eVar2 = (i9 & 1024) != 0 ? null : eVar;
        long jE2 = (i9 & 2048) != 0 ? p0.x0.f4075b.e() : j8;
        x1.j jVar2 = (i9 & 4096) != 0 ? null : jVar;
        long j10 = jE;
        p0.u1 u1Var2 = (i9 & 8192) != 0 ? null : u1Var;
        r0.g gVar3 = (i9 & 16384) != 0 ? null : gVar;
        int iG = (i9 & 32768) != 0 ? x1.i.f6048b.g() : i5;
        int iF = (i9 & 65536) != 0 ? x1.k.f6062b.f() : i6;
        long jA3 = (i9 & 131072) != 0 ? y1.u.f6149b.a() : j9;
        x1.q qVar4 = (i9 & 262144) != 0 ? null : qVar2;
        e0 e0Var2 = (i9 & 524288) != 0 ? null : e0Var;
        x1.g gVar4 = (i9 & 1048576) != 0 ? null : gVar2;
        int iB = (i9 & 2097152) != 0 ? x1.e.f6002b.b() : i7;
        int iC = (i9 & 4194304) != 0 ? x1.d.f5997b.c() : i8;
        long j11 = jA;
        q1.r rVar4 = rVar3;
        x1.j jVar3 = jVar2;
        q1.p pVar5 = pVar3;
        q1.q qVar5 = qVar3;
        q1.h hVar4 = hVar3;
        String str3 = str2;
        long j12 = jA2;
        x1.a aVar3 = aVar2;
        x1.p pVar6 = pVar4;
        t1.e eVar3 = eVar2;
        long j13 = jE2;
        this(j10, j11, rVar4, pVar5, qVar5, hVar4, str3, j12, aVar3, pVar6, eVar3, j13, jVar3, u1Var2, gVar3, iG, iF, jA3, qVar4, e0Var2, gVar4, iB, iC, (i9 & 8388608) != 0 ? null : rVar2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private o2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, r0.g gVar, int i5, int i6, long j9, x1.q qVar2, e0 e0Var, x1.g gVar2, int i7, int i8, x1.r rVar2) {
        this(new f2(j5, j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, (d0) null, gVar, (v3.h) null), new z(i5, i6, j9, qVar2, e0Var != null ? e0Var.a() : null, gVar2, i7, i8, rVar2, null), e0Var);
        if (e0Var != null) {
            e0Var.b();
        }
    }
}
