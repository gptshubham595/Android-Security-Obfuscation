package k;

import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f1851a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1852b;

    public a(float f4, float f5) {
        int iR;
        this.f1851a = f4;
        this.f1852b = f5;
        if (Float.isNaN(f4) || Float.isNaN(0.0f) || Float.isNaN(f5) || Float.isNaN(1.0f)) {
            c.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f4 + ", 0.0, " + f5 + ", 1.0.");
        }
        float[] fArr = new float[5];
        double d5 = 0.0f;
        double d6 = 3.0f;
        double d7 = 0.0f;
        double d8 = d6 * 2.0d;
        double d9 = (d5 - d8) + d7;
        if (d9 == 0.0d) {
            iR = d6 == d7 ? 0 : v.r((float) ((d8 - d7) / (d8 - (d7 * 2.0d))), fArr, 0);
        } else {
            double d10 = -Math.sqrt((d6 * d6) - (d7 * d5));
            double d11 = (-d5) + d6;
            int iR2 = v.r((float) ((-(d10 + d11)) / d9), fArr, 0);
            iR = v.r((float) ((d10 - d11) / d9), fArr, iR2) + iR2;
            if (iR > 1) {
                float f6 = fArr[0];
                float f7 = fArr[1];
                if (f6 > f7) {
                    fArr[0] = f7;
                    fArr[1] = f6;
                } else if (f6 == f7) {
                    iR--;
                }
            }
        }
        int iR3 = v.r(0.5f, fArr, iR) + iR;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i4 = 0; i4 < iR3; i4++) {
            float f8 = fArr[i4];
            float f9 = ((((((-2.0f) * f8) + 3.0f) * f8) + 0.0f) * f8) + 0.0f;
            fMin = Math.min(fMin, f9);
            fMax = Math.max(fMax, f9);
        }
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fMin) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L);
        Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1851a == aVar.f1851a && this.f1852b == aVar.f1852b;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + b1.c.a(this.f1852b, b1.c.a(0.0f, Float.hashCode(this.f1851a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f1851a + ", b=0.0, c=" + this.f1852b + ", d=1.0)";
    }
}
