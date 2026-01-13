package f3;

import b1.o;
import e3.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends e3.g implements RandomAccess, Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final b f1272g;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f1273d;

    /* renamed from: e, reason: collision with root package name */
    public int f1274e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1275f;

    static {
        b bVar = new b(0);
        bVar.f1275f = true;
        f1272g = bVar;
    }

    public b(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f1273d = new Object[i4];
    }

    @Override // e3.g
    public final int a() {
        return this.f1274e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i4 = this.f1274e;
        ((AbstractList) this).modCount++;
        g(i4, 1);
        this.f1273d[i4] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        p3.g.e(collection, "elements");
        f();
        int size = collection.size();
        d(this.f1274e, collection, size);
        return size > 0;
    }

    @Override // e3.g
    public final Object b(int i4) {
        f();
        int i5 = this.f1274e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return h(i4);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        i(0, this.f1274e);
    }

    public final void d(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        g(i4, i5);
        Iterator it = collection.iterator();
        for (int i6 = 0; i6 < i5; i6++) {
            this.f1273d[i4 + i6] = it.next();
        }
    }

    public final void e(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        g(i4, 1);
        this.f1273d[i4] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f1273d;
            int i4 = this.f1274e;
            if (i4 == list.size()) {
                for (int i5 = 0; i5 < i4; i5++) {
                    if (p3.g.a(objArr[i5], list.get(i5))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (this.f1275f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void g(int i4, int i5) {
        int i6 = this.f1274e + i5;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f1273d;
        if (i6 > objArr.length) {
            int length = objArr.length;
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i7);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1273d = objArrCopyOf;
        }
        Object[] objArr2 = this.f1273d;
        l.P(objArr2, objArr2, i4 + i5, i4, this.f1274e);
        this.f1274e += i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int i5 = this.f1274e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return this.f1273d[i4];
    }

    public final Object h(int i4) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f1273d;
        Object obj = objArr[i4];
        l.P(objArr, objArr, i4, i4 + 1, this.f1274e);
        Object[] objArr2 = this.f1273d;
        int i5 = this.f1274e - 1;
        p3.g.e(objArr2, "<this>");
        objArr2[i5] = null;
        this.f1274e--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f1273d;
        int i4 = this.f1274e;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f1273d;
        l.P(objArr, objArr, i4, i4 + i5, this.f1274e);
        Object[] objArr2 = this.f1273d;
        int i6 = this.f1274e;
        r3.a.I(objArr2, i6 - i5, i6);
        this.f1274e -= i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i4 = 0; i4 < this.f1274e; i4++) {
            if (p3.g.a(this.f1273d[i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f1274e == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i4, int i5, Collection collection, boolean z4) {
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            int i8 = i4 + i6;
            if (collection.contains(this.f1273d[i8]) == z4) {
                Object[] objArr = this.f1273d;
                i6++;
                objArr[i7 + i4] = objArr[i8];
                i7++;
            } else {
                i6++;
            }
        }
        int i9 = i5 - i7;
        Object[] objArr2 = this.f1273d;
        l.P(objArr2, objArr2, i4 + i7, i5 + i4, this.f1274e);
        Object[] objArr3 = this.f1273d;
        int i10 = this.f1274e;
        r3.a.I(objArr3, i10 - i9, i10);
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f1274e -= i9;
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i4 = this.f1274e - 1; i4 >= 0; i4--) {
            if (p3.g.a(this.f1273d[i4], obj)) {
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
        f();
        return j(0, this.f1274e, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        p3.g.e(collection, "elements");
        f();
        return j(0, this.f1274e, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        f();
        int i5 = this.f1274e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        Object[] objArr = this.f1273d;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        r3.a.k(i4, i5, this.f1274e);
        return new a(this.f1273d, i4, i5 - i4, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        p3.g.e(objArr, "array");
        int length = objArr.length;
        int i4 = this.f1274e;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f1273d, 0, i4, objArr.getClass());
            p3.g.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        l.P(this.f1273d, objArr, 0, 0, i4);
        int i5 = this.f1274e;
        if (i5 < objArr.length) {
            objArr[i5] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return r3.a.f(this.f1273d, 0, this.f1274e, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        int i5 = this.f1274e;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
        }
        return new o(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        p3.g.e(collection, "elements");
        f();
        int i5 = this.f1274e;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            d(i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        f();
        int i5 = this.f1274e;
        if (i4 >= 0 && i4 <= i5) {
            ((AbstractList) this).modCount++;
            g(i4, 1);
            this.f1273d[i4] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(b1.c.e("index: ", i4, ", size: ", i5));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return l.S(this.f1273d, 0, this.f1274e);
    }
}
