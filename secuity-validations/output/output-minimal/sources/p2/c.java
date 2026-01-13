package p2;

import java.util.ArrayList;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f4137a = new ArrayList();

    public final void a(b bVar) {
        n.e(bVar, "listener");
        this.f4137a.add(bVar);
    }

    public final void b(b bVar) {
        n.e(bVar, "listener");
        this.f4137a.remove(bVar);
    }
}
