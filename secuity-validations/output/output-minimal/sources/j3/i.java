package j3;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i implements Collection, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final Object[] f2955m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f2956n;

    public i(Object[] objArr, boolean z4) {
        v3.n.e(objArr, "values");
        this.f2955m = objArr;
        this.f2956n = z4;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int b() {
        return this.f2955m.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return o.x(this.f2955m, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        v3.n.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f2955m.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return v3.c.a(this.f2955m);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        v3.n.e(objArr, "array");
        return v3.g.b(this, objArr);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return r.b(this.f2955m, this.f2956n);
    }
}
