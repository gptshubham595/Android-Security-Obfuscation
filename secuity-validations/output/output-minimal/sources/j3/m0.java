package j3;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class m0 extends b {

    /* renamed from: n, reason: collision with root package name */
    private final List f2962n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements ListIterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final ListIterator f2963m;

        a(int i5) {
            this.f2963m = m0.this.f2962n.listIterator(y.C(m0.this, i5));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f2963m.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f2963m.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f2963m.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return y.B(m0.this, this.f2963m.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f2963m.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return y.B(m0.this, this.f2963m.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m0(List list) {
        v3.n.e(list, "delegate");
        this.f2962n = list;
    }

    @Override // j3.a
    public int b() {
        return this.f2962n.size();
    }

    @Override // j3.b, java.util.List
    public Object get(int i5) {
        return this.f2962n.get(y.A(this, i5));
    }

    @Override // j3.b, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // j3.b, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // j3.b, java.util.List
    public ListIterator listIterator(int i5) {
        return new a(i5);
    }
}
