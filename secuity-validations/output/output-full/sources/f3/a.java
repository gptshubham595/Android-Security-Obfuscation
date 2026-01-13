package f3;

import b1.o;
import e3.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a extends e3.g implements RandomAccess, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public Object[] f1267d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1268e;

    /* renamed from: f, reason: collision with root package name */
    public int f1269f;

    /* renamed from: g, reason: collision with root package name */
    public final a f1270g;

    /* renamed from: h, reason: collision with root package name */
    public final b f1271h;

    public a(Object[] objArr, int i4, int i5, a aVar, b bVar) {
        p3.g.e(objArr, "backing");
        p3.g.e(bVar, "root");
        this.f1267d = objArr;
        this.f1268e = i4;
        this.f1269f = i5;
        this.f1270g = aVar;
        this.f1271h = bVar;
        ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
    }

    @Override // e3.g
    public final int a() {
        f();
        return this.f1269f;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f1268e + this.f1269f, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        p3.g.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f1268e + this.f1269f, collection, size);
        return size > 0;
    }

    @Override // e3.g
    public final Object b(int i4) {
        g();
        f();
        int i5 = this.f1269f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return h(this.f1268e + i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.f1268e, this.f1269f);
    }

    public final void d(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        b bVar = this.f1271h;
        a aVar = this.f1270g;
        if (aVar != null) {
            aVar.d(i4, collection, i5);
        } else {
            b bVar2 = b.f1272g;
            bVar.d(i4, collection, i5);
        }
        this.f1267d = bVar.f1273d;
        this.f1269f += i5;
    }

    public final void e(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f1271h;
        a aVar = this.f1270g;
        if (aVar != null) {
            aVar.e(i4, obj);
        } else {
            b bVar2 = b.f1272g;
            bVar.e(i4, obj);
        }
        this.f1267d = bVar.f1273d;
        this.f1269f++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f1267d;
            int i4 = this.f1269f;
            if (i4 == list.size()) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (p3.g.a(objArr[this.f1268e + i5], list.get(i5))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (((AbstractList) this.f1271h).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.f1271h.f1275f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        f();
        int i5 = this.f1269f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return this.f1267d[this.f1268e + i4];
    }

    public final Object h(int i4) {
        Object objH;
        ((AbstractList) this).modCount++;
        a aVar = this.f1270g;
        if (aVar != null) {
            objH = aVar.h(i4);
        } else {
            b bVar = b.f1272g;
            objH = this.f1271h.h(i4);
        }
        this.f1269f--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f1267d;
        int i4 = this.f1269f;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[this.f1268e + i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f1270g;
        if (aVar != null) {
            aVar.i(i4, i5);
        } else {
            b bVar = b.f1272g;
            this.f1271h.i(i4, i5);
        }
        this.f1269f -= i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i4 = 0; i4 < this.f1269f; i4++) {
            if (p3.g.a(this.f1267d[this.f1268e + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f1269f == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i4, int i5, Collection collection, boolean z4) {
        int iJ;
        a aVar = this.f1270g;
        if (aVar != null) {
            iJ = aVar.j(i4, i5, collection, z4);
        } else {
            b bVar = b.f1272g;
            iJ = this.f1271h.j(i4, i5, collection, z4);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f1269f -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i4 = this.f1269f - 1; i4 >= 0; i4--) {
            if (p3.g.a(this.f1267d[this.f1268e + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        p3.g.e(collection, "elements");
        g();
        f();
        return j(this.f1268e, this.f1269f, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        p3.g.e(collection, "elements");
        g();
        f();
        return j(this.f1268e, this.f1269f, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        g();
        f();
        int i5 = this.f1269f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        Object[] objArr = this.f1267d;
        int i6 = this.f1268e;
        Object obj2 = objArr[i6 + i4];
        objArr[i6 + i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        r3.a.k(i4, i5, this.f1269f);
        return new a(this.f1267d, this.f1268e + i4, i5 - i4, this, this.f1271h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        p3.g.e(objArr, "array");
        f();
        int length = objArr.length;
        int i4 = this.f1269f;
        int i5 = this.f1268e;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f1267d, i5, i4 + i5, objArr.getClass());
            p3.g.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        l.P(this.f1267d, objArr, 0, i5, i4 + i5);
        int i6 = this.f1269f;
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return r3.a.f(this.f1267d, this.f1268e, this.f1269f, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        f();
        int i5 = this.f1269f;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return new o(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        g();
        f();
        int i5 = this.f1269f;
        if (i4 >= 0 && i4 <= i5) {
            e(this.f1268e + i4, obj);
            return;
        }
        throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        p3.g.e(collection, "elements");
        g();
        f();
        int i5 = this.f1269f;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            d(this.f1268e + i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f1267d;
        int i4 = this.f1269f;
        int i5 = this.f1268e;
        return l.S(objArr, i5, i4 + i5);
    }
}
