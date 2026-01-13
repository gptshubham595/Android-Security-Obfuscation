package j;

import java.util.LinkedHashMap;
import java.util.Set;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f2836a;

    public c(int i5, float f5) {
        this.f2836a = new LinkedHashMap(i5, f5, true);
    }

    public final Object a(Object obj) {
        n.e(obj, "key");
        return this.f2836a.get(obj);
    }

    public final Set b() {
        Set setEntrySet = this.f2836a.entrySet();
        n.d(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f2836a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        n.e(obj, "key");
        n.e(obj2, "value");
        return this.f2836a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        n.e(obj, "key");
        return this.f2836a.remove(obj);
    }
}
