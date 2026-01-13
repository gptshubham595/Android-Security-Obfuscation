package s2;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f4881a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4882b;

    protected b(float[] fArr) {
        this.f4881a = fArr;
        this.f4882b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f5) {
        if (f5 >= 1.0f) {
            return 1.0f;
        }
        if (f5 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f4881a;
        int iMin = Math.min((int) ((fArr.length - 1) * f5), fArr.length - 2);
        float f6 = this.f4882b;
        float f7 = (f5 - (iMin * f6)) / f6;
        float[] fArr2 = this.f4881a;
        float f8 = fArr2[iMin];
        return f8 + (f7 * (fArr2[iMin + 1] - f8));
    }
}
