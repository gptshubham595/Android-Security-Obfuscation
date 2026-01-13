package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {
    public static final long a(float f5, float f6) {
        return k.d((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32));
    }

    public static final long b(long j5) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) / 2.0f;
        return f.e((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final g c(long j5) {
        return h.a(f.f3816b.c(), j5);
    }
}
