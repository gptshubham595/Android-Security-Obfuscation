package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o3 {

    /* renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f752a = new ViewGroup.LayoutParams(-2, -2);

    public static final v.a a(d1.g0 g0Var) {
        return new d1.e2(g0Var);
    }

    private static final v.w b(AndroidComposeView androidComposeView, v.x xVar, u3.p pVar) {
        if (g2.b() && androidComposeView.getTag(i0.n.K) == null) {
            androidComposeView.setTag(i0.n.K, Collections.newSetFromMap(new WeakHashMap()));
        }
        Object tag = androidComposeView.getView().getTag(i0.n.L);
        l3 l3Var = tag instanceof l3 ? (l3) tag : null;
        if (l3Var == null) {
            l3Var = new l3(androidComposeView, v.c0.a(new d1.e2(androidComposeView.getRoot()), xVar));
            androidComposeView.getView().setTag(i0.n.L, l3Var);
        }
        l3Var.j(pVar);
        if (!v3.n.a(androidComposeView.getCoroutineContext(), xVar.j())) {
            androidComposeView.setCoroutineContext(xVar.j());
        }
        return l3Var;
    }

    public static final v.w c(a aVar, v.x xVar, u3.p pVar) {
        c2.f568a.b();
        AndroidComposeView androidComposeView = null;
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            aVar.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(aVar.getContext(), xVar.j());
            aVar.addView(androidComposeView.getView(), f752a);
        }
        return b(androidComposeView, xVar, pVar);
    }
}
