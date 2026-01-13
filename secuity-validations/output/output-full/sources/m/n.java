package m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f2094a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2095b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2096c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2097d;

    public n(int i4, int i5, int i6, int i7) {
        this.f2094a = i4;
        this.f2095b = i5;
        this.f2096c = i6;
        this.f2097d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2094a == nVar.f2094a && this.f2095b == nVar.f2095b && this.f2096c == nVar.f2096c && this.f2097d == nVar.f2097d;
    }

    public final int hashCode() {
        return (((((this.f2094a * 31) + this.f2095b) * 31) + this.f2096c) * 31) + this.f2097d;
    }

    public final String toString() {
        return "InsetsValues(left=" + this.f2094a + ", top=" + this.f2095b + ", right=" + this.f2096c + ", bottom=" + this.f2097d + ')';
    }
}
