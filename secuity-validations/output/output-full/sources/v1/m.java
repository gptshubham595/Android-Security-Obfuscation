package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final int f3545a;

    public static String a(int i4) {
        return i4 == 1 ? "Ltr" : i4 == 2 ? "Rtl" : i4 == 3 ? "Content" : i4 == 4 ? "ContentOrLtr" : i4 == 5 ? "ContentOrRtl" : i4 == Integer.MIN_VALUE ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f3545a == ((m) obj).f3545a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3545a);
    }

    public final String toString() {
        return a(this.f3545a);
    }
}
