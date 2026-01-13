package androidx.lifecycle;

import androidx.lifecycle.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q {
    public static final void a(o oVar, k.b bVar, k.b bVar2) {
        v3.n.e(bVar, "current");
        v3.n.e(bVar2, "next");
        if (bVar == k.b.f1122n && bVar2 == k.b.f1121m) {
            throw new IllegalStateException(("State must be at least '" + k.b.f1123o + "' to be moved to '" + bVar2 + "' in component " + oVar).toString());
        }
        k.b bVar3 = k.b.f1121m;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + oVar).toString());
    }
}
