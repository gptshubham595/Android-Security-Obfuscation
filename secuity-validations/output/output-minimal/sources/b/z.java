package b;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import k2.d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class z extends y {
    @Override // b.x, b.s, b.b0
    public void a(k0 k0Var, k0 k0Var2, Window window, View view, boolean z4, boolean z5) {
        v3.n.e(k0Var, "statusBarStyle");
        v3.n.e(k0Var2, "navigationBarStyle");
        v3.n.e(window, "window");
        v3.n.e(view, "view");
        k2.n.a(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            int iE = k0Var.e(z4);
            int iE2 = k0Var2.e(z5);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new n2.d(viewGroup.getContext(), j3.q.n(new n2.a(2, iE), new n2.a(1, iE2), new n2.a(4, iE2), new n2.a(8, iE2))));
        }
        window.setNavigationBarContrastEnforced(k0Var2.c() == 0);
        d1 d1Var = new d1(window, view);
        d1Var.b(!z4);
        d1Var.a(!z5);
    }
}
