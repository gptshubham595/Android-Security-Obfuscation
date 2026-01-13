package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h extends a {

    /* renamed from: m, reason: collision with root package name */
    private final f f23m;

    public h(f fVar) {
        this.f23m = fVar;
    }

    @Override // j3.g
    public int b() {
        return this.f23m.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f23m.clear();
    }

    @Override // a0.a
    public boolean d(Map.Entry entry) {
        Object obj = this.f23m.get(entry.getKey());
        return obj != null ? v3.n.a(obj, entry.getValue()) : entry.getValue() == null && this.f23m.containsKey(entry.getKey());
    }

    @Override // a0.a
    public boolean i(Map.Entry entry) {
        return this.f23m.remove(entry.getKey(), entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new i(this.f23m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        throw new UnsupportedOperationException();
    }
}
