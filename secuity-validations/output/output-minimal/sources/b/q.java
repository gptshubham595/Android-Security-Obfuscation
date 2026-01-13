package b;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import b.k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final int f1307a = Color.argb(230, 255, 255, 255);

    /* renamed from: b, reason: collision with root package name */
    private static final int f1308b = Color.argb(128, 27, 27, 27);

    /* renamed from: c, reason: collision with root package name */
    private static b0 f1309c;

    public static final void a(o oVar, k0 k0Var, k0 k0Var2) {
        v3.n.e(oVar, "<this>");
        v3.n.e(k0Var, "statusBarStyle");
        v3.n.e(k0Var2, "navigationBarStyle");
        View decorView = oVar.getWindow().getDecorView();
        v3.n.d(decorView, "getDecorView(...)");
        u3.l lVarB = k0Var.b();
        Resources resources = decorView.getResources();
        v3.n.d(resources, "getResources(...)");
        boolean zBooleanValue = ((Boolean) lVarB.i(resources)).booleanValue();
        u3.l lVarB2 = k0Var2.b();
        Resources resources2 = decorView.getResources();
        v3.n.d(resources2, "getResources(...)");
        boolean zBooleanValue2 = ((Boolean) lVarB2.i(resources2)).booleanValue();
        b0 zVar = f1309c;
        if (zVar == null) {
            int i5 = Build.VERSION.SDK_INT;
            zVar = i5 >= 35 ? new z() : i5 >= 30 ? new y() : i5 >= 29 ? new x() : i5 >= 28 ? new u() : i5 >= 26 ? new s() : new r();
            f1309c = zVar;
        }
        b0 b0Var = zVar;
        Window window = oVar.getWindow();
        v3.n.d(window, "getWindow(...)");
        b0Var.a(k0Var, k0Var2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = oVar.getWindow();
        v3.n.d(window2, "getWindow(...)");
        b0Var.b(window2);
    }

    public static /* synthetic */ void b(o oVar, k0 k0Var, k0 k0Var2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            k0Var = k0.a.c(k0.f1278e, 0, 0, null, 4, null);
        }
        if ((i5 & 2) != 0) {
            k0Var2 = k0.a.c(k0.f1278e, f1307a, f1308b, null, 4, null);
        }
        a(oVar, k0Var, k0Var2);
    }
}
