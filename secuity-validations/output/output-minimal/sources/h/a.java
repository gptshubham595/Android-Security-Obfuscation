package h;

import h.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: q, reason: collision with root package name */
    private final HashMap f2371q = new HashMap();

    @Override // h.b
    protected b.c b(Object obj) {
        return (b.c) this.f2371q.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f2371q.containsKey(obj);
    }

    @Override // h.b
    public Object h(Object obj) {
        Object objH = super.h(obj);
        this.f2371q.remove(obj);
        return objH;
    }

    public Map.Entry i(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f2371q.get(obj)).f2379p;
        }
        return null;
    }

    public Object j(Object obj, Object obj2) {
        b.c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f2377n;
        }
        this.f2371q.put(obj, g(obj, obj2));
        return null;
    }
}
