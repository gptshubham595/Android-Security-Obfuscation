package s3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: g, reason: collision with root package name */
    public static final d f2878g = new d(1, 0, 1);

    @Override // s3.b
    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f2871d == dVar.f2871d && this.f2872e == dVar.f2872e;
    }

    @Override // s3.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f2871d * 31) + this.f2872e;
    }

    @Override // s3.b
    public final boolean isEmpty() {
        return this.f2871d > this.f2872e;
    }

    @Override // s3.b
    public final String toString() {
        return this.f2871d + ".." + this.f2872e;
    }
}
