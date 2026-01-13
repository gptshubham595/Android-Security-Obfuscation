package f0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import v.o2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n0 implements List, w3.c {

    /* renamed from: m, reason: collision with root package name */
    private final a0 f2079m;

    /* renamed from: n, reason: collision with root package name */
    private final int f2080n;

    /* renamed from: o, reason: collision with root package name */
    private int f2081o;

    /* renamed from: p, reason: collision with root package name */
    private int f2082p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements ListIterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ v3.y f2083m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ n0 f2084n;

        a(v3.y yVar, n0 n0Var) {
            this.f2083m = yVar;
            this.f2084n = n0Var;
        }

        @Override // java.util.ListIterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void add(Object obj) {
            b0.j();
            throw new i3.f();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            b0.j();
            throw new i3.f();
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void set(Object obj) {
            b0.j();
            throw new i3.f();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f2083m.f5626m < this.f2084n.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f2083m.f5626m >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            int i5 = this.f2083m.f5626m + 1;
            b0.m(i5, this.f2084n.size());
            this.f2083m.f5626m = i5;
            return this.f2084n.get(i5);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f2083m.f5626m + 1;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i5 = this.f2083m.f5626m;
            b0.m(i5, this.f2084n.size());
            this.f2083m.f5626m = i5 - 1;
            return this.f2084n.get(i5);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f2083m.f5626m;
        }
    }

    public n0(a0 a0Var, int i5, int i6) {
        this.f2079m = a0Var;
        this.f2080n = i5;
        this.f2081o = b0.h(a0Var);
        this.f2082p = i6 - i5;
    }

    private final void d() {
        if (b0.h(this.f2079m) != this.f2081o) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        d();
        this.f2079m.add(this.f2080n + size(), obj);
        this.f2082p = size() + 1;
        this.f2081o = b0.h(this.f2079m);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i5, Collection collection) {
        d();
        boolean zAddAll = this.f2079m.addAll(i5 + this.f2080n, collection);
        if (zAddAll) {
            this.f2082p = size() + collection.size();
            this.f2081o = b0.h(this.f2079m);
        }
        return zAddAll;
    }

    public int b() {
        return this.f2082p;
    }

    public Object c(int i5) {
        d();
        Object objRemove = this.f2079m.remove(this.f2080n + i5);
        this.f2082p = size() - 1;
        this.f2081o = b0.h(this.f2079m);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            d();
            a0 a0Var = this.f2079m;
            int i5 = this.f2080n;
            a0Var.l(i5, size() + i5);
            this.f2082p = 0;
            this.f2081o = b0.h(this.f2079m);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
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

    @Override // java.util.List
    public Object get(int i5) {
        d();
        b0.m(i5, size());
        return this.f2079m.get(this.f2080n + i5);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        d();
        int i5 = this.f2080n;
        Iterator it = y3.g.o(i5, size() + i5).iterator();
        while (it.hasNext()) {
            int iNextInt = ((j3.f0) it).nextInt();
            if (v3.n.a(obj, this.f2079m.get(iNextInt))) {
                return iNextInt - this.f2080n;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        d();
        int size = this.f2080n + size();
        do {
            size--;
            if (size < this.f2080n) {
                return -1;
            }
        } while (!v3.n.a(obj, this.f2079m.get(size)));
        return size - this.f2080n;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i5) {
        return c(i5);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z4 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z4) {
                    z4 = true;
                }
            }
            return z4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        d();
        a0 a0Var = this.f2079m;
        int i5 = this.f2080n;
        int iN = a0Var.n(collection, i5, size() + i5);
        if (iN > 0) {
            this.f2081o = b0.h(this.f2079m);
            this.f2082p = size() - iN;
        }
        return iN > 0;
    }

    @Override // java.util.List
    public Object set(int i5, Object obj) {
        b0.m(i5, size());
        d();
        Object obj2 = this.f2079m.set(i5 + this.f2080n, obj);
        this.f2081o = b0.h(this.f2079m);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.List
    public List subList(int i5, int i6) {
        if (!(i5 >= 0 && i5 <= i6 && i6 <= size())) {
            o2.a("fromIndex or toIndex are out of bounds");
        }
        d();
        a0 a0Var = this.f2079m;
        int i7 = this.f2080n;
        return new n0(a0Var, i5 + i7, i6 + i7);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i5) {
        d();
        v3.y yVar = new v3.y();
        yVar.f5626m = i5 - 1;
        return new a(yVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return v3.g.b(this, objArr);
    }

    @Override // java.util.List
    public void add(int i5, Object obj) {
        d();
        this.f2079m.add(this.f2080n + i5, obj);
        this.f2082p = size() + 1;
        this.f2081o = b0.h(this.f2079m);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
