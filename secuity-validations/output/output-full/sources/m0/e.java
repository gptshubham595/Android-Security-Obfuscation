package m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f2149a;

    public /* synthetic */ e(long j4) {
        this.f2149a = j4;
    }

    public static String a(long j4) {
        if (j4 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + r3.a.O(Float.intBitsToFloat((int) (j4 >> 32))) + ", " + r3.a.O(Float.intBitsToFloat((int) (j4 & 4294967295L))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f2149a == ((e) obj).f2149a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2149a);
    }

    public final String toString() {
        return a(this.f2149a);
    }
}
