package androidx.lifecycle;

import android.view.View;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p0 {
    public static final n0 a(View view) {
        v3.n.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(w2.c.f5853a);
            n0 n0Var = tag instanceof n0 ? (n0) tag : null;
            if (n0Var != null) {
                return n0Var;
            }
            Object objA = o2.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, n0 n0Var) {
        v3.n.e(view, "<this>");
        view.setTag(w2.c.f5853a, n0Var);
    }
}
