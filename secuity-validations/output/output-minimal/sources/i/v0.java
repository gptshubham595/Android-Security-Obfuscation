package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class v0 implements Set, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final t0 f2672m;

    public v0(t0 t0Var) {
        v3.n.e(t0Var, "parent");
        this.f2672m = t0Var;
    }

    public int b() {
        return this.f2672m.f2663g;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f2672m.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        v3.n.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f2672m.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return v3.n.a(this.f2672m, ((v0) obj).f2672m);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f2672m.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f2672m.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    public String toString() {
        return this.f2672m.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        v3.n.e(objArr, "array");
        return v3.g.b(this, objArr);
    }
}
