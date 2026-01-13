package q1;

import android.os.Build;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c0 {
    public static final y a() {
        return Build.VERSION.SDK_INT >= 28 ? new a0() : new b0();
    }

    public static final String b(String str, r rVar) {
        int iF = rVar.f() / 100;
        if (iF >= 0 && iF < 2) {
            return str + "-thin";
        }
        if (2 <= iF && iF < 4) {
            return str + "-light";
        }
        if (iF == 4) {
            return str;
        }
        if (iF == 5) {
            return str + "-medium";
        }
        if ((6 <= iF && iF < 8) || 8 > iF || iF >= 11) {
            return str;
        }
        return str + "-black";
    }
}
