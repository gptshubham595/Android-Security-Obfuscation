package j3;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class i0 extends h0 {
    public static Map b(Map map) {
        v3.n.e(map, "builder");
        return ((k3.d) map).n();
    }

    public static Map c(int i5) {
        return new k3.d(i5);
    }

    public static int d(int i5) {
        if (i5 < 0) {
            return i5;
        }
        if (i5 < 3) {
            return i5 + 1;
        }
        if (i5 < 1073741824) {
            return (int) ((i5 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final Map e(i3.n nVar) {
        v3.n.e(nVar, "pair");
        Map mapSingletonMap = Collections.singletonMap(nVar.c(), nVar.d());
        v3.n.d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static final Map f(Map map) {
        v3.n.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        v3.n.d(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
