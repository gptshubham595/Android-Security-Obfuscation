package n1;

import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f2 implements d.a {

    /* renamed from: a, reason: collision with root package name */
    private final x1.o f3599a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3600b;

    /* renamed from: c, reason: collision with root package name */
    private final q1.r f3601c;

    /* renamed from: d, reason: collision with root package name */
    private final q1.p f3602d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.q f3603e;

    /* renamed from: f, reason: collision with root package name */
    private final q1.h f3604f;

    /* renamed from: g, reason: collision with root package name */
    private final String f3605g;

    /* renamed from: h, reason: collision with root package name */
    private final long f3606h;

    /* renamed from: i, reason: collision with root package name */
    private final x1.a f3607i;

    /* renamed from: j, reason: collision with root package name */
    private final x1.p f3608j;

    /* renamed from: k, reason: collision with root package name */
    private final t1.e f3609k;

    /* renamed from: l, reason: collision with root package name */
    private final long f3610l;

    /* renamed from: m, reason: collision with root package name */
    private final x1.j f3611m;

    /* renamed from: n, reason: collision with root package name */
    private final p0.u1 f3612n;

    /* renamed from: o, reason: collision with root package name */
    private final r0.g f3613o;

    public /* synthetic */ f2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar, v3.h hVar2) {
        this(j5, j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, d0Var, gVar);
    }

    public static /* synthetic */ f2 b(f2 f2Var, long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar, int i5, Object obj) {
        d0 d0Var2;
        long jG = (i5 & 1) != 0 ? f2Var.g() : j5;
        long j9 = (i5 & 2) != 0 ? f2Var.f3600b : j6;
        q1.r rVar2 = (i5 & 4) != 0 ? f2Var.f3601c : rVar;
        q1.p pVar3 = (i5 & 8) != 0 ? f2Var.f3602d : pVar;
        q1.q qVar2 = (i5 & 16) != 0 ? f2Var.f3603e : qVar;
        q1.h hVar2 = (i5 & 32) != 0 ? f2Var.f3604f : hVar;
        String str2 = (i5 & 64) != 0 ? f2Var.f3605g : str;
        long j10 = (i5 & 128) != 0 ? f2Var.f3606h : j7;
        x1.a aVar2 = (i5 & 256) != 0 ? f2Var.f3607i : aVar;
        x1.p pVar4 = (i5 & 512) != 0 ? f2Var.f3608j : pVar2;
        t1.e eVar2 = (i5 & 1024) != 0 ? f2Var.f3609k : eVar;
        long j11 = jG;
        long j12 = (i5 & 2048) != 0 ? f2Var.f3610l : j8;
        x1.j jVar2 = (i5 & 4096) != 0 ? f2Var.f3611m : jVar;
        p0.u1 u1Var2 = (i5 & 8192) != 0 ? f2Var.f3612n : u1Var;
        x1.j jVar3 = jVar2;
        if ((i5 & 16384) != 0) {
            f2Var.getClass();
            d0Var2 = null;
        } else {
            d0Var2 = d0Var;
        }
        return f2Var.a(j11, j9, rVar2, pVar3, qVar2, hVar2, str2, j10, aVar2, pVar4, eVar2, j12, jVar3, u1Var2, d0Var2, (i5 & 32768) != 0 ? f2Var.f3613o : gVar);
    }

    public final f2 a(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar) {
        return new f2(p0.x0.l(j5, g()) ? this.f3599a : x1.o.f6072a.b(j5), j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, d0Var, gVar, (v3.h) null);
    }

    public final float c() {
        return this.f3599a.d();
    }

    public final long d() {
        return this.f3610l;
    }

    public final x1.a e() {
        return this.f3607i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return v(f2Var) && w(f2Var);
    }

    public final p0.o0 f() {
        return this.f3599a.f();
    }

    public final long g() {
        return this.f3599a.e();
    }

    public final r0.g h() {
        return this.f3613o;
    }

    public int hashCode() {
        int iR = p0.x0.r(g()) * 31;
        p0.o0 o0VarF = f();
        int iHashCode = (((((iR + (o0VarF != null ? o0VarF.hashCode() : 0)) * 31) + Float.hashCode(c())) * 31) + y1.u.i(this.f3600b)) * 31;
        q1.r rVar = this.f3601c;
        int iHashCode2 = (iHashCode + (rVar != null ? rVar.hashCode() : 0)) * 31;
        q1.p pVar = this.f3602d;
        int iG = (iHashCode2 + (pVar != null ? q1.p.g(pVar.i()) : 0)) * 31;
        q1.q qVar = this.f3603e;
        int iF = (iG + (qVar != null ? q1.q.f(qVar.h()) : 0)) * 31;
        q1.h hVar = this.f3604f;
        int iHashCode3 = (iF + (hVar != null ? hVar.hashCode() : 0)) * 31;
        String str = this.f3605g;
        int iHashCode4 = (((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + y1.u.i(this.f3606h)) * 31;
        x1.a aVar = this.f3607i;
        int iF2 = (iHashCode4 + (aVar != null ? x1.a.f(aVar.h()) : 0)) * 31;
        x1.p pVar2 = this.f3608j;
        int iHashCode5 = (iF2 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31;
        t1.e eVar = this.f3609k;
        int iHashCode6 = (((iHashCode5 + (eVar != null ? eVar.hashCode() : 0)) * 31) + p0.x0.r(this.f3610l)) * 31;
        x1.j jVar = this.f3611m;
        int iHashCode7 = (iHashCode6 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        p0.u1 u1Var = this.f3612n;
        int iHashCode8 = (iHashCode7 + (u1Var != null ? u1Var.hashCode() : 0)) * 961;
        r0.g gVar = this.f3613o;
        return iHashCode8 + (gVar != null ? gVar.hashCode() : 0);
    }

    public final q1.h i() {
        return this.f3604f;
    }

    public final String j() {
        return this.f3605g;
    }

    public final long k() {
        return this.f3600b;
    }

    public final q1.p l() {
        return this.f3602d;
    }

    public final q1.q m() {
        return this.f3603e;
    }

    public final q1.r n() {
        return this.f3601c;
    }

    public final long o() {
        return this.f3606h;
    }

    public final t1.e p() {
        return this.f3609k;
    }

    public final d0 q() {
        return null;
    }

    public final p0.u1 r() {
        return this.f3612n;
    }

    public final x1.j s() {
        return this.f3611m;
    }

    public final x1.o t() {
        return this.f3599a;
    }

    public String toString() {
        return "SpanStyle(color=" + ((Object) p0.x0.s(g())) + ", brush=" + f() + ", alpha=" + c() + ", fontSize=" + ((Object) y1.u.j(this.f3600b)) + ", fontWeight=" + this.f3601c + ", fontStyle=" + this.f3602d + ", fontSynthesis=" + this.f3603e + ", fontFamily=" + this.f3604f + ", fontFeatureSettings=" + this.f3605g + ", letterSpacing=" + ((Object) y1.u.j(this.f3606h)) + ", baselineShift=" + this.f3607i + ", textGeometricTransform=" + this.f3608j + ", localeList=" + this.f3609k + ", background=" + ((Object) p0.x0.s(this.f3610l)) + ", textDecoration=" + this.f3611m + ", shadow=" + this.f3612n + ", platformStyle=" + ((Object) null) + ", drawStyle=" + this.f3613o + ')';
    }

    public final x1.p u() {
        return this.f3608j;
    }

    public final boolean v(f2 f2Var) {
        if (this == f2Var) {
            return true;
        }
        return y1.u.e(this.f3600b, f2Var.f3600b) && v3.n.a(this.f3601c, f2Var.f3601c) && v3.n.a(this.f3602d, f2Var.f3602d) && v3.n.a(this.f3603e, f2Var.f3603e) && v3.n.a(this.f3604f, f2Var.f3604f) && v3.n.a(this.f3605g, f2Var.f3605g) && y1.u.e(this.f3606h, f2Var.f3606h) && v3.n.a(this.f3607i, f2Var.f3607i) && v3.n.a(this.f3608j, f2Var.f3608j) && v3.n.a(this.f3609k, f2Var.f3609k) && p0.x0.l(this.f3610l, f2Var.f3610l) && v3.n.a(null, null);
    }

    public final boolean w(f2 f2Var) {
        return v3.n.a(this.f3599a, f2Var.f3599a) && v3.n.a(this.f3611m, f2Var.f3611m) && v3.n.a(this.f3612n, f2Var.f3612n) && v3.n.a(this.f3613o, f2Var.f3613o);
    }

    public final f2 x(f2 f2Var) {
        return f2Var == null ? this : h2.b(this, f2Var.f3599a.e(), f2Var.f3599a.f(), f2Var.f3599a.d(), f2Var.f3600b, f2Var.f3601c, f2Var.f3602d, f2Var.f3603e, f2Var.f3604f, f2Var.f3605g, f2Var.f3606h, f2Var.f3607i, f2Var.f3608j, f2Var.f3609k, f2Var.f3610l, f2Var.f3611m, f2Var.f3612n, null, f2Var.f3613o);
    }

    public /* synthetic */ f2(x1.o oVar, long j5, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j6, x1.a aVar, x1.p pVar2, t1.e eVar, long j7, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar, v3.h hVar2) {
        this(oVar, j5, rVar, pVar, qVar, hVar, str, j6, aVar, pVar2, eVar, j7, jVar, u1Var, d0Var, gVar);
    }

    private f2(x1.o oVar, long j5, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j6, x1.a aVar, x1.p pVar2, t1.e eVar, long j7, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar) {
        this.f3599a = oVar;
        this.f3600b = j5;
        this.f3601c = rVar;
        this.f3602d = pVar;
        this.f3603e = qVar;
        this.f3604f = hVar;
        this.f3605g = str;
        this.f3606h = j6;
        this.f3607i = aVar;
        this.f3608j = pVar2;
        this.f3609k = eVar;
        this.f3610l = j7;
        this.f3611m = jVar;
        this.f3612n = u1Var;
        this.f3613o = gVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ f2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar, int i5, v3.h hVar2) {
        long jE = (i5 & 1) != 0 ? p0.x0.f4075b.e() : j5;
        long jA = (i5 & 2) != 0 ? y1.u.f6149b.a() : j6;
        q1.r rVar2 = (i5 & 4) != 0 ? null : rVar;
        q1.p pVar3 = (i5 & 8) != 0 ? null : pVar;
        q1.q qVar2 = (i5 & 16) != 0 ? null : qVar;
        q1.h hVar3 = (i5 & 32) != 0 ? null : hVar;
        String str2 = (i5 & 64) != 0 ? null : str;
        long jA2 = (i5 & 128) != 0 ? y1.u.f6149b.a() : j7;
        x1.a aVar2 = (i5 & 256) != 0 ? null : aVar;
        x1.p pVar4 = (i5 & 512) != 0 ? null : pVar2;
        t1.e eVar2 = (i5 & 1024) != 0 ? null : eVar;
        long jE2 = (i5 & 2048) != 0 ? p0.x0.f4075b.e() : j8;
        x1.j jVar2 = (i5 & 4096) != 0 ? null : jVar;
        long j9 = jE;
        p0.u1 u1Var2 = (i5 & 8192) != 0 ? null : u1Var;
        d0 d0Var2 = (i5 & 16384) != 0 ? null : d0Var;
        long j10 = jA;
        q1.r rVar3 = rVar2;
        x1.j jVar3 = jVar2;
        q1.p pVar5 = pVar3;
        q1.q qVar3 = qVar2;
        q1.h hVar4 = hVar3;
        String str3 = str2;
        long j11 = jA2;
        x1.a aVar3 = aVar2;
        x1.p pVar6 = pVar4;
        t1.e eVar3 = eVar2;
        long j12 = jE2;
        this(j9, j10, rVar3, pVar5, qVar3, hVar4, str3, j11, aVar3, pVar6, eVar3, j12, jVar3, u1Var2, d0Var2, (i5 & 32768) != 0 ? null : gVar, (v3.h) null);
    }

    private f2(long j5, long j6, q1.r rVar, q1.p pVar, q1.q qVar, q1.h hVar, String str, long j7, x1.a aVar, x1.p pVar2, t1.e eVar, long j8, x1.j jVar, p0.u1 u1Var, d0 d0Var, r0.g gVar) {
        this(x1.o.f6072a.b(j5), j6, rVar, pVar, qVar, hVar, str, j7, aVar, pVar2, eVar, j8, jVar, u1Var, d0Var, gVar, (v3.h) null);
    }
}
