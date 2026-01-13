package j3;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: p, reason: collision with root package name */
    public static final a f2957p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    private static final Object[] f2958q = new Object[0];

    /* renamed from: m, reason: collision with root package name */
    private int f2959m;

    /* renamed from: n, reason: collision with root package name */
    private Object[] f2960n = f2958q;

    /* renamed from: o, reason: collision with root package name */
    private int f2961o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    private final void d(int i5, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f2960n.length;
        while (i5 < length && it.hasNext()) {
            this.f2960n[i5] = it.next();
            i5++;
        }
        int i6 = this.f2959m;
        for (int i7 = 0; i7 < i6 && it.hasNext(); i7++) {
            this.f2960n[i7] = it.next();
        }
        this.f2961o = size() + collection.size();
    }

    private final void h(int i5) {
        Object[] objArr = new Object[i5];
        Object[] objArr2 = this.f2960n;
        n.g(objArr2, objArr, 0, this.f2959m, objArr2.length);
        Object[] objArr3 = this.f2960n;
        int length = objArr3.length;
        int i6 = this.f2959m;
        n.g(objArr3, objArr, length - i6, 0, i6);
        this.f2959m = 0;
        this.f2960n = objArr;
    }

    private final int i(int i5) {
        return i5 == 0 ? o.B(this.f2960n) : i5 - 1;
    }

    private final void j(int i5) {
        if (i5 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f2960n;
        if (i5 <= objArr.length) {
            return;
        }
        if (objArr == f2958q) {
            this.f2960n = new Object[y3.g.e(i5, 10)];
        } else {
            h(b.f2941m.d(objArr.length, i5));
        }
    }

    private final int k(int i5) {
        if (i5 == o.B(this.f2960n)) {
            return 0;
        }
        return i5 + 1;
    }

    private final int m(int i5) {
        return i5 < 0 ? i5 + this.f2960n.length : i5;
    }

    private final void n(int i5, int i6) {
        if (i5 < i6) {
            n.o(this.f2960n, null, i5, i6);
            return;
        }
        Object[] objArr = this.f2960n;
        n.o(objArr, null, i5, objArr.length);
        n.o(this.f2960n, null, 0, i6);
    }

    private final int o(int i5) {
        Object[] objArr = this.f2960n;
        return i5 >= objArr.length ? i5 - objArr.length : i5;
    }

    private final void p() {
        ((AbstractList) this).modCount++;
    }

    private final void r(int i5, int i6) {
        int iO = o(this.f2959m + (i5 - 1));
        int iO2 = o(this.f2959m + (i6 - 1));
        while (i5 > 0) {
            int i7 = iO + 1;
            int iMin = Math.min(i5, Math.min(i7, iO2 + 1));
            Object[] objArr = this.f2960n;
            int i8 = iO2 - iMin;
            int i9 = iO - iMin;
            n.g(objArr, objArr, i8 + 1, i9 + 1, i7);
            iO = m(i9);
            iO2 = m(i8);
            i5 -= iMin;
        }
    }

    private final void s(int i5, int i6) {
        int iO = o(this.f2959m + i6);
        int iO2 = o(this.f2959m + i5);
        int size = size();
        while (true) {
            size -= i6;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f2960n;
            i6 = Math.min(size, Math.min(objArr.length - iO, objArr.length - iO2));
            Object[] objArr2 = this.f2960n;
            int i7 = iO + i6;
            n.g(objArr2, objArr2, iO2, iO, i7);
            iO = o(i7);
            iO2 = o(iO2 + i6);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        v3.n.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        p();
        j(size() + collection.size());
        d(o(this.f2959m + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        p();
        j(size() + 1);
        int i5 = i(this.f2959m);
        this.f2959m = i5;
        this.f2960n[i5] = obj;
        this.f2961o = size() + 1;
    }

    public final void addLast(Object obj) {
        p();
        j(size() + 1);
        this.f2960n[o(this.f2959m + size())] = obj;
        this.f2961o = size() + 1;
    }

    @Override // j3.e
    public int b() {
        return this.f2961o;
    }

    @Override // j3.e
    public Object c(int i5) {
        b.f2941m.a(i5, size());
        if (i5 == s.m(this)) {
            return removeLast();
        }
        if (i5 == 0) {
            return removeFirst();
        }
        p();
        int iO = o(this.f2959m + i5);
        Object obj = this.f2960n[iO];
        if (i5 < (size() >> 1)) {
            int i6 = this.f2959m;
            if (iO >= i6) {
                Object[] objArr = this.f2960n;
                n.g(objArr, objArr, i6 + 1, i6, iO);
            } else {
                Object[] objArr2 = this.f2960n;
                n.g(objArr2, objArr2, 1, 0, iO);
                Object[] objArr3 = this.f2960n;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i7 = this.f2959m;
                n.g(objArr3, objArr3, i7 + 1, i7, objArr3.length - 1);
            }
            Object[] objArr4 = this.f2960n;
            int i8 = this.f2959m;
            objArr4[i8] = null;
            this.f2959m = k(i8);
        } else {
            int iO2 = o(this.f2959m + s.m(this));
            if (iO <= iO2) {
                Object[] objArr5 = this.f2960n;
                n.g(objArr5, objArr5, iO, iO + 1, iO2 + 1);
            } else {
                Object[] objArr6 = this.f2960n;
                n.g(objArr6, objArr6, iO, iO + 1, objArr6.length);
                Object[] objArr7 = this.f2960n;
                objArr7[objArr7.length - 1] = objArr7[0];
                n.g(objArr7, objArr7, 0, 1, iO2 + 1);
            }
            this.f2960n[iO2] = null;
        }
        this.f2961o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            p();
            n(this.f2959m, o(this.f2959m + size()));
        }
        this.f2959m = 0;
        this.f2961o = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i5) {
        b.f2941m.a(i5, size());
        return this.f2960n[o(this.f2959m + i5)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i5;
        int iO = o(this.f2959m + size());
        int length = this.f2959m;
        if (length < iO) {
            while (length < iO) {
                if (v3.n.a(obj, this.f2960n[length])) {
                    i5 = this.f2959m;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iO) {
            return -1;
        }
        int length2 = this.f2960n.length;
        while (true) {
            if (length >= length2) {
                for (int i6 = 0; i6 < iO; i6++) {
                    if (v3.n.a(obj, this.f2960n[i6])) {
                        length = i6 + this.f2960n.length;
                        i5 = this.f2959m;
                    }
                }
                return -1;
            }
            if (v3.n.a(obj, this.f2960n[length])) {
                i5 = this.f2959m;
                break;
            }
            length++;
        }
        return length - i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object l() {
        if (isEmpty()) {
            return null;
        }
        return this.f2960n[o(this.f2959m + s.m(this))];
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f2960n[o(this.f2959m + s.m(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iB;
        int i5;
        int iO = o(this.f2959m + size());
        int i6 = this.f2959m;
        if (i6 < iO) {
            iB = iO - 1;
            if (i6 <= iB) {
                while (!v3.n.a(obj, this.f2960n[iB])) {
                    if (iB != i6) {
                        iB--;
                    }
                }
                i5 = this.f2959m;
                return iB - i5;
            }
            return -1;
        }
        if (i6 > iO) {
            int i7 = iO - 1;
            while (true) {
                if (-1 >= i7) {
                    iB = o.B(this.f2960n);
                    int i8 = this.f2959m;
                    if (i8 <= iB) {
                        while (!v3.n.a(obj, this.f2960n[iB])) {
                            if (iB != i8) {
                                iB--;
                            }
                        }
                        i5 = this.f2959m;
                    }
                } else {
                    if (v3.n.a(obj, this.f2960n[i7])) {
                        iB = i7 + this.f2960n.length;
                        i5 = this.f2959m;
                        break;
                    }
                    i7--;
                }
            }
        }
        return -1;
    }

    public final Object q() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iO;
        v3.n.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f2960n.length != 0) {
            int iO2 = o(this.f2959m + size());
            int i5 = this.f2959m;
            if (i5 < iO2) {
                iO = i5;
                while (i5 < iO2) {
                    Object obj = this.f2960n[i5];
                    if (collection.contains(obj)) {
                        z4 = true;
                    } else {
                        this.f2960n[iO] = obj;
                        iO++;
                    }
                    i5++;
                }
                n.o(this.f2960n, null, iO, iO2);
            } else {
                int length = this.f2960n.length;
                boolean z5 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f2960n;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (collection.contains(obj2)) {
                        z5 = true;
                    } else {
                        this.f2960n[i6] = obj2;
                        i6++;
                    }
                    i5++;
                }
                iO = o(i6);
                for (int i7 = 0; i7 < iO2; i7++) {
                    Object[] objArr2 = this.f2960n;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (collection.contains(obj3)) {
                        z5 = true;
                    } else {
                        this.f2960n[iO] = obj3;
                        iO = k(iO);
                    }
                }
                z4 = z5;
            }
            if (z4) {
                p();
                this.f2961o = m(iO - this.f2959m);
            }
        }
        return z4;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        Object[] objArr = this.f2960n;
        int i5 = this.f2959m;
        Object obj = objArr[i5];
        objArr[i5] = null;
        this.f2959m = k(i5);
        this.f2961o = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        p();
        int iO = o(this.f2959m + s.m(this));
        Object[] objArr = this.f2960n;
        Object obj = objArr[iO];
        objArr[iO] = null;
        this.f2961o = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i5, int i6) {
        b.f2941m.c(i5, i6, size());
        int i7 = i6 - i5;
        if (i7 == 0) {
            return;
        }
        if (i7 == size()) {
            clear();
            return;
        }
        if (i7 == 1) {
            remove(i5);
            return;
        }
        p();
        if (i5 < size() - i6) {
            r(i5, i6);
            int iO = o(this.f2959m + i7);
            n(this.f2959m, iO);
            this.f2959m = iO;
        } else {
            s(i5, i6);
            int iO2 = o(this.f2959m + size());
            n(m(iO2 - i7), iO2);
        }
        this.f2961o = size() - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iO;
        v3.n.e(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f2960n.length != 0) {
            int iO2 = o(this.f2959m + size());
            int i5 = this.f2959m;
            if (i5 < iO2) {
                iO = i5;
                while (i5 < iO2) {
                    Object obj = this.f2960n[i5];
                    if (collection.contains(obj)) {
                        this.f2960n[iO] = obj;
                        iO++;
                    } else {
                        z4 = true;
                    }
                    i5++;
                }
                n.o(this.f2960n, null, iO, iO2);
            } else {
                int length = this.f2960n.length;
                boolean z5 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f2960n;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (collection.contains(obj2)) {
                        this.f2960n[i6] = obj2;
                        i6++;
                    } else {
                        z5 = true;
                    }
                    i5++;
                }
                iO = o(i6);
                for (int i7 = 0; i7 < iO2; i7++) {
                    Object[] objArr2 = this.f2960n;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (collection.contains(obj3)) {
                        this.f2960n[iO] = obj3;
                        iO = k(iO);
                    } else {
                        z5 = true;
                    }
                }
                z4 = z5;
            }
            if (z4) {
                p();
                this.f2961o = m(iO - this.f2959m);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i5, Object obj) {
        b.f2941m.a(i5, size());
        int iO = o(this.f2959m + i5);
        Object[] objArr = this.f2960n;
        Object obj2 = objArr[iO];
        objArr[iO] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        v3.n.e(objArr, "array");
        if (objArr.length < size()) {
            objArr = l.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iO = o(this.f2959m + size());
        int i5 = this.f2959m;
        if (i5 < iO) {
            n.k(this.f2960n, objArr2, 0, i5, iO, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f2960n;
            n.g(objArr3, objArr2, 0, this.f2959m, objArr3.length);
            Object[] objArr4 = this.f2960n;
            n.g(objArr4, objArr2, objArr4.length - this.f2959m, 0, iO);
        }
        return r.f(size(), objArr2);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, Object obj) {
        b.f2941m.b(i5, size());
        if (i5 == size()) {
            addLast(obj);
            return;
        }
        if (i5 == 0) {
            addFirst(obj);
            return;
        }
        p();
        j(size() + 1);
        int iO = o(this.f2959m + i5);
        if (i5 < ((size() + 1) >> 1)) {
            int i6 = i(iO);
            int i7 = i(this.f2959m);
            int i8 = this.f2959m;
            if (i6 >= i8) {
                Object[] objArr = this.f2960n;
                objArr[i7] = objArr[i8];
                n.g(objArr, objArr, i8, i8 + 1, i6 + 1);
            } else {
                Object[] objArr2 = this.f2960n;
                n.g(objArr2, objArr2, i8 - 1, i8, objArr2.length);
                Object[] objArr3 = this.f2960n;
                objArr3[objArr3.length - 1] = objArr3[0];
                n.g(objArr3, objArr3, 0, 1, i6 + 1);
            }
            this.f2960n[i6] = obj;
            this.f2959m = i7;
        } else {
            int iO2 = o(this.f2959m + size());
            if (iO < iO2) {
                Object[] objArr4 = this.f2960n;
                n.g(objArr4, objArr4, iO + 1, iO, iO2);
            } else {
                Object[] objArr5 = this.f2960n;
                n.g(objArr5, objArr5, 1, 0, iO2);
                Object[] objArr6 = this.f2960n;
                objArr6[0] = objArr6[objArr6.length - 1];
                n.g(objArr6, objArr6, iO + 1, iO, objArr6.length - 1);
            }
            this.f2960n[iO] = obj;
        }
        this.f2961o = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i5, Collection collection) {
        v3.n.e(collection, "elements");
        b.f2941m.b(i5, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i5 == size()) {
            return addAll(collection);
        }
        p();
        j(size() + collection.size());
        int iO = o(this.f2959m + size());
        int iO2 = o(this.f2959m + i5);
        int size = collection.size();
        if (i5 < ((size() + 1) >> 1)) {
            int i6 = this.f2959m;
            int length = i6 - size;
            if (iO2 < i6) {
                Object[] objArr = this.f2960n;
                n.g(objArr, objArr, length, i6, objArr.length);
                if (size >= iO2) {
                    Object[] objArr2 = this.f2960n;
                    n.g(objArr2, objArr2, objArr2.length - size, 0, iO2);
                } else {
                    Object[] objArr3 = this.f2960n;
                    n.g(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f2960n;
                    n.g(objArr4, objArr4, 0, size, iO2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f2960n;
                n.g(objArr5, objArr5, length, i6, iO2);
            } else {
                Object[] objArr6 = this.f2960n;
                length += objArr6.length;
                int i7 = iO2 - i6;
                int length2 = objArr6.length - length;
                if (length2 >= i7) {
                    n.g(objArr6, objArr6, length, i6, iO2);
                } else {
                    n.g(objArr6, objArr6, length, i6, i6 + length2);
                    Object[] objArr7 = this.f2960n;
                    n.g(objArr7, objArr7, 0, this.f2959m + length2, iO2);
                }
            }
            this.f2959m = length;
            d(m(iO2 - size), collection);
        } else {
            int i8 = iO2 + size;
            if (iO2 < iO) {
                int i9 = size + iO;
                Object[] objArr8 = this.f2960n;
                if (i9 <= objArr8.length) {
                    n.g(objArr8, objArr8, i8, iO2, iO);
                } else if (i8 >= objArr8.length) {
                    n.g(objArr8, objArr8, i8 - objArr8.length, iO2, iO);
                } else {
                    int length3 = iO - (i9 - objArr8.length);
                    n.g(objArr8, objArr8, 0, length3, iO);
                    Object[] objArr9 = this.f2960n;
                    n.g(objArr9, objArr9, i8, iO2, length3);
                }
            } else {
                Object[] objArr10 = this.f2960n;
                n.g(objArr10, objArr10, size, 0, iO);
                Object[] objArr11 = this.f2960n;
                if (i8 >= objArr11.length) {
                    n.g(objArr11, objArr11, i8 - objArr11.length, iO2, objArr11.length);
                } else {
                    n.g(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f2960n;
                    n.g(objArr12, objArr12, i8, iO2, objArr12.length - size);
                }
            }
            d(iO2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
