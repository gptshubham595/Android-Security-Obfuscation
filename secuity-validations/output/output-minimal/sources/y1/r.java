package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class r {
    public static final long a(int i5, int i6) {
        return q.c((i6 & 4294967295L) | (i5 << 32));
    }

    public static final long b(long j5) {
        return q.c((Math.round(Float.intBitsToFloat((int) (j5 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j5 >> 32))) << 32));
    }

    public static final long c(long j5) {
        return o0.k.d((Float.floatToRawIntBits((int) (j5 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j5 >> 32)) << 32));
    }
}
