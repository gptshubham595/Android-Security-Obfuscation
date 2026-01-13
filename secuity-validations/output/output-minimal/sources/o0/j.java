package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {
    public static final i a(float f5, float f6, float f7, float f8, float f9, float f10) {
        long jB = a.b((Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L));
        return new i(f5, f6, f7, f8, jB, jB, jB, jB, null);
    }

    public static final i b(g gVar, long j5, long j6, long j7, long j8) {
        return new i(gVar.e(), gVar.h(), gVar.f(), gVar.c(), j5, j6, j7, j8, null);
    }

    public static final i c(float f5, float f6, float f7, float f8, long j5) {
        return a(f5, f6, f7, f8, Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)));
    }

    public static final g d(i iVar) {
        return new g(iVar.e(), iVar.g(), iVar.f(), iVar.a());
    }

    public static final boolean e(i iVar) {
        long jH = iVar.h();
        return (jH >>> 32) == (jH & 4294967295L) && iVar.h() == iVar.i() && iVar.h() == iVar.c() && iVar.h() == iVar.b();
    }
}
