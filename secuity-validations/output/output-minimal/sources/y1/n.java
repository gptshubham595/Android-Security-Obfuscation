package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n {
    public static final long a(int i5, int i6) {
        return m.d((i6 & 4294967295L) | (i5 << 32));
    }

    public static final long b(long j5, long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) - m.g(j6);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) - m.h(j6);
        return o0.f.e((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
    }

    public static final long c(long j5, long j6) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) + m.g(j6);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) + m.h(j6);
        return o0.f.e((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L));
    }

    public static final long d(long j5) {
        return m.d((Math.round(Float.intBitsToFloat((int) (j5 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j5 >> 32))) << 32));
    }
}
