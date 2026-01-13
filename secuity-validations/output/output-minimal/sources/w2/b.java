package w2;

import java.util.Map;
import v3.h;
import v3.n;
import w2.a;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends a {
    public b(Map map) {
        n.e(map, "initialExtras");
        b().putAll(map);
    }

    @Override // w2.a
    public Object a(a.c cVar) {
        n.e(cVar, "key");
        return b().get(cVar);
    }

    public final void c(a.c cVar, Object obj) {
        n.e(cVar, "key");
        b().put(cVar, obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        this(aVar.b());
        n.e(aVar, "initialExtras");
    }

    public /* synthetic */ b(a aVar, int i5, h hVar) {
        this((i5 & 1) != 0 ? a.b.f5852c : aVar);
    }
}
