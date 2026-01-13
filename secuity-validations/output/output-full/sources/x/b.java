package x;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements List, q3.b {

    /* renamed from: d, reason: collision with root package name */
    public final e f3735d;

    public b(e eVar) {
        this.f3735d = eVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f3735d.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        e eVar = this.f3735d;
        return eVar.e(eVar.f3743f, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f3735d.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f3735d.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        e eVar = this.f3735d;
        eVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!eVar.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        f.a(i4, this);
        return this.f3735d.f3741d[i4];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f3735d.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3735d.f3743f == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new d(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        e eVar = this.f3735d;
        Object[] objArr = eVar.f3741d;
        for (int i4 = eVar.f3743f - 1; i4 >= 0; i4--) {
            if (p3.g.a(obj, objArr[i4])) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new d(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f3735d.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        e eVar = this.f3735d;
        eVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i4 = eVar.f3743f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            eVar.j(it.next());
        }
        return i4 != eVar.f3743f;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        e eVar = this.f3735d;
        int i4 = eVar.f3743f;
        for (int i5 = i4 - 1; -1 < i5; i5--) {
            if (!collection.contains(eVar.f3741d[i5])) {
                eVar.k(i5);
            }
        }
        return i4 != eVar.f3743f;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        f.a(i4, this);
        Object[] objArr = this.f3735d.f3741d;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3735d.f3743f;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        f.b(this, i4, i5);
        return new c(this, i4, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return p3.g.j(this);
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f3735d.a(i4, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new d(i4, this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        f.a(i4, this);
        return this.f3735d.k(i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return p3.g.k(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return this.f3735d.e(i4, collection);
    }
}
