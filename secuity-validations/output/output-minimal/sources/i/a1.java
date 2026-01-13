package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract class a1 implements Set, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final y0 f2526m;

    public a1(y0 y0Var) {
        v3.n.e(y0Var, "parent");
        this.f2526m = y0Var;
    }

    public int b() {
        return this.f2526m.f2695d;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f2526m.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        v3.n.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f2526m.a(it.next())) {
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
        return v3.n.a(this.f2526m, ((a1) obj).f2526m);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f2526m.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f2526m.d();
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
        return this.f2526m.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        v3.n.e(objArr, "array");
        return v3.g.b(this, objArr);
    }
}
