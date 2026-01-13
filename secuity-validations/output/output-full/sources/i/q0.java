package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q0 implements Collection, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1569d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1570e;

    public q0() {
        int i4 = l0.f1550a;
        this.f1570e = new c0(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                return ((c0) this.f1570e).a(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((c0) this.f1570e).b();
                return;
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f1569d) {
            case 0:
                return ((f0) this.f1570e).d(obj);
            default:
                return ((c0) this.f1570e).c(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f1569d) {
            case 0:
                p3.g.e(collection, "elements");
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!((f0) this.f1570e).d(it.next())) {
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!((c0) this.f1570e).c(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.f1569d) {
            case 0:
                return ((f0) this.f1570e).i();
            default:
                return ((c0) this.f1570e).f1479g == 0;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f1569d) {
            case 0:
                return o1.b.o(new h(this, null, 2));
            default:
                c0 c0Var = (c0) this.f1570e;
                c0Var.getClass();
                return new b0.c(new e0(c0Var));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                return ((c0) this.f1570e).g(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                return ((c0) this.f1570e).g(collection);
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f1569d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                return ((c0) this.f1570e).i(collection);
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.f1569d) {
            case 0:
                return ((f0) this.f1570e).f1503e;
            default:
                return ((c0) this.f1570e).f1479g;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.f1569d) {
        }
        return p3.g.j(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f1569d) {
            case 0:
                p3.g.e(objArr, "array");
                break;
        }
        return p3.g.k(this, objArr);
    }

    public q0(f0 f0Var) {
        p3.g.e(f0Var, "parent");
        this.f1570e = f0Var;
    }
}
