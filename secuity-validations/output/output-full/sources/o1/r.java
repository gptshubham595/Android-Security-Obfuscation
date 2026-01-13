package o1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final q f2439a;

    /* renamed from: b, reason: collision with root package name */
    public final l f2440b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2441c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2442d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2443e;

    public r(q qVar, l lVar, int i4, int i5, Object obj) {
        this.f2439a = qVar;
        this.f2440b = lVar;
        this.f2441c = i4;
        this.f2442d = i5;
        this.f2443e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return p3.g.a(this.f2439a, rVar.f2439a) && p3.g.a(this.f2440b, rVar.f2440b) && this.f2441c == rVar.f2441c && this.f2442d == rVar.f2442d && p3.g.a(this.f2443e, rVar.f2443e);
    }

    public final int hashCode() {
        q qVar = this.f2439a;
        int iB = b1.c.b(this.f2442d, b1.c.b(this.f2441c, (((qVar == null ? 0 : qVar.hashCode()) * 31) + this.f2440b.f2434d) * 31, 31), 31);
        Object obj = this.f2443e;
        return iB + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f2439a);
        sb.append(", fontWeight=");
        sb.append(this.f2440b);
        sb.append(", fontStyle=");
        String str = "Invalid";
        int i4 = this.f2441c;
        sb.append((Object) (i4 == 0 ? "Normal" : i4 == 1 ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        int i5 = this.f2442d;
        if (i5 == 0) {
            str = "None";
        } else if (i5 == 1) {
            str = "Weight";
        } else if (i5 == 2) {
            str = "Style";
        } else if (i5 == 65535) {
            str = "All";
        }
        sb.append((Object) str);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f2443e);
        sb.append(')');
        return sb.toString();
    }
}
