package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final a f1993a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1994b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1995c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1996d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1997e;

    /* renamed from: f, reason: collision with root package name */
    public final float f1998f;

    /* renamed from: g, reason: collision with root package name */
    public final float f1999g;

    public n(a aVar, int i4, int i5, int i6, int i7, float f4, float f5) {
        this.f1993a = aVar;
        this.f1994b = i4;
        this.f1995c = i5;
        this.f1996d = i6;
        this.f1997e = i7;
        this.f1998f = f4;
        this.f1999g = f5;
    }

    public final int a(int i4) {
        int i5 = this.f1995c;
        int i6 = this.f1994b;
        return o.d.j(i4, i6, i5) - i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1993a.equals(nVar.f1993a) && this.f1994b == nVar.f1994b && this.f1995c == nVar.f1995c && this.f1996d == nVar.f1996d && this.f1997e == nVar.f1997e && Float.compare(this.f1998f, nVar.f1998f) == 0 && Float.compare(this.f1999g, nVar.f1999g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1999g) + b1.c.a(this.f1998f, b1.c.b(this.f1997e, b1.c.b(this.f1996d, b1.c.b(this.f1995c, b1.c.b(this.f1994b, this.f1993a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.f1993a + ", startIndex=" + this.f1994b + ", endIndex=" + this.f1995c + ", startLineIndex=" + this.f1996d + ", endLineIndex=" + this.f1997e + ", top=" + this.f1998f + ", bottom=" + this.f1999g + ')';
    }
}
