package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {
    public static final long a(float f5, long j5) {
        return f(j5, f5);
    }

    public static final void b(long j5) {
        if (u.f(j5) == 0) {
            l.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final long c(double d5) {
        return f(4294967296L, (float) d5);
    }

    public static final long d(float f5) {
        return f(4294967296L, f5);
    }

    public static final long e(int i5) {
        return f(4294967296L, i5);
    }

    public static final long f(long j5, float f5) {
        return u.c(j5 | (Float.floatToRawIntBits(f5) & 4294967295L));
    }
}
