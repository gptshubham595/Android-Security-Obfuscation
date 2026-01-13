package w1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f3628a;

    public static long a(long j4) {
        int iF = f(j4);
        int iE = e(j4);
        if (iF < 0 || iE < 0) {
            g.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return b.e(0, iF, 0, iE);
    }

    public static final boolean b(long j4, long j5) {
        return j4 == j5;
    }

    public static final boolean c(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return (((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1)) != 0;
    }

    public static final boolean d(long j4) {
        int i4 = (int) (3 & j4);
        return (((int) (j4 >> 33)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1)) != 0;
    }

    public static final int e(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        int i6 = ((int) (j4 >> (i5 + 46))) & ((1 << (18 - i5)) - 1);
        if (i6 == 0) {
            return Integer.MAX_VALUE;
        }
        return i6 - 1;
    }

    public static final int f(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (int) (j4 >> 33);
        int i6 = i5 & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
        if (i6 == 0) {
            return Integer.MAX_VALUE;
        }
        return i6 - 1;
    }

    public static final int g(long j4) {
        int i4 = (int) (3 & j4);
        int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
        return ((int) (j4 >> (i5 + 15))) & ((1 << (18 - i5)) - 1);
    }

    public static final int h(long j4) {
        int i4 = (int) (3 & j4);
        return ((int) (j4 >> 2)) & ((1 << (((((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1)) + 13)) - 1);
    }

    public static String i(long j4) {
        int iF = f(j4);
        String strValueOf = iF == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iF);
        int iE = e(j4);
        return "Constraints(minWidth = " + h(j4) + ", maxWidth = " + strValueOf + ", minHeight = " + g(j4) + ", maxHeight = " + (iE != Integer.MAX_VALUE ? String.valueOf(iE) : "Infinity") + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f3628a == ((a) obj).f3628a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3628a);
    }

    public final String toString() {
        return i(this.f3628a);
    }
}
