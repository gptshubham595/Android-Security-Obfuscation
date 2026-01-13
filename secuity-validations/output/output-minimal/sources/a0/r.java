package a0;

import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r extends j3.a implements y.b {

    /* renamed from: m, reason: collision with root package name */
    private final d f29m;

    public r(d dVar) {
        this.f29m = dVar;
    }

    @Override // j3.a
    public int b() {
        return this.f29m.size();
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f29m.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new s(this.f29m.q());
    }
}
