package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n extends j3.h implements y.d {

    /* renamed from: n, reason: collision with root package name */
    private final d f27n;

    public n(d dVar) {
        this.f27n = dVar;
    }

    @Override // j3.a
    public int b() {
        return this.f27n.size();
    }

    public boolean c(Map.Entry entry) {
        if (entry == null) {
            return false;
        }
        Object obj = this.f27n.get(entry.getKey());
        return obj != null ? v3.n.a(obj, entry.getValue()) : entry.getValue() == null && this.f27n.containsKey(entry.getKey());
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return c((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new o(this.f27n.q());
    }
}
