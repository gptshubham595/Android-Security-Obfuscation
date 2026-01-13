package y1;

import android.content.Context;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    public static final d a(Context context) {
        float f5 = context.getResources().getConfiguration().fontScale;
        float f6 = context.getResources().getDisplayMetrics().density;
        z1.a aVarB = z1.b.f6250a.b(f5);
        if (aVarB == null) {
            aVarB = new t(f5);
        }
        return new g(f6, f5, aVarB);
    }
}
