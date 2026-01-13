package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f3635a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3636b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3637c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3638d;

    public h(int i4, int i5, int i6, int i7) {
        this.f3635a = i4;
        this.f3636b = i5;
        this.f3637c = i6;
        this.f3638d = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3635a == hVar.f3635a && this.f3636b == hVar.f3636b && this.f3637c == hVar.f3637c && this.f3638d == hVar.f3638d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3638d) + b1.c.b(this.f3637c, b1.c.b(this.f3636b, Integer.hashCode(this.f3635a) * 31, 31), 31);
    }

    public final String toString() {
        return "IntRect.fromLTRB(" + this.f3635a + ", " + this.f3636b + ", " + this.f3637c + ", " + this.f3638d + ')';
    }
}
