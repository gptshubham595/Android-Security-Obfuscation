package k3;

import j3.k;
import j3.q;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends j3.e implements List, RandomAccess, Serializable, w3.c {

    /* renamed from: p, reason: collision with root package name */
    private static final C0061b f3317p = new C0061b(null);

    /* renamed from: q, reason: collision with root package name */
    private static final b f3318q;

    /* renamed from: m, reason: collision with root package name */
    private Object[] f3319m;

    /* renamed from: n, reason: collision with root package name */
    private int f3320n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3321o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends j3.e implements List, RandomAccess, Serializable, w3.c {

        /* renamed from: m, reason: collision with root package name */
        private Object[] f3322m;

        /* renamed from: n, reason: collision with root package name */
        private final int f3323n;

        /* renamed from: o, reason: collision with root package name */
        private int f3324o;

        /* renamed from: p, reason: collision with root package name */
        private final a f3325p;

        /* renamed from: q, reason: collision with root package name */
        private final b f3326q;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: k3.b$a$a, reason: collision with other inner class name */
        private static final class C0060a implements ListIterator, w3.a {

            /* renamed from: m, reason: collision with root package name */
            private final a f3327m;

            /* renamed from: n, reason: collision with root package name */
            private int f3328n;

            /* renamed from: o, reason: collision with root package name */
            private int f3329o;

            /* renamed from: p, reason: collision with root package name */
            private int f3330p;

            public C0060a(a aVar, int i5) {
                n.e(aVar, "list");
                this.f3327m = aVar;
                this.f3328n = i5;
                this.f3329o = -1;
                this.f3330p = ((AbstractList) aVar).modCount;
            }

            private final void b() {
                if (((AbstractList) this.f3327m.f3326q).modCount != this.f3330p) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                b();
                a aVar = this.f3327m;
                int i5 = this.f3328n;
                this.f3328n = i5 + 1;
                aVar.add(i5, obj);
                this.f3329o = -1;
                this.f3330p = ((AbstractList) this.f3327m).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f3328n < this.f3327m.f3324o;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f3328n > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                b();
                if (this.f3328n >= this.f3327m.f3324o) {
                    throw new NoSuchElementException();
                }
                int i5 = this.f3328n;
                this.f3328n = i5 + 1;
                this.f3329o = i5;
                return this.f3327m.f3322m[this.f3327m.f3323n + this.f3329o];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f3328n;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                b();
                int i5 = this.f3328n;
                if (i5 <= 0) {
                    throw new NoSuchElementException();
                }
                int i6 = i5 - 1;
                this.f3328n = i6;
                this.f3329o = i6;
                return this.f3327m.f3322m[this.f3327m.f3323n + this.f3329o];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f3328n - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                b();
                int i5 = this.f3329o;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f3327m.remove(i5);
                this.f3328n = this.f3329o;
                this.f3329o = -1;
                this.f3330p = ((AbstractList) this.f3327m).modCount;
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                b();
                int i5 = this.f3329o;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f3327m.set(i5, obj);
            }
        }

        public a(Object[] objArr, int i5, int i6, a aVar, b bVar) {
            n.e(objArr, "backing");
            n.e(bVar, "root");
            this.f3322m = objArr;
            this.f3323n = i5;
            this.f3324o = i6;
            this.f3325p = aVar;
            this.f3326q = bVar;
            ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
        }

        private final void l(int i5, Collection collection, int i6) {
            r();
            a aVar = this.f3325p;
            if (aVar != null) {
                aVar.l(i5, collection, i6);
            } else {
                this.f3326q.p(i5, collection, i6);
            }
            this.f3322m = this.f3326q.f3319m;
            this.f3324o += i6;
        }

        private final void m(int i5, Object obj) {
            r();
            a aVar = this.f3325p;
            if (aVar != null) {
                aVar.m(i5, obj);
            } else {
                this.f3326q.q(i5, obj);
            }
            this.f3322m = this.f3326q.f3319m;
            this.f3324o++;
        }

        private final void n() {
            if (((AbstractList) this.f3326q).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void o() {
            if (q()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean p(List list) {
            return k3.c.h(this.f3322m, this.f3323n, this.f3324o, list);
        }

        private final boolean q() {
            return this.f3326q.f3321o;
        }

        private final void r() {
            ((AbstractList) this).modCount++;
        }

        private final Object s(int i5) {
            r();
            a aVar = this.f3325p;
            this.f3324o--;
            return aVar != null ? aVar.s(i5) : this.f3326q.y(i5);
        }

        private final void t(int i5, int i6) {
            if (i6 > 0) {
                r();
            }
            a aVar = this.f3325p;
            if (aVar != null) {
                aVar.t(i5, i6);
            } else {
                this.f3326q.z(i5, i6);
            }
            this.f3324o -= i6;
        }

        private final int u(int i5, int i6, Collection collection, boolean z4) {
            a aVar = this.f3325p;
            int iU = aVar != null ? aVar.u(i5, i6, collection, z4) : this.f3326q.A(i5, i6, collection, z4);
            if (iU > 0) {
                r();
            }
            this.f3324o -= iU;
            return iU;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            o();
            n();
            m(this.f3323n + this.f3324o, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            n.e(collection, "elements");
            o();
            n();
            int size = collection.size();
            l(this.f3323n + this.f3324o, collection, size);
            return size > 0;
        }

        @Override // j3.e
        public int b() {
            n();
            return this.f3324o;
        }

        @Override // j3.e
        public Object c(int i5) {
            o();
            n();
            j3.b.f2941m.a(i5, this.f3324o);
            return s(this.f3323n + i5);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            o();
            n();
            t(this.f3323n, this.f3324o);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            n();
            if (obj != this) {
                return (obj instanceof List) && p((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i5) {
            n();
            j3.b.f2941m.a(i5, this.f3324o);
            return this.f3322m[this.f3323n + i5];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            n();
            return k3.c.i(this.f3322m, this.f3323n, this.f3324o);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            n();
            for (int i5 = 0; i5 < this.f3324o; i5++) {
                if (n.a(this.f3322m[this.f3323n + i5], obj)) {
                    return i5;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            n();
            return this.f3324o == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            n();
            for (int i5 = this.f3324o - 1; i5 >= 0; i5--) {
                if (n.a(this.f3322m[this.f3323n + i5], obj)) {
                    return i5;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            o();
            n();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                remove(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            n.e(collection, "elements");
            o();
            n();
            return u(this.f3323n, this.f3324o, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            n.e(collection, "elements");
            o();
            n();
            return u(this.f3323n, this.f3324o, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i5, Object obj) {
            o();
            n();
            j3.b.f2941m.a(i5, this.f3324o);
            Object[] objArr = this.f3322m;
            int i6 = this.f3323n;
            Object obj2 = objArr[i6 + i5];
            objArr[i6 + i5] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i5, int i6) {
            j3.b.f2941m.c(i5, i6, this.f3324o);
            return new a(this.f3322m, this.f3323n + i5, i6 - i5, this, this.f3326q);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            n.e(objArr, "array");
            n();
            int length = objArr.length;
            int i5 = this.f3324o;
            if (length >= i5) {
                Object[] objArr2 = this.f3322m;
                int i6 = this.f3323n;
                k.g(objArr2, objArr, 0, i6, i5 + i6);
                return q.f(this.f3324o, objArr);
            }
            Object[] objArr3 = this.f3322m;
            int i7 = this.f3323n;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr3, i7, i5 + i7, objArr.getClass());
            n.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            n();
            return k3.c.j(this.f3322m, this.f3323n, this.f3324o, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i5) {
            n();
            j3.b.f2941m.b(i5, this.f3324o);
            return new C0060a(this, i5);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i5, Object obj) {
            o();
            n();
            j3.b.f2941m.b(i5, this.f3324o);
            m(this.f3323n + i5, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i5, Collection collection) {
            n.e(collection, "elements");
            o();
            n();
            j3.b.f2941m.b(i5, this.f3324o);
            int size = collection.size();
            l(this.f3323n + i5, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            n();
            Object[] objArr = this.f3322m;
            int i5 = this.f3323n;
            return k.l(objArr, i5, this.f3324o + i5);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: k3.b$b, reason: collision with other inner class name */
    private static final class C0061b {
        public /* synthetic */ C0061b(h hVar) {
            this();
        }

        private C0061b() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class c implements ListIterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final b f3331m;

        /* renamed from: n, reason: collision with root package name */
        private int f3332n;

        /* renamed from: o, reason: collision with root package name */
        private int f3333o;

        /* renamed from: p, reason: collision with root package name */
        private int f3334p;

        public c(b bVar, int i5) {
            n.e(bVar, "list");
            this.f3331m = bVar;
            this.f3332n = i5;
            this.f3333o = -1;
            this.f3334p = ((AbstractList) bVar).modCount;
        }

        private final void b() {
            if (((AbstractList) this.f3331m).modCount != this.f3334p) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            b();
            b bVar = this.f3331m;
            int i5 = this.f3332n;
            this.f3332n = i5 + 1;
            bVar.add(i5, obj);
            this.f3333o = -1;
            this.f3334p = ((AbstractList) this.f3331m).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f3332n < this.f3331m.f3320n;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f3332n > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            b();
            if (this.f3332n >= this.f3331m.f3320n) {
                throw new NoSuchElementException();
            }
            int i5 = this.f3332n;
            this.f3332n = i5 + 1;
            this.f3333o = i5;
            return this.f3331m.f3319m[this.f3333o];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f3332n;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            b();
            int i5 = this.f3332n;
            if (i5 <= 0) {
                throw new NoSuchElementException();
            }
            int i6 = i5 - 1;
            this.f3332n = i6;
            this.f3333o = i6;
            return this.f3331m.f3319m[this.f3333o];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f3332n - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            int i5 = this.f3333o;
            if (i5 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f3331m.remove(i5);
            this.f3332n = this.f3333o;
            this.f3333o = -1;
            this.f3334p = ((AbstractList) this.f3331m).modCount;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            b();
            int i5 = this.f3333o;
            if (i5 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f3331m.set(i5, obj);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f3321o = true;
        f3318q = bVar;
    }

    public b(int i5) {
        this.f3319m = k3.c.d(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(int i5, int i6, Collection collection, boolean z4) {
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i5 + i7;
            if (collection.contains(this.f3319m[i9]) == z4) {
                Object[] objArr = this.f3319m;
                i7++;
                objArr[i8 + i5] = objArr[i9];
                i8++;
            } else {
                i7++;
            }
        }
        int i10 = i6 - i8;
        Object[] objArr2 = this.f3319m;
        k.g(objArr2, objArr2, i5 + i8, i6 + i5, this.f3320n);
        Object[] objArr3 = this.f3319m;
        int i11 = this.f3320n;
        k3.c.g(objArr3, i11 - i10, i11);
        if (i10 > 0) {
            x();
        }
        this.f3320n -= i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(int i5, Collection collection, int i6) {
        x();
        w(i5, i6);
        Iterator it = collection.iterator();
        for (int i7 = 0; i7 < i6; i7++) {
            this.f3319m[i5 + i7] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(int i5, Object obj) {
        x();
        w(i5, 1);
        this.f3319m[i5] = obj;
    }

    private final void s() {
        if (this.f3321o) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean t(List list) {
        return k3.c.h(this.f3319m, 0, this.f3320n, list);
    }

    private final void u(int i5) {
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f3319m;
        if (i5 > objArr.length) {
            this.f3319m = k3.c.e(this.f3319m, j3.b.f2941m.d(objArr.length, i5));
        }
    }

    private final void v(int i5) {
        u(this.f3320n + i5);
    }

    private final void w(int i5, int i6) {
        v(i6);
        Object[] objArr = this.f3319m;
        k.g(objArr, objArr, i5 + i6, i5, this.f3320n);
        this.f3320n += i6;
    }

    private final void x() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object y(int i5) {
        x();
        Object[] objArr = this.f3319m;
        Object obj = objArr[i5];
        k.g(objArr, objArr, i5, i5 + 1, this.f3320n);
        k3.c.f(this.f3319m, this.f3320n - 1);
        this.f3320n--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(int i5, int i6) {
        if (i6 > 0) {
            x();
        }
        Object[] objArr = this.f3319m;
        k.g(objArr, objArr, i5, i5 + i6, this.f3320n);
        Object[] objArr2 = this.f3319m;
        int i7 = this.f3320n;
        k3.c.g(objArr2, i7 - i6, i7);
        this.f3320n -= i6;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        s();
        q(this.f3320n, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        n.e(collection, "elements");
        s();
        int size = collection.size();
        p(this.f3320n, collection, size);
        return size > 0;
    }

    @Override // j3.e
    public int b() {
        return this.f3320n;
    }

    @Override // j3.e
    public Object c(int i5) {
        s();
        j3.b.f2941m.a(i5, this.f3320n);
        return y(i5);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        s();
        z(0, this.f3320n);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && t((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i5) {
        j3.b.f2941m.a(i5, this.f3320n);
        return this.f3319m[i5];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return k3.c.i(this.f3319m, 0, this.f3320n);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i5 = 0; i5 < this.f3320n; i5++) {
            if (n.a(this.f3319m[i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f3320n == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i5 = this.f3320n - 1; i5 >= 0; i5--) {
            if (n.a(this.f3319m[i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    public final List r() {
        s();
        this.f3321o = true;
        return this.f3320n > 0 ? this : f3318q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        s();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            remove(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        n.e(collection, "elements");
        s();
        return A(0, this.f3320n, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        n.e(collection, "elements");
        s();
        return A(0, this.f3320n, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i5, Object obj) {
        s();
        j3.b.f2941m.a(i5, this.f3320n);
        Object[] objArr = this.f3319m;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i5, int i6) {
        j3.b.f2941m.c(i5, i6, this.f3320n);
        return new a(this.f3319m, i5, i6 - i5, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        n.e(objArr, "array");
        int length = objArr.length;
        int i5 = this.f3320n;
        if (length >= i5) {
            k.g(this.f3319m, objArr, 0, 0, i5);
            return q.f(this.f3320n, objArr);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f3319m, 0, i5, objArr.getClass());
        n.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return k3.c.j(this.f3319m, 0, this.f3320n, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i5) {
        j3.b.f2941m.b(i5, this.f3320n);
        return new c(this, i5);
    }

    public /* synthetic */ b(int i5, int i6, h hVar) {
        this((i6 & 1) != 0 ? 10 : i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i5, Object obj) {
        s();
        j3.b.f2941m.b(i5, this.f3320n);
        q(i5, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i5, Collection collection) {
        n.e(collection, "elements");
        s();
        j3.b.f2941m.b(i5, this.f3320n);
        int size = collection.size();
        p(i5, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return k.l(this.f3319m, 0, this.f3320n);
    }
}
