package o1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f2430a;

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f2430a == ((k) obj).f2430a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2430a);
    }

    public final String toString() {
        int i4 = this.f2430a;
        return i4 == 0 ? "None" : i4 == 1 ? "Weight" : i4 == 2 ? "Style" : i4 == 65535 ? "All" : "Invalid";
    }
}
