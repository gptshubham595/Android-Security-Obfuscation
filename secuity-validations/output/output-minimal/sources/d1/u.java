package d1;

import i0.k;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u implements List, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private i.j0 f1834m = new i.j0(16);

    /* renamed from: n, reason: collision with root package name */
    private i.f0 f1835n = new i.f0(16);

    /* renamed from: o, reason: collision with root package name */
    private int f1836o = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class b implements List, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final int f1841m;

        /* renamed from: n, reason: collision with root package name */
        private final int f1842n;

        public b(int i5, int i6) {
            this.f1841m = i5;
            this.f1842n = i6;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i5, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i5, Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean b(k.c cVar) {
            return indexOf(cVar) != -1;
        }

        @Override // java.util.List
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public k.c get(int i5) {
            Object objC = u.this.f1834m.c(i5 + this.f1841m);
            v3.n.c(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k.c) objC;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof k.c) {
                return b((k.c) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((k.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public int d() {
            return this.f1842n - this.f1841m;
        }

        public int h(k.c cVar) {
            int i5 = this.f1841m;
            int i6 = this.f1842n;
            if (i5 > i6) {
                return -1;
            }
            while (!v3.n.a(u.this.f1834m.c(i5), cVar)) {
                if (i5 == i6) {
                    return -1;
                }
                i5++;
            }
            return i5 - this.f1841m;
        }

        public int i(k.c cVar) {
            int i5 = this.f1842n;
            int i6 = this.f1841m;
            if (i6 > i5) {
                return -1;
            }
            while (!v3.n.a(u.this.f1834m.c(i5), cVar)) {
                if (i5 == i6) {
                    return -1;
                }
                i5--;
            }
            return i5 - this.f1841m;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof k.c) {
                return h((k.c) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            u uVar = u.this;
            int i5 = this.f1841m;
            return uVar.new a(i5, i5, this.f1842n);
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof k.c) {
                return i((k.c) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            u uVar = u.this;
            int i5 = this.f1841m;
            return uVar.new a(i5, i5, this.f1842n);
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object remove(int i5) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeFirst() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeLast() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return d();
        }

        @Override // java.util.List
        public void sort(Comparator comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public List subList(int i5, int i6) {
            u uVar = u.this;
            int i7 = this.f1841m;
            return uVar.new b(i5 + i7, i7 + i6);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return v3.g.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public ListIterator listIterator(int i5) {
            u uVar = u.this;
            int i6 = this.f1841m;
            return uVar.new a(i5 + i6, i6, this.f1842n);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return v3.g.b(this, objArr);
        }
    }

    private final long l() {
        long jB = v.b(Float.POSITIVE_INFINITY, false, false, 4, null);
        int i5 = this.f1836o + 1;
        int iM = j3.q.m(this);
        if (i5 <= iM) {
            while (true) {
                long jB2 = q.b(this.f1835n.a(i5));
                if (q.a(jB2, jB) < 0) {
                    jB = jB2;
                }
                if ((q.c(jB) < 0.0f && q.e(jB)) || i5 == iM) {
                    break;
                }
                i5++;
            }
        }
        return jB;
    }

    private final void t(int i5) {
        this.f1834m.r(i5);
        this.f1835n.h(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(int i5, int i6) {
        if (i5 >= i6) {
            return;
        }
        this.f1834m.s(i5, i6);
        this.f1835n.i(i5, i6);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b() {
        this.f1836o = size() - 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f1836o = -1;
        this.f1834m.n();
        this.f1835n.f();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof k.c) {
            return k((k.c) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((k.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof k.c) {
            return q((k.c) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f1834m.f();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    public boolean k(k.c cVar) {
        return indexOf(cVar) != -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof k.c) {
            return s((k.c) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public k.c get(int i5) {
        Object objC = this.f1834m.c(i5);
        v3.n.c(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (k.c) objC;
    }

    public int n() {
        return this.f1834m.d();
    }

    public final boolean o() {
        long jL = l();
        return q.c(jL) < 0.0f && q.e(jL) && !q.d(jL);
    }

    public final void p(k.c cVar, boolean z4, u3.a aVar) {
        if (this.f1836o == j3.q.m(this)) {
            int i5 = this.f1836o;
            u(this.f1836o + 1, size());
            this.f1836o++;
            this.f1834m.k(cVar);
            this.f1835n.d(v.a(0.0f, z4, true));
            aVar.a();
            this.f1836o = i5;
            return;
        }
        long jL = l();
        int i6 = this.f1836o;
        if (!q.d(jL)) {
            if (q.c(jL) > 0.0f) {
                int i7 = this.f1836o;
                u(this.f1836o + 1, size());
                this.f1836o++;
                this.f1834m.k(cVar);
                this.f1835n.d(v.a(0.0f, z4, true));
                aVar.a();
                this.f1836o = i7;
                return;
            }
            return;
        }
        this.f1836o = j3.q.m(this);
        int i8 = this.f1836o;
        u(this.f1836o + 1, size());
        this.f1836o++;
        this.f1834m.k(cVar);
        this.f1835n.d(v.a(0.0f, z4, true));
        aVar.a();
        this.f1836o = i8;
        if (q.c(l()) < 0.0f) {
            u(i6 + 1, this.f1836o + 1);
        }
        this.f1836o = i6;
    }

    public int q(k.c cVar) {
        int iM = j3.q.m(this);
        if (iM < 0) {
            return -1;
        }
        int i5 = 0;
        while (!v3.n.a(this.f1834m.c(i5), cVar)) {
            if (i5 == iM) {
                return -1;
            }
            i5++;
        }
        return i5;
    }

    public final boolean r(float f5, boolean z4) {
        if (this.f1836o == j3.q.m(this)) {
            return true;
        }
        return q.a(l(), v.b(f5, z4, false, 4, null)) > 0;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int s(k.c cVar) {
        for (int iM = j3.q.m(this); -1 < iM; iM--) {
            if (v3.n.a(this.f1834m.c(iM), cVar)) {
                return iM;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return n();
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i5, int i6) {
        return new b(i5, i6);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    public final void v(k.c cVar, float f5, boolean z4, u3.a aVar) {
        if (this.f1836o == j3.q.m(this)) {
            int i5 = this.f1836o;
            u(this.f1836o + 1, size());
            this.f1836o++;
            this.f1834m.k(cVar);
            this.f1835n.d(v.a(f5, z4, false));
            aVar.a();
            this.f1836o = i5;
            if (this.f1836o + 1 == j3.q.m(this) || q.d(l())) {
                t(this.f1836o + 1);
                return;
            }
            return;
        }
        long jL = l();
        int i6 = this.f1836o;
        this.f1836o = j3.q.m(this);
        int i7 = this.f1836o;
        u(this.f1836o + 1, size());
        this.f1836o++;
        this.f1834m.k(cVar);
        this.f1835n.d(v.a(f5, z4, false));
        aVar.a();
        this.f1836o = i7;
        long jL2 = l();
        if (this.f1836o + 1 >= j3.q.m(this) || q.a(jL, jL2) <= 0) {
            u(this.f1836o + 1, size());
        } else {
            u(i6 + 1, q.d(jL2) ? this.f1836o + 2 : this.f1836o + 1);
        }
        this.f1836o = i6;
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i5) {
        return new a(this, i5, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return v3.g.b(this, objArr);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements ListIterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private int f1837m;

        /* renamed from: n, reason: collision with root package name */
        private final int f1838n;

        /* renamed from: o, reason: collision with root package name */
        private final int f1839o;

        public a(int i5, int i6, int i7) {
            this.f1837m = i5;
            this.f1838n = i6;
            this.f1839o = i7;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public k.c next() {
            i.j0 j0Var = u.this.f1834m;
            int i5 = this.f1837m;
            this.f1837m = i5 + 1;
            Object objC = j0Var.c(i5);
            v3.n.c(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k.c) objC;
        }

        @Override // java.util.ListIterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public k.c previous() {
            i.j0 j0Var = u.this.f1834m;
            int i5 = this.f1837m - 1;
            this.f1837m = i5;
            Object objC = j0Var.c(i5);
            v3.n.c(objC, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k.c) objC;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f1837m < this.f1839o;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f1837m > this.f1838n;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f1837m - this.f1838n;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.f1837m - this.f1838n) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(u uVar, int i5, int i6, int i7, int i8, v3.h hVar) {
            this((i8 & 1) != 0 ? 0 : i5, (i8 & 2) != 0 ? 0 : i6, (i8 & 4) != 0 ? uVar.size() : i7);
        }
    }
}
