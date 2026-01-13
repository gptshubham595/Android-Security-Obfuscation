package o0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    public static final String a(float f5, int i5) {
        if (Float.isNaN(f5)) {
            return "NaN";
        }
        if (Float.isInfinite(f5)) {
            return f5 < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(i5, 0);
        float fPow = (float) Math.pow(10.0f, iMax);
        float f6 = f5 * fPow;
        int i6 = (int) f6;
        if (f6 - i6 >= 0.5f) {
            i6++;
        }
        float f7 = i6 / fPow;
        return iMax > 0 ? String.valueOf(f7) : String.valueOf((int) f7);
    }
}
