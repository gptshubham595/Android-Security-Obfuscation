package p2;

import android.view.View;
import k2.m;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final int f4135a = d.f4139b;

    /* renamed from: b, reason: collision with root package name */
    private static final int f4136b = d.f4138a;

    public static final void a(View view, b bVar) {
        n.e(view, "<this>");
        n.e(bVar, "listener");
        b(view).a(bVar);
    }

    private static final c b(View view) {
        int i5 = f4135a;
        c cVar = (c) view.getTag(i5);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        view.setTag(i5, cVar2);
        return cVar2;
    }

    public static final boolean c(View view) {
        n.e(view, "<this>");
        Object tag = view.getTag(f4136b);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean d(View view) {
        n.e(view, "<this>");
        for (Object obj : m.a(view)) {
            if ((obj instanceof View) && c((View) obj)) {
                return true;
            }
        }
        return false;
    }

    public static final void e(View view, b bVar) {
        n.e(view, "<this>");
        n.e(bVar, "listener");
        b(view).b(bVar);
    }
}
