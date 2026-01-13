package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f1976d = new g0(0, null, 0, 0, 16777215);

    /* renamed from: a, reason: collision with root package name */
    public final z f1977a;

    /* renamed from: b, reason: collision with root package name */
    public final q f1978b;

    /* renamed from: c, reason: collision with root package name */
    public final t f1979c;

    public g0(z zVar, q qVar, t tVar) {
        this.f1977a = zVar;
        this.f1978b = qVar;
        this.f1979c = tVar;
    }

    public static g0 a(g0 g0Var, long j4, o1.l lVar, o1.q qVar, long j5, long j6, v1.i iVar, int i4) {
        long jB = g0Var.f1977a.f2044a.b();
        long j7 = (i4 & 2) != 0 ? g0Var.f1977a.f2045b : j4;
        o1.l lVar2 = (i4 & 4) != 0 ? g0Var.f1977a.f2046c : lVar;
        z zVar = g0Var.f1977a;
        o1.j jVar = zVar.f2047d;
        o1.k kVar = zVar.f2048e;
        o1.q qVar2 = (i4 & 32) != 0 ? zVar.f2049f : qVar;
        String str = zVar.f2050g;
        long j8 = (i4 & 128) != 0 ? zVar.f2051h : j5;
        v1.a aVar = zVar.f2052i;
        v1.p pVar = zVar.f2053j;
        r1.b bVar = zVar.f2054k;
        long j9 = zVar.f2055l;
        v1.l lVar3 = zVar.f2056m;
        n0.x xVar = zVar.f2057n;
        p0.c cVar = zVar.f2058o;
        q qVar3 = g0Var.f1978b;
        int i5 = qVar3.f2003a;
        int i6 = qVar3.f2004b;
        long j10 = (i4 & 131072) != 0 ? qVar3.f2005c : j6;
        v1.q qVar4 = qVar3.f2006d;
        t tVar = (i4 & 524288) != 0 ? g0Var.f1979c : t.a.f2879a;
        return new g0(new z(n0.l.c(jB, zVar.f2044a.b()) ? zVar.f2044a : jB != 16 ? new v1.c(jB) : v1.n.f3546a, j7, lVar2, jVar, kVar, qVar2, str, j8, aVar, pVar, bVar, j9, lVar3, xVar, cVar), new q(i5, i6, j10, qVar4, tVar != null ? tVar.f2015a : null, (i4 & 1048576) != 0 ? qVar3.f2008f : iVar, qVar3.f2009g, qVar3.f2010h, qVar3.f2011i), tVar);
    }

    public static g0 c(g0 g0Var, long j4, long j5, long j6, int i4, long j7, int i5) {
        long j8 = (i5 & 2) != 0 ? w1.k.f3644c : j5;
        long j9 = (i5 & 128) != 0 ? w1.k.f3644c : j6;
        long j10 = n0.l.f2270f;
        int i6 = (32768 & i5) != 0 ? Integer.MIN_VALUE : i4;
        long j11 = (i5 & 131072) != 0 ? w1.k.f3644c : j7;
        z zVarA = a0.a(g0Var.f1977a, j4, null, Float.NaN, j8, null, null, null, null, null, j9, null, null, null, j10, null, null, null);
        q qVarA = r.a(g0Var.f1978b, i6, Integer.MIN_VALUE, j11, null, null, null, 0, Integer.MIN_VALUE, null);
        return (g0Var.f1977a == zVarA && g0Var.f1978b == qVarA) ? g0Var : new g0(zVarA, qVarA);
    }

    public final long b() {
        return this.f1977a.f2044a.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return p3.g.a(this.f1977a, g0Var.f1977a) && p3.g.a(this.f1978b, g0Var.f1978b) && p3.g.a(this.f1979c, g0Var.f1979c);
    }

    public final int hashCode() {
        int iHashCode = (this.f1978b.hashCode() + (this.f1977a.hashCode() * 31)) * 31;
        t tVar = this.f1979c;
        return iHashCode + (tVar != null ? tVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) n0.l.i(b()));
        sb.append(", brush=");
        z zVar = this.f1977a;
        sb.append(zVar.f2044a.c());
        sb.append(", alpha=");
        sb.append(zVar.f2044a.a());
        sb.append(", fontSize=");
        sb.append((Object) w1.k.d(zVar.f2045b));
        sb.append(", fontWeight=");
        sb.append(zVar.f2046c);
        sb.append(", fontStyle=");
        sb.append(zVar.f2047d);
        sb.append(", fontSynthesis=");
        sb.append(zVar.f2048e);
        sb.append(", fontFamily=");
        sb.append(zVar.f2049f);
        sb.append(", fontFeatureSettings=");
        sb.append(zVar.f2050g);
        sb.append(", letterSpacing=");
        sb.append((Object) w1.k.d(zVar.f2051h));
        sb.append(", baselineShift=");
        sb.append(zVar.f2052i);
        sb.append(", textGeometricTransform=");
        sb.append(zVar.f2053j);
        sb.append(", localeList=");
        sb.append(zVar.f2054k);
        sb.append(", background=");
        b1.c.g(zVar.f2055l, sb, ", textDecoration=");
        sb.append(zVar.f2056m);
        sb.append(", shadow=");
        sb.append(zVar.f2057n);
        sb.append(", drawStyle=");
        sb.append(zVar.f2058o);
        sb.append(", textAlign=");
        q qVar = this.f1978b;
        sb.append((Object) v1.k.a(qVar.f2003a));
        sb.append(", textDirection=");
        sb.append((Object) v1.m.a(qVar.f2004b));
        sb.append(", lineHeight=");
        sb.append((Object) w1.k.d(qVar.f2005c));
        sb.append(", textIndent=");
        sb.append(qVar.f2006d);
        sb.append(", platformStyle=");
        sb.append(this.f1979c);
        sb.append(", lineHeightStyle=");
        sb.append(qVar.f2008f);
        sb.append(", lineBreak=");
        sb.append((Object) v1.e.a(qVar.f2009g));
        sb.append(", hyphens=");
        sb.append((Object) v1.d.a(qVar.f2010h));
        sb.append(", textMotion=");
        sb.append(qVar.f2011i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(z zVar, q qVar) {
        zVar.getClass();
        s sVar = qVar.f2007e;
        this(zVar, qVar, sVar == null ? null : new t(sVar));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(long j4, o1.l lVar, long j5, long j6, int i4) {
        long j7 = n0.l.f2270f;
        this(new z(j7, (i4 & 2) != 0 ? w1.k.f3644c : j4, (i4 & 4) != 0 ? null : lVar, null, null, (i4 & 32) != 0 ? null : o1.q.f2437a, null, (i4 & 128) != 0 ? w1.k.f3644c : j5, null, null, null, j7, null, null), new q(Integer.MIN_VALUE, Integer.MIN_VALUE, (i4 & 131072) != 0 ? w1.k.f3644c : j6, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
