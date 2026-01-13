package a3;

import android.view.View;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m {
    public static final i a(View view) {
        n.e(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(a.f44a);
            i iVar = tag instanceof i ? (i) tag : null;
            if (iVar != null) {
                return iVar;
            }
            Object objA = o2.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    public static final void b(View view, i iVar) {
        n.e(view, "<this>");
        view.setTag(a.f44a, iVar);
    }
}
