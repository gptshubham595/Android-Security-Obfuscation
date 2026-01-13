package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface d extends k {
    default long F0(float f5) {
        return R(M0(f5));
    }

    default float K0(int i5) {
        return h.e(i5 / getDensity());
    }

    default float M0(float f5) {
        return h.e(f5 / getDensity());
    }

    default float S(float f5) {
        return f5 * getDensity();
    }

    float getDensity();

    default int o0(float f5) {
        float fS = S(f5);
        if (Float.isInfinite(fS)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fS);
    }

    default long t0(long j5) {
        if (j5 == 9205357640488583168L) {
            return o0.k.f3837b.a();
        }
        float fS = S(j.d(j5));
        float fS2 = S(j.c(j5));
        return o0.k.d((Float.floatToRawIntBits(fS2) & 4294967295L) | (Float.floatToRawIntBits(fS) << 32));
    }

    default float x0(long j5) {
        if (!w.g(u.g(j5), w.f6153b.b())) {
            l.b("Only Sp can convert to Px");
        }
        return S(g0(j5));
    }
}
