package t1;

import j3.q;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements Collection, w3.a {

    /* renamed from: o, reason: collision with root package name */
    public static final a f4892o = new a(null);

    /* renamed from: p, reason: collision with root package name */
    private static final e f4893p = new e(q.k());

    /* renamed from: m, reason: collision with root package name */
    private final List f4894m;

    /* renamed from: n, reason: collision with root package name */
    private final int f4895n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final e a() {
            return g.a().a();
        }

        public final e b() {
            return e.f4893p;
        }

        private a() {
        }
    }

    public e(List list) {
        this.f4894m = list;
        this.f4895n = list.size();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean c(d dVar) {
        return this.f4894m.contains(dVar);
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof d) {
            return c((d) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f4894m.containsAll(collection);
    }

    public final d d(int i5) {
        return (d) this.f4894m.get(i5);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.a(this.f4894m, ((e) obj).f4894m);
    }

    public final List h() {
        return this.f4894m;
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f4894m.hashCode();
    }

    public int i() {
        return this.f4895n;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f4894m.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f4894m.iterator();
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
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return i();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    public String toString() {
        return "LocaleList(localeList=" + this.f4894m + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return v3.g.b(this, objArr);
    }
}
