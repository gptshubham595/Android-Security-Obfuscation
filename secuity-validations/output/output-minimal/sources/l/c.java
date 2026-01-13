package l;

import android.content.res.Configuration;
import androidx.compose.ui.platform.n0;
import v.l;
import v.v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    public static final boolean a(l lVar, int i5) {
        if (v.L()) {
            v.U(-882615028, i5, -1, "androidx.compose.foundation._isSystemInDarkTheme (DarkTheme.android.kt:46)");
        }
        boolean z4 = (((Configuration) lVar.q(n0.f())).uiMode & 48) == 32;
        if (v.L()) {
            v.T();
        }
        return z4;
    }
}
