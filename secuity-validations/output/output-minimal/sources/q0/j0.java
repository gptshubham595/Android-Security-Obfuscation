package q0;

import p0.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j0 extends c {
    public j0(String str, int i5) {
        super(str, b.f4155a.c(), i5, null);
    }

    @Override // q0.c
    public float c(int i5) {
        return 2.0f;
    }

    @Override // q0.c
    public float d(int i5) {
        return -2.0f;
    }

    @Override // q0.c
    public long h(float f5, float f6, float f7) {
        if (f5 < -2.0f) {
            f5 = -2.0f;
        }
        if (f5 > 2.0f) {
            f5 = 2.0f;
        }
        if (f6 < -2.0f) {
            f6 = -2.0f;
        }
        return (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6 <= 2.0f ? f6 : 2.0f) & 4294967295L);
    }

    @Override // q0.c
    public float i(float f5, float f6, float f7) {
        if (f7 < -2.0f) {
            f7 = -2.0f;
        }
        if (f7 > 2.0f) {
            return 2.0f;
        }
        return f7;
    }

    @Override // q0.c
    public long j(float f5, float f6, float f7, float f8, c cVar) {
        if (f5 < -2.0f) {
            f5 = -2.0f;
        }
        if (f5 > 2.0f) {
            f5 = 2.0f;
        }
        if (f6 < -2.0f) {
            f6 = -2.0f;
        }
        if (f6 > 2.0f) {
            f6 = 2.0f;
        }
        if (f7 < -2.0f) {
            f7 = -2.0f;
        }
        return z0.a(f5, f6, f7 <= 2.0f ? f7 : 2.0f, f8, cVar);
    }
}
