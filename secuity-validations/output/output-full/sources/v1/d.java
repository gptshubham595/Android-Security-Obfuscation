package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f3527a;

    public static String a(int i4) {
        return i4 == 1 ? "Hyphens.None" : i4 == 2 ? "Hyphens.Auto" : i4 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f3527a == ((d) obj).f3527a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3527a);
    }

    public final String toString() {
        return a(this.f3527a);
    }
}
