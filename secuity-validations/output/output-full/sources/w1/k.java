package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final l[] f3643b = {new l(0), new l(4294967296L), new l(8589934592L)};

    /* renamed from: c, reason: collision with root package name */
    public static final long f3644c = o.d.t(0, Float.NaN);

    /* renamed from: a, reason: collision with root package name */
    public final long f3645a;

    public /* synthetic */ k(long j4) {
        this.f3645a = j4;
    }

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static final long b(long j4) {
        return f3643b[(int) ((j4 & 1095216660480L) >>> 32)].f3646a;
    }

    public static final float c(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    public static String d(long j4) {
        long jB = b(j4);
        if (l.a(jB, 0L)) {
            return "Unspecified";
        }
        if (l.a(jB, 4294967296L)) {
            return c(j4) + ".sp";
        }
        if (!l.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j4) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f3645a == ((k) obj).f3645a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3645a);
    }

    public final String toString() {
        return d(this.f3645a);
    }
}
