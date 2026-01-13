package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class n0 {
    public static final long b(float f5, float f6, float f7, float f8, float[] fArr, int i5) {
        float f9 = (f6 - f5) * 3.0f;
        float f10 = (f7 - f6) * 3.0f;
        float f11 = (f8 - f7) * 3.0f;
        int iD = d(f9, f10, f11, fArr, i5);
        float f12 = (f10 - f9) * 2.0f;
        int iE = iD + e((-f12) / (((f11 - f10) * 2.0f) - f12), fArr, i5 + iD);
        float fMin = Math.min(f5, f8);
        float fMax = Math.max(f5, f8);
        for (int i6 = 0; i6 < iE; i6++) {
            float fC = c(f5, f6, f7, f8, fArr[i6]);
            fMin = Math.min(fMin, fC);
            fMax = Math.max(fMax, fC);
        }
        return i.g.a(fMin, fMax);
    }

    private static final float c(float f5, float f6, float f7, float f8, float f9) {
        float f10 = (f8 + ((f6 - f7) * 3.0f)) - f5;
        return (((((f10 * f9) + (((f7 - (2.0f * f6)) + f5) * 3.0f)) * f9) + ((f6 - f5) * 3.0f)) * f9) + f5;
    }

    private static final int d(float f5, float f6, float f7, float[] fArr, int i5) {
        double d5 = f5;
        double d6 = f6;
        double d7 = f7;
        double d8 = d6 * 2.0d;
        double d9 = (d5 - d8) + d7;
        if (d9 == 0.0d) {
            if (d6 == d7) {
                return 0;
            }
            return e((float) ((d8 - d7) / (d8 - (d7 * 2.0d))), fArr, i5);
        }
        double d10 = -Math.sqrt((d6 * d6) - (d7 * d5));
        double d11 = (-d5) + d6;
        int iE = e((float) ((-(d10 + d11)) / d9), fArr, i5);
        int iE2 = iE + e((float) ((d10 - d11) / d9), fArr, i5 + iE);
        if (iE2 <= 1) {
            return iE2;
        }
        float f8 = fArr[i5];
        int i6 = i5 + 1;
        float f9 = fArr[i6];
        if (f8 <= f9) {
            return f8 == f9 ? iE2 - 1 : iE2;
        }
        fArr[i5] = f9;
        fArr[i6] = f8;
        return iE2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(float f5, float[] fArr, int i5) {
        float f6 = f5 >= 0.0f ? f5 : 0.0f;
        if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (Math.abs(f6 - f5) > 1.05E-6f) {
            f6 = Float.NaN;
        }
        fArr[i5] = f6;
        return !Float.isNaN(f6) ? 1 : 0;
    }
}
