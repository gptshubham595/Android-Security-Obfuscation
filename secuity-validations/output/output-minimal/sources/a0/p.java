package a0;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p extends j3.h implements y.d {

    /* renamed from: n, reason: collision with root package name */
    private final d f28n;

    public p(d dVar) {
        this.f28n = dVar;
    }

    @Override // j3.a
    public int b() {
        return this.f28n.size();
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f28n.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new q(this.f28n.q());
    }
}
