package x1;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3749a;

    public static final float a(float f4, float[] fArr, float[] fArr2) {
        float f5;
        float f6;
        float f7;
        float f8;
        float fAbs = Math.abs(f4);
        float fSignum = Math.signum(f4);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i4 = -(iBinarySearch + 1);
        int i5 = i4 - 1;
        if (i5 >= fArr.length - 1) {
            float f9 = fArr[fArr.length - 1];
            float f10 = fArr2[fArr.length - 1];
            if (f9 == 0.0f) {
                return 0.0f;
            }
            return (f10 / f9) * f4;
        }
        if (i5 == -1) {
            float f11 = fArr[0];
            f7 = fArr2[0];
            f8 = f11;
            f6 = 0.0f;
            f5 = 0.0f;
        } else {
            float f12 = fArr[i5];
            float f13 = fArr[i4];
            f5 = fArr2[i5];
            f6 = f12;
            f7 = fArr2[i4];
            f8 = f13;
        }
        return (((f7 - f5) * Math.max(0.0f, Math.min(1.0f, f6 == f8 ? 0.0f : (fAbs - f6) / (f8 - f6)))) + f5) * fSignum;
    }

    public String toString() {
        switch (this.f3749a) {
            case 2:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
