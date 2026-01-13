package i1;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f2803a = new HashMap();

    public final void a() {
        this.f2803a.clear();
    }

    public final void b(int i5) {
        Iterator it = this.f2803a.entrySet().iterator();
        while (it.hasNext()) {
            e.b.a(((WeakReference) ((Map.Entry) it.next()).getValue()).get());
            it.remove();
        }
    }
}
