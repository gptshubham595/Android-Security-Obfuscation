package androidx.lifecycle;

import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o0 {
    public static final o a(View view) {
        v3.n.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(v2.a.f5589a);
            o oVar = tag instanceof o ? (o) tag : null;
            if (oVar != null) {
                return oVar;
            }
            Object objA = o2.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, o oVar) {
        v3.n.e(view, "<this>");
        view.setTag(v2.a.f5589a, oVar);
    }
}
