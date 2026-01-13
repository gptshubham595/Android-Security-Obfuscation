package m1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f2154a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2155b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2156c;

    public d(int i4, int i5, boolean z4) {
        this.f2154a = i4;
        this.f2155b = i5;
        this.f2156c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2154a == dVar.f2154a && this.f2155b == dVar.f2155b && this.f2156c == dVar.f2156c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2156c) + b1.c.b(this.f2155b, Integer.hashCode(this.f2154a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f2154a + ", end=" + this.f2155b + ", isRtl=" + this.f2156c + ')';
    }
}
