package q0;

import p0.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q extends c {

    /* renamed from: e, reason: collision with root package name */
    public static final a f4245e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final float[] f4246f;

    /* renamed from: g, reason: collision with root package name */
    private static final float[] f4247g;

    /* renamed from: h, reason: collision with root package name */
    private static final float[] f4248h;

    /* renamed from: i, reason: collision with root package name */
    private static final float[] f4249i;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    static {
        float[] fArrB = q0.a.f4149b.a().b();
        o oVar = o.f4233a;
        float[] fArrL = d.l(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, d.e(fArrB, oVar.b().c(), oVar.e().c()));
        f4246f = fArrL;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f4247g = fArr;
        f4248h = d.k(fArrL);
        f4249i = d.k(fArr);
    }

    public q(String str, int i5) {
        super(str, b.f4155a.a(), i5, null);
    }

    @Override // q0.c
    public float c(int i5) {
        return i5 == 0 ? 1.0f : 0.5f;
    }

    @Override // q0.c
    public float d(int i5) {
        return i5 == 0 ? 0.0f : -0.5f;
    }

    @Override // q0.c
    public long h(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        if (f6 > 0.5f) {
            f6 = 0.5f;
        }
        if (f7 < -0.5f) {
            f7 = -0.5f;
        }
        float f8 = f7 <= 0.5f ? f7 : 0.5f;
        float[] fArr = f4249i;
        float f9 = (fArr[0] * f5) + (fArr[3] * f6) + (fArr[6] * f8);
        float f10 = (fArr[1] * f5) + (fArr[4] * f6) + (fArr[7] * f8);
        float f11 = (fArr[2] * f5) + (fArr[5] * f6) + (fArr[8] * f8);
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        float f14 = f11 * f11 * f11;
        float[] fArr2 = f4248h;
        return (Float.floatToRawIntBits(((fArr2[0] * f12) + (fArr2[3] * f13)) + (fArr2[6] * f14)) << 32) | (Float.floatToRawIntBits((fArr2[1] * f12) + (fArr2[4] * f13) + (fArr2[7] * f14)) & 4294967295L);
    }

    @Override // q0.c
    public float i(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        if (f6 > 0.5f) {
            f6 = 0.5f;
        }
        if (f7 < -0.5f) {
            f7 = -0.5f;
        }
        float f8 = f7 <= 0.5f ? f7 : 0.5f;
        float[] fArr = f4249i;
        float f9 = (fArr[0] * f5) + (fArr[3] * f6) + (fArr[6] * f8);
        float f10 = (fArr[1] * f5) + (fArr[4] * f6) + (fArr[7] * f8);
        float f11 = (fArr[2] * f5) + (fArr[5] * f6) + (fArr[8] * f8);
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        float[] fArr2 = f4248h;
        return (fArr2[2] * f12) + (fArr2[5] * f13) + (fArr2[8] * f11 * f11 * f11);
    }

    @Override // q0.c
    public long j(float f5, float f6, float f7, float f8, c cVar) {
        float[] fArr = f4246f;
        float f9 = (fArr[0] * f5) + (fArr[3] * f6) + (fArr[6] * f7);
        float f10 = (fArr[1] * f5) + (fArr[4] * f6) + (fArr[7] * f7);
        float f11 = (fArr[2] * f5) + (fArr[5] * f6) + (fArr[8] * f7);
        float fA = a2.b.a(f9);
        float fA2 = a2.b.a(f10);
        float fA3 = a2.b.a(f11);
        float[] fArr2 = f4247g;
        return z0.a((fArr2[0] * fA) + (fArr2[3] * fA2) + (fArr2[6] * fA3), (fArr2[1] * fA) + (fArr2[4] * fA2) + (fArr2[7] * fA3), (fArr2[2] * fA) + (fArr2[5] * fA2) + (fArr2[8] * fA3), f8, cVar);
    }
}
