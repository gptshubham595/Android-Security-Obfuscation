package m3;

import java.io.Serializable;
import m3.g;
import u3.p;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h implements g, Serializable {

    /* renamed from: m, reason: collision with root package name */
    public static final h f3540m = new h();

    private h() {
    }

    @Override // m3.g
    public g.b a(g.c cVar) {
        n.e(cVar, "key");
        return null;
    }

    @Override // m3.g
    public g h(g.c cVar) {
        n.e(cVar, "key");
        return this;
    }

    public int hashCode() {
        return 0;
    }

    @Override // m3.g
    public g t(g gVar) {
        n.e(gVar, "context");
        return gVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // m3.g
    public Object z(Object obj, p pVar) {
        n.e(pVar, "operation");
        return obj;
    }
}
