package j3;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j0 extends i0 {
    public static Map g() {
        d0 d0Var = d0.f2952m;
        v3.n.c(d0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return d0Var;
    }

    public static Object h(Map map, Object obj) {
        v3.n.e(map, "<this>");
        return h0.a(map, obj);
    }

    public static final Map i(Map map) {
        v3.n.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? map : i0.f(map) : g();
    }

    public static final void j(Map map, Iterable iterable) {
        v3.n.e(map, "<this>");
        v3.n.e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            i3.n nVar = (i3.n) it.next();
            map.put(nVar.a(), nVar.b());
        }
    }

    public static Map k(Iterable iterable) {
        v3.n.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return i(l(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return g();
        }
        if (size != 1) {
            return l(iterable, new LinkedHashMap(i0.d(collection.size())));
        }
        return i0.e((i3.n) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
    }

    public static final Map l(Iterable iterable, Map map) {
        v3.n.e(iterable, "<this>");
        v3.n.e(map, "destination");
        j(map, iterable);
        return map;
    }

    public static Map m(Map map) {
        v3.n.e(map, "<this>");
        int size = map.size();
        return size != 0 ? size != 1 ? n(map) : i0.f(map) : g();
    }

    public static Map n(Map map) {
        v3.n.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
