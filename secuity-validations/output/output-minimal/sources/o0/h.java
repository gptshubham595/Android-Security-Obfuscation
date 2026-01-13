package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {
    public static final g a(long j5, long j6) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        return new g(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i5) + Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j6 & 4294967295L)));
    }
}
