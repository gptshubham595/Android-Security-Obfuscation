package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q {
    public static final int a(long j5, long j6) {
        boolean zE = e(j5);
        if (zE != e(j6)) {
            return zE ? -1 : 1;
        }
        return (Math.min(c(j5), c(j6)) >= 0.0f && d(j5) != d(j6)) ? d(j5) ? -1 : 1 : (int) Math.signum(c(j5) - c(j6));
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final boolean d(long j5) {
        return (j5 & 2) != 0;
    }

    public static final boolean e(long j5) {
        return (j5 & 1) != 0;
    }

    public static long b(long j5) {
        return j5;
    }
}
