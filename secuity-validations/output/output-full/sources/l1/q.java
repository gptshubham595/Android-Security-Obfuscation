package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q implements b {

    /* renamed from: a, reason: collision with root package name */
    public final int f2003a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2004b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2005c;

    /* renamed from: d, reason: collision with root package name */
    public final v1.q f2006d;

    /* renamed from: e, reason: collision with root package name */
    public final s f2007e;

    /* renamed from: f, reason: collision with root package name */
    public final v1.i f2008f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2009g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2010h;

    /* renamed from: i, reason: collision with root package name */
    public final v1.s f2011i;

    public q(int i4, int i5, long j4, v1.q qVar, s sVar, v1.i iVar, int i6, int i7, v1.s sVar2) {
        this.f2003a = i4;
        this.f2004b = i5;
        this.f2005c = j4;
        this.f2006d = qVar;
        this.f2007e = sVar;
        this.f2008f = iVar;
        this.f2009g = i6;
        this.f2010h = i7;
        this.f2011i = sVar2;
        if (w1.k.a(j4, w1.k.f3644c) || w1.k.c(j4) >= 0.0f) {
            return;
        }
        q1.a.b("lineHeight can't be negative (" + w1.k.c(j4) + ')');
    }

    public final q a(q qVar) {
        return qVar == null ? this : r.a(this, qVar.f2003a, qVar.f2004b, qVar.f2005c, qVar.f2006d, qVar.f2007e, qVar.f2008f, qVar.f2009g, qVar.f2010h, qVar.f2011i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f2003a == qVar.f2003a && this.f2004b == qVar.f2004b && w1.k.a(this.f2005c, qVar.f2005c) && p3.g.a(this.f2006d, qVar.f2006d) && p3.g.a(this.f2007e, qVar.f2007e) && p3.g.a(this.f2008f, qVar.f2008f) && this.f2009g == qVar.f2009g && this.f2010h == qVar.f2010h && p3.g.a(this.f2011i, qVar.f2011i);
    }

    public final int hashCode() {
        int iB = b1.c.b(this.f2004b, Integer.hashCode(this.f2003a) * 31, 31);
        w1.l[] lVarArr = w1.k.f3643b;
        int iC = b1.c.c(iB, 31, this.f2005c);
        v1.q qVar = this.f2006d;
        int iHashCode = (iC + (qVar != null ? qVar.hashCode() : 0)) * 31;
        s sVar = this.f2007e;
        int iHashCode2 = (iHashCode + (sVar != null ? sVar.hashCode() : 0)) * 31;
        v1.i iVar = this.f2008f;
        int iB2 = b1.c.b(this.f2010h, b1.c.b(this.f2009g, (iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31, 31), 31);
        v1.s sVar2 = this.f2011i;
        return iB2 + (sVar2 != null ? sVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) v1.k.a(this.f2003a)) + ", textDirection=" + ((Object) v1.m.a(this.f2004b)) + ", lineHeight=" + ((Object) w1.k.d(this.f2005c)) + ", textIndent=" + this.f2006d + ", platformStyle=" + this.f2007e + ", lineHeightStyle=" + this.f2008f + ", lineBreak=" + ((Object) v1.e.a(this.f2009g)) + ", hyphens=" + ((Object) v1.d.a(this.f2010h)) + ", textMotion=" + this.f2011i + ')';
    }
}
