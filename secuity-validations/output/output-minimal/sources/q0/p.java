package q0;

import p0.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p extends c {

    /* renamed from: e, reason: collision with root package name */
    public static final a f4244e = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public p(String str, int i5) {
        super(str, b.f4155a.a(), i5, null);
    }

    @Override // q0.c
    public float c(int i5) {
        return i5 == 0 ? 100.0f : 128.0f;
    }

    @Override // q0.c
    public float d(int i5) {
        return i5 == 0 ? 0.0f : -128.0f;
    }

    @Override // q0.c
    public long h(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 100.0f) {
            f5 = 100.0f;
        }
        if (f6 < -128.0f) {
            f6 = -128.0f;
        }
        if (f6 > 128.0f) {
            f6 = 128.0f;
        }
        float f8 = (f5 + 16.0f) / 116.0f;
        float f9 = (f6 * 0.002f) + f8;
        float f10 = f9 > 0.20689656f ? f9 * f9 * f9 : (f9 - 0.13793103f) * 0.12841855f;
        float f11 = f8 > 0.20689656f ? f8 * f8 * f8 : (f8 - 0.13793103f) * 0.12841855f;
        float f12 = f10 * o.f4233a.c()[0];
        return (Float.floatToRawIntBits(f11 * r5.c()[1]) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32);
    }

    @Override // q0.c
    public float i(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 100.0f) {
            f5 = 100.0f;
        }
        if (f7 < -128.0f) {
            f7 = -128.0f;
        }
        if (f7 > 128.0f) {
            f7 = 128.0f;
        }
        float f8 = ((f5 + 16.0f) / 116.0f) - (f7 * 0.005f);
        return (f8 > 0.20689656f ? f8 * f8 * f8 : 0.12841855f * (f8 - 0.13793103f)) * o.f4233a.c()[2];
    }

    @Override // q0.c
    public long j(float f5, float f6, float f7, float f8, c cVar) {
        o oVar = o.f4233a;
        float f9 = f5 / oVar.c()[0];
        float f10 = f6 / oVar.c()[1];
        float f11 = f7 / oVar.c()[2];
        float fCbrt = f9 > 0.008856452f ? (float) Math.cbrt(f9) : (f9 * 7.787037f) + 0.13793103f;
        float fCbrt2 = f10 > 0.008856452f ? (float) Math.cbrt(f10) : (f10 * 7.787037f) + 0.13793103f;
        float f12 = (116.0f * fCbrt2) - 16.0f;
        float f13 = (fCbrt - fCbrt2) * 500.0f;
        float fCbrt3 = (fCbrt2 - (f11 > 0.008856452f ? (float) Math.cbrt(f11) : (f11 * 7.787037f) + 0.13793103f)) * 200.0f;
        if (f12 < 0.0f) {
            f12 = 0.0f;
        }
        if (f12 > 100.0f) {
            f12 = 100.0f;
        }
        if (f13 < -128.0f) {
            f13 = -128.0f;
        }
        if (f13 > 128.0f) {
            f13 = 128.0f;
        }
        if (fCbrt3 < -128.0f) {
            fCbrt3 = -128.0f;
        }
        return z0.a(f12, f13, fCbrt3 <= 128.0f ? fCbrt3 : 128.0f, f8, cVar);
    }
}
