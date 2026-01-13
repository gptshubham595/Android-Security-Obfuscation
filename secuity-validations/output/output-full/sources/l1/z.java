package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z implements b {

    /* renamed from: a, reason: collision with root package name */
    public final v1.o f2044a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2045b;

    /* renamed from: c, reason: collision with root package name */
    public final o1.l f2046c;

    /* renamed from: d, reason: collision with root package name */
    public final o1.j f2047d;

    /* renamed from: e, reason: collision with root package name */
    public final o1.k f2048e;

    /* renamed from: f, reason: collision with root package name */
    public final o1.q f2049f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2050g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2051h;

    /* renamed from: i, reason: collision with root package name */
    public final v1.a f2052i;

    /* renamed from: j, reason: collision with root package name */
    public final v1.p f2053j;

    /* renamed from: k, reason: collision with root package name */
    public final r1.b f2054k;

    /* renamed from: l, reason: collision with root package name */
    public final long f2055l;

    /* renamed from: m, reason: collision with root package name */
    public final v1.l f2056m;

    /* renamed from: n, reason: collision with root package name */
    public final n0.x f2057n;

    /* renamed from: o, reason: collision with root package name */
    public final p0.c f2058o;

    public z(long j4, long j5, o1.l lVar, o1.j jVar, o1.k kVar, o1.q qVar, String str, long j6, v1.a aVar, v1.p pVar, r1.b bVar, long j7, v1.l lVar2, n0.x xVar) {
        this(j4 != 16 ? new v1.c(j4) : v1.n.f3546a, j5, lVar, jVar, kVar, qVar, str, j6, aVar, pVar, bVar, j7, lVar2, xVar, (p0.c) null);
    }

    public final boolean a(z zVar) {
        if (this == zVar) {
            return true;
        }
        return w1.k.a(this.f2045b, zVar.f2045b) && p3.g.a(this.f2046c, zVar.f2046c) && p3.g.a(this.f2047d, zVar.f2047d) && p3.g.a(this.f2048e, zVar.f2048e) && p3.g.a(this.f2049f, zVar.f2049f) && p3.g.a(this.f2050g, zVar.f2050g) && w1.k.a(this.f2051h, zVar.f2051h) && p3.g.a(this.f2052i, zVar.f2052i) && p3.g.a(this.f2053j, zVar.f2053j) && p3.g.a(this.f2054k, zVar.f2054k) && n0.l.c(this.f2055l, zVar.f2055l);
    }

    public final boolean b(z zVar) {
        return p3.g.a(this.f2044a, zVar.f2044a) && p3.g.a(this.f2056m, zVar.f2056m) && p3.g.a(this.f2057n, zVar.f2057n) && p3.g.a(this.f2058o, zVar.f2058o);
    }

    public final z c(z zVar) {
        if (zVar == null) {
            return this;
        }
        v1.o oVar = zVar.f2044a;
        return a0.a(this, oVar.b(), oVar.c(), oVar.a(), zVar.f2045b, zVar.f2046c, zVar.f2047d, zVar.f2048e, zVar.f2049f, zVar.f2050g, zVar.f2051h, zVar.f2052i, zVar.f2053j, zVar.f2054k, zVar.f2055l, zVar.f2056m, zVar.f2057n, zVar.f2058o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return a(zVar) && b(zVar);
    }

    public final int hashCode() {
        v1.o oVar = this.f2044a;
        long jB = oVar.b();
        int i4 = n0.l.f2271g;
        int iHashCode = Long.hashCode(jB) * 31;
        oVar.c();
        int iHashCode2 = (Float.hashCode(oVar.a()) + ((iHashCode + 0) * 31)) * 31;
        w1.l[] lVarArr = w1.k.f3643b;
        int iC = b1.c.c(iHashCode2, 31, this.f2045b);
        o1.l lVar = this.f2046c;
        int i5 = (iC + (lVar != null ? lVar.f2434d : 0)) * 31;
        o1.j jVar = this.f2047d;
        int iHashCode3 = (i5 + (jVar != null ? Integer.hashCode(jVar.f2429a) : 0)) * 31;
        o1.k kVar = this.f2048e;
        int iHashCode4 = (iHashCode3 + (kVar != null ? Integer.hashCode(kVar.f2430a) : 0)) * 31;
        o1.q qVar = this.f2049f;
        int iHashCode5 = (iHashCode4 + (qVar != null ? qVar.hashCode() : 0)) * 31;
        String str = this.f2050g;
        int iC2 = b1.c.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f2051h);
        v1.a aVar = this.f2052i;
        int iHashCode6 = (iC2 + (aVar != null ? Float.hashCode(aVar.f3524a) : 0)) * 31;
        v1.p pVar = this.f2053j;
        int iHashCode7 = (iHashCode6 + (pVar != null ? pVar.hashCode() : 0)) * 31;
        r1.b bVar = this.f2054k;
        int iC3 = b1.c.c((iHashCode7 + (bVar != null ? bVar.f2650d.hashCode() : 0)) * 31, 31, this.f2055l);
        v1.l lVar2 = this.f2056m;
        int i6 = (iC3 + (lVar2 != null ? lVar2.f3544a : 0)) * 31;
        n0.x xVar = this.f2057n;
        int iHashCode8 = (i6 + (xVar != null ? xVar.hashCode() : 0)) * 961;
        p0.c cVar = this.f2058o;
        return iHashCode8 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        v1.o oVar = this.f2044a;
        sb.append((Object) n0.l.i(oVar.b()));
        sb.append(", brush=");
        sb.append(oVar.c());
        sb.append(", alpha=");
        sb.append(oVar.a());
        sb.append(", fontSize=");
        sb.append((Object) w1.k.d(this.f2045b));
        sb.append(", fontWeight=");
        sb.append(this.f2046c);
        sb.append(", fontStyle=");
        sb.append(this.f2047d);
        sb.append(", fontSynthesis=");
        sb.append(this.f2048e);
        sb.append(", fontFamily=");
        sb.append(this.f2049f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f2050g);
        sb.append(", letterSpacing=");
        sb.append((Object) w1.k.d(this.f2051h));
        sb.append(", baselineShift=");
        sb.append(this.f2052i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f2053j);
        sb.append(", localeList=");
        sb.append(this.f2054k);
        sb.append(", background=");
        b1.c.g(this.f2055l, sb, ", textDecoration=");
        sb.append(this.f2056m);
        sb.append(", shadow=");
        sb.append(this.f2057n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.f2058o);
        sb.append(')');
        return sb.toString();
    }

    public z(v1.o oVar, long j4, o1.l lVar, o1.j jVar, o1.k kVar, o1.q qVar, String str, long j5, v1.a aVar, v1.p pVar, r1.b bVar, long j6, v1.l lVar2, n0.x xVar, p0.c cVar) {
        this.f2044a = oVar;
        this.f2045b = j4;
        this.f2046c = lVar;
        this.f2047d = jVar;
        this.f2048e = kVar;
        this.f2049f = qVar;
        this.f2050g = str;
        this.f2051h = j5;
        this.f2052i = aVar;
        this.f2053j = pVar;
        this.f2054k = bVar;
        this.f2055l = j6;
        this.f2056m = lVar2;
        this.f2057n = xVar;
        this.f2058o = cVar;
    }

    public z(long j4, long j5, o1.l lVar, o1.j jVar, o1.k kVar, o1.q qVar, String str, long j6, v1.a aVar, v1.p pVar, r1.b bVar, long j7, v1.l lVar2, n0.x xVar, int i4) {
        this((i4 & 1) != 0 ? n0.l.f2270f : j4, (i4 & 2) != 0 ? w1.k.f3644c : j5, (i4 & 4) != 0 ? null : lVar, (i4 & 8) != 0 ? null : jVar, (i4 & 16) != 0 ? null : kVar, (i4 & 32) != 0 ? null : qVar, (i4 & 64) != 0 ? null : str, (i4 & 128) != 0 ? w1.k.f3644c : j6, (i4 & 256) != 0 ? null : aVar, (i4 & 512) != 0 ? null : pVar, (i4 & 1024) != 0 ? null : bVar, (i4 & 2048) != 0 ? n0.l.f2270f : j7, (i4 & 4096) != 0 ? null : lVar2, (i4 & 8192) != 0 ? null : xVar);
    }
}
