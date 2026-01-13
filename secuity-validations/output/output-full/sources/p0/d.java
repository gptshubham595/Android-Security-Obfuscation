package p0;

import b1.m;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public interface d extends w1.c {
    static void H(d dVar, long j4, long j5, int i4) {
        if ((i4 & 4) != 0) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.D() >> 32)) - Float.intBitsToFloat((int) (0 >> 32));
            j5 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (r13 & 4294967295L)) - Float.intBitsToFloat((int) (0 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        }
        dVar.t(j4, 0L, j5, f.f2502b, (i4 & 64) != 0 ? 3 : 0);
    }

    m A();

    default long D() {
        return A().q();
    }

    void t(long j4, long j5, long j6, c cVar, int i4);
}
