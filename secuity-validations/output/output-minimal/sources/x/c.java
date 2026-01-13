package x;

import j3.k;
import j3.q;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c implements RandomAccess {

    /* renamed from: p, reason: collision with root package name */
    public static final int f5855p = 8;

    /* renamed from: m, reason: collision with root package name */
    public Object[] f5856m;

    /* renamed from: n, reason: collision with root package name */
    private List f5857n;

    /* renamed from: o, reason: collision with root package name */
    private int f5858o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a implements List, w3.c {

        /* renamed from: m, reason: collision with root package name */
        private final c f5859m;

        public a(c cVar) {
            this.f5859m = cVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.f5859m.b(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i5, Collection collection) {
            return this.f5859m.c(i5, collection);
        }

        public int b() {
            return this.f5859m.k();
        }

        public Object c(int i5) {
            d.a(this, i5);
            return this.f5859m.p(i5);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f5859m.h();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f5859m.i(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            return this.f5859m.j(collection);
        }

        @Override // java.util.List
        public Object get(int i5) {
            d.a(this, i5);
            return this.f5859m.f5856m[i5];
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f5859m.l(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f5859m.k() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0094c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f5859m.m(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0094c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i5) {
            return c(i5);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            return this.f5859m.o(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            return this.f5859m.s(collection);
        }

        @Override // java.util.List
        public Object set(int i5, Object obj) {
            d.a(this, i5);
            return this.f5859m.t(i5, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return b();
        }

        @Override // java.util.List
        public List subList(int i5, int i6) {
            d.b(this, i5, i6);
            return new b(this, i5, i6);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return v3.g.a(this);
        }

        @Override // java.util.List
        public void add(int i5, Object obj) {
            this.f5859m.a(i5, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            return this.f5859m.f(collection);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i5) {
            return new C0094c(this, i5);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f5859m.n(obj);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return v3.g.b(this, objArr);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b implements List, w3.c {

        /* renamed from: m, reason: collision with root package name */
        private final List f5860m;

        /* renamed from: n, reason: collision with root package name */
        private final int f5861n;

        /* renamed from: o, reason: collision with root package name */
        private int f5862o;

        public b(List list, int i5, int i6) {
            this.f5860m = list;
            this.f5861n = i5;
            this.f5862o = i6;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.f5860m;
            int i5 = this.f5862o;
            this.f5862o = i5 + 1;
            list.add(i5, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i5, Collection collection) {
            this.f5860m.addAll(i5 + this.f5861n, collection);
            int size = collection.size();
            this.f5862o += size;
            return size > 0;
        }

        public int b() {
            return this.f5862o - this.f5861n;
        }

        public Object c(int i5) {
            d.a(this, i5);
            this.f5862o--;
            return this.f5860m.remove(i5 + this.f5861n);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i5 = this.f5862o - 1;
            int i6 = this.f5861n;
            if (i6 <= i5) {
                while (true) {
                    this.f5860m.remove(i5);
                    if (i5 == i6) {
                        break;
                    } else {
                        i5--;
                    }
                }
            }
            this.f5862o = this.f5861n;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i5 = this.f5862o;
            for (int i6 = this.f5861n; i6 < i5; i6++) {
                if (n.a(this.f5860m.get(i6), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public Object get(int i5) {
            d.a(this, i5);
            return this.f5860m.get(i5 + this.f5861n);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i5 = this.f5862o;
            for (int i6 = this.f5861n; i6 < i5; i6++) {
                if (n.a(this.f5860m.get(i6), obj)) {
                    return i6 - this.f5861n;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f5862o == this.f5861n;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0094c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i5 = this.f5862o - 1;
            int i6 = this.f5861n;
            if (i6 > i5) {
                return -1;
            }
            while (!n.a(this.f5860m.get(i5), obj)) {
                if (i5 == i6) {
                    return -1;
                }
                i5--;
            }
            return i5 - this.f5861n;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0094c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i5) {
            return c(i5);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            int i5 = this.f5862o;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i5 != this.f5862o;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            int i5 = this.f5862o;
            int i6 = i5 - 1;
            int i7 = this.f5861n;
            if (i7 <= i6) {
                while (true) {
                    if (!collection.contains(this.f5860m.get(i6))) {
                        this.f5860m.remove(i6);
                        this.f5862o--;
                    }
                    if (i6 == i7) {
                        break;
                    }
                    i6--;
                }
            }
            return i5 != this.f5862o;
        }

        @Override // java.util.List
        public Object set(int i5, Object obj) {
            d.a(this, i5);
            return this.f5860m.set(i5 + this.f5861n, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return b();
        }

        @Override // java.util.List
        public List subList(int i5, int i6) {
            d.b(this, i5, i6);
            return new b(this, i5, i6);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return v3.g.a(this);
        }

        @Override // java.util.List
        public void add(int i5, Object obj) {
            this.f5860m.add(i5 + this.f5861n, obj);
            this.f5862o++;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i5) {
            return new C0094c(this, i5);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i5 = this.f5862o;
            for (int i6 = this.f5861n; i6 < i5; i6++) {
                if (n.a(this.f5860m.get(i6), obj)) {
                    this.f5860m.remove(i6);
                    this.f5862o--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return v3.g.b(this, objArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            this.f5860m.addAll(this.f5862o, collection);
            int size = collection.size();
            this.f5862o += size;
            return size > 0;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: x.c$c, reason: collision with other inner class name */
    private static final class C0094c implements ListIterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final List f5863m;

        /* renamed from: n, reason: collision with root package name */
        private int f5864n;

        public C0094c(List list, int i5) {
            this.f5863m = list;
            this.f5864n = i5;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f5863m.add(this.f5864n, obj);
            this.f5864n++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f5864n < this.f5863m.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f5864n > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.f5863m;
            int i5 = this.f5864n;
            this.f5864n = i5 + 1;
            return list.get(i5);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f5864n;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i5 = this.f5864n - 1;
            this.f5864n = i5;
            return this.f5863m.get(i5);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f5864n - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i5 = this.f5864n - 1;
            this.f5864n = i5;
            this.f5863m.remove(i5);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f5863m.set(this.f5864n, obj);
        }
    }

    public c(Object[] objArr, int i5) {
        this.f5856m = objArr;
        this.f5858o = i5;
    }

    public final void a(int i5, Object obj) {
        int i6 = this.f5858o + 1;
        if (this.f5856m.length < i6) {
            r(i6);
        }
        Object[] objArr = this.f5856m;
        int i7 = this.f5858o;
        if (i5 != i7) {
            System.arraycopy(objArr, i5, objArr, i5 + 1, i7 - i5);
        }
        objArr[i5] = obj;
        this.f5858o++;
    }

    public final boolean b(Object obj) {
        int i5 = this.f5858o + 1;
        if (this.f5856m.length < i5) {
            r(i5);
        }
        Object[] objArr = this.f5856m;
        int i6 = this.f5858o;
        objArr[i6] = obj;
        this.f5858o = i6 + 1;
        return true;
    }

    public final boolean c(int i5, Collection collection) {
        int i6 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i7 = this.f5858o + size;
        if (this.f5856m.length < i7) {
            r(i7);
        }
        Object[] objArr = this.f5856m;
        int i8 = this.f5858o;
        if (i5 != i8) {
            System.arraycopy(objArr, i5, objArr, i5 + size, i8 - i5);
        }
        for (Object obj : collection) {
            int i9 = i6 + 1;
            if (i6 < 0) {
                q.r();
            }
            objArr[i6 + i5] = obj;
            i6 = i9;
        }
        this.f5858o += size;
        return true;
    }

    public final boolean d(int i5, List list) {
        if (list.isEmpty()) {
            return false;
        }
        int size = list.size();
        int i6 = this.f5858o + size;
        if (this.f5856m.length < i6) {
            r(i6);
        }
        Object[] objArr = this.f5856m;
        int i7 = this.f5858o;
        if (i5 != i7) {
            System.arraycopy(objArr, i5, objArr, i5 + size, i7 - i5);
        }
        int size2 = list.size();
        for (int i8 = 0; i8 < size2; i8++) {
            objArr[i5 + i8] = list.get(i8);
        }
        this.f5858o += size;
        return true;
    }

    public final boolean e(int i5, c cVar) {
        int i6 = cVar.f5858o;
        if (i6 == 0) {
            return false;
        }
        int i7 = this.f5858o + i6;
        if (this.f5856m.length < i7) {
            r(i7);
        }
        Object[] objArr = this.f5856m;
        int i8 = this.f5858o;
        if (i5 != i8) {
            System.arraycopy(objArr, i5, objArr, i5 + i6, i8 - i5);
        }
        System.arraycopy(cVar.f5856m, 0, objArr, i5, i6);
        this.f5858o += i6;
        return true;
    }

    public final boolean f(Collection collection) {
        return c(this.f5858o, collection);
    }

    public final List g() {
        List list = this.f5857n;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.f5857n = aVar;
        return aVar;
    }

    public final void h() {
        Object[] objArr = this.f5856m;
        int i5 = this.f5858o;
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = null;
        }
        this.f5858o = 0;
    }

    public final boolean i(Object obj) {
        int iK = k() - 1;
        if (iK >= 0) {
            for (int i5 = 0; !n.a(this.f5856m[i5], obj); i5++) {
                if (i5 != iK) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!i(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int k() {
        return this.f5858o;
    }

    public final int l(Object obj) {
        Object[] objArr = this.f5856m;
        int i5 = this.f5858o;
        for (int i6 = 0; i6 < i5; i6++) {
            if (n.a(obj, objArr[i6])) {
                return i6;
            }
        }
        return -1;
    }

    public final int m(Object obj) {
        Object[] objArr = this.f5856m;
        for (int i5 = this.f5858o - 1; i5 >= 0; i5--) {
            if (n.a(obj, objArr[i5])) {
                return i5;
            }
        }
        return -1;
    }

    public final boolean n(Object obj) {
        int iL = l(obj);
        if (iL < 0) {
            return false;
        }
        p(iL);
        return true;
    }

    public final boolean o(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i5 = this.f5858o;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
        return i5 != this.f5858o;
    }

    public final Object p(int i5) {
        Object[] objArr = this.f5856m;
        Object obj = objArr[i5];
        if (i5 != k() - 1) {
            int i6 = i5 + 1;
            System.arraycopy(objArr, i6, objArr, i5, this.f5858o - i6);
        }
        int i7 = this.f5858o - 1;
        this.f5858o = i7;
        objArr[i7] = null;
        return obj;
    }

    public final void q(int i5, int i6) {
        if (i6 > i5) {
            int i7 = this.f5858o;
            if (i6 < i7) {
                Object[] objArr = this.f5856m;
                System.arraycopy(objArr, i6, objArr, i5, i7 - i6);
            }
            int i8 = this.f5858o - (i6 - i5);
            int iK = k() - 1;
            if (i8 <= iK) {
                int i9 = i8;
                while (true) {
                    this.f5856m[i9] = null;
                    if (i9 == iK) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f5858o = i8;
        }
    }

    public final void r(int i5) {
        Object[] objArr = this.f5856m;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i5, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f5856m = objArr2;
    }

    public final boolean s(Collection collection) {
        int i5 = this.f5858o;
        for (int iK = k() - 1; -1 < iK; iK--) {
            if (!collection.contains(this.f5856m[iK])) {
                p(iK);
            }
        }
        return i5 != this.f5858o;
    }

    public final Object t(int i5, Object obj) {
        Object[] objArr = this.f5856m;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public final void u(int i5) {
        this.f5858o = i5;
    }

    public final void v(Comparator comparator) {
        k.w(this.f5856m, comparator, 0, this.f5858o);
    }
}
