package b;

import android.view.View;
import android.view.Window;
import k2.d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class x extends u {
    @Override // b.s, b.b0
    public void a(k0 k0Var, k0 k0Var2, Window window, View view, boolean z4, boolean z5) {
        v3.n.e(k0Var, "statusBarStyle");
        v3.n.e(k0Var2, "navigationBarStyle");
        v3.n.e(window, "window");
        v3.n.e(view, "view");
        k2.n.a(window, false);
        window.setStatusBarColor(k0Var.e(z4));
        window.setNavigationBarColor(k0Var2.e(z5));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(k0Var2.c() == 0);
        d1 d1Var = new d1(window, view);
        d1Var.b(!z4);
        d1Var.a(true ^ z5);
    }
}
