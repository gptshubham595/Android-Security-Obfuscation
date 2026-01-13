package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class z0 {
    /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a(float r20, float r21, float r22, float r23, q0.c r24) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.z0.a(float, float, float, float, q0.c):long");
    }

    public static final long b(int i5) {
        return x0.g(i3.u.a(i3.u.a(i5) << 32));
    }

    public static final long c(int i5, int i6, int i7, int i8) {
        return b(((i5 & 255) << 16) | ((i8 & 255) << 24) | ((i6 & 255) << 8) | (i7 & 255));
    }

    public static final long d(long j5) {
        return x0.g(i3.u.a(j5 << 32));
    }

    public static /* synthetic */ long e(float f5, float f6, float f7, float f8, q0.c cVar, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            f8 = 1.0f;
        }
        if ((i5 & 16) != 0) {
            cVar = q0.k.f4196a.q();
        }
        return a(f5, f6, f7, f8, cVar);
    }

    public static /* synthetic */ long f(int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            i8 = 255;
        }
        return c(i5, i6, i7, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long g(float r17, float r18, float r19, float r20, q0.c r21) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.z0.g(float, float, float, float, q0.c):long");
    }

    public static final long h(long j5, long j6) {
        long jH = x0.h(j5, x0.o(j6));
        float fM = x0.m(j6);
        float fM2 = x0.m(jH);
        float f5 = 1.0f - fM2;
        float f6 = (fM * f5) + fM2;
        return g(f6 == 0.0f ? 0.0f : ((x0.q(jH) * fM2) + ((x0.q(j6) * fM) * f5)) / f6, f6 == 0.0f ? 0.0f : ((x0.p(jH) * fM2) + ((x0.p(j6) * fM) * f5)) / f6, f6 != 0.0f ? ((x0.n(jH) * fM2) + ((x0.n(j6) * fM) * f5)) / f6 : 0.0f, f6, x0.o(j6));
    }

    public static final int i(long j5) {
        return (int) i3.u.a(x0.h(j5, q0.k.f4196a.q()) >>> 32);
    }
}
