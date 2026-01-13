package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1935a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1936b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1937c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1938d;

    public c(Object obj, int i4, int i5, String str) {
        this.f1935a = obj;
        this.f1936b = i4;
        this.f1937c = i5;
        this.f1938d = str;
        if (i4 <= i5) {
            return;
        }
        q1.a.a("Reversed range is not supported");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return p3.g.a(this.f1935a, cVar.f1935a) && this.f1936b == cVar.f1936b && this.f1937c == cVar.f1937c && p3.g.a(this.f1938d, cVar.f1938d);
    }

    public final int hashCode() {
        Object obj = this.f1935a;
        return this.f1938d.hashCode() + b1.c.b(this.f1937c, b1.c.b(this.f1936b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f1935a + ", start=" + this.f1936b + ", end=" + this.f1937c + ", tag=" + this.f1938d + ')';
    }

    public c(int i4, int i5, Object obj) {
        this(obj, i4, i5, "");
    }
}
