package a4;

import java.util.Iterator;
import java.util.NoSuchElementException;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c implements d {

    /* renamed from: a, reason: collision with root package name */
    private final u3.a f56a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.l f57b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Iterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private Object f58m;

        /* renamed from: n, reason: collision with root package name */
        private int f59n = -2;

        a() {
        }

        private final void b() {
            Object objI;
            if (this.f59n == -2) {
                objI = c.this.f56a.a();
            } else {
                u3.l lVar = c.this.f57b;
                Object obj = this.f58m;
                n.b(obj);
                objI = lVar.i(obj);
            }
            this.f58m = objI;
            this.f59n = objI == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f59n < 0) {
                b();
            }
            return this.f59n == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f59n < 0) {
                b();
            }
            if (this.f59n == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f58m;
            n.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f59n = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(u3.a aVar, u3.l lVar) {
        n.e(aVar, "getInitialValue");
        n.e(lVar, "getNextValue");
        this.f56a = aVar;
        this.f57b = lVar;
    }

    @Override // a4.d
    public Iterator iterator() {
        return new a();
    }
}
