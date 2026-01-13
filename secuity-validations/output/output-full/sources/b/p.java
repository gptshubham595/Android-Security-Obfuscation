package b;

import android.os.Build;
import android.view.View;
import android.view.Window;
import h2.r0;
import h2.s0;
import h2.u0;
import h2.v0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class p extends o {
    @Override // b.m, r3.a
    public void K(x xVar, x xVar2, Window window, View view, boolean z4, boolean z5) {
        p3.g.e(xVar, "statusBarStyle");
        p3.g.e(xVar2, "navigationBarStyle");
        p3.g.e(window, "window");
        p3.g.e(view, "view");
        a.a.I(window);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        int i4 = Build.VERSION.SDK_INT;
        a.a v0Var = i4 >= 35 ? new v0(window) : i4 >= 30 ? new u0(window) : i4 >= 26 ? new s0(window) : new r0(window);
        v0Var.G(!z4);
        v0Var.F(!z5);
    }
}
