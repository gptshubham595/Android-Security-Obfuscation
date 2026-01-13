package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f3646a;

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f3646a == ((l) obj).f3646a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3646a);
    }

    public final String toString() {
        long j4 = this.f3646a;
        return a(j4, 0L) ? "Unspecified" : a(j4, 4294967296L) ? "Sp" : a(j4, 8589934592L) ? "Em" : "Invalid";
    }
}
