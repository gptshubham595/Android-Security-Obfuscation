package a4;

import java.util.Iterator;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m implements d {

    /* renamed from: a, reason: collision with root package name */
    private final d f68a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.l f69b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Iterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private final Iterator f70m;

        a() {
            this.f70m = m.this.f68a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f70m.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return m.this.f69b.i(this.f70m.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(d dVar, u3.l lVar) {
        n.e(dVar, "sequence");
        n.e(lVar, "transformer");
        this.f68a = dVar;
        this.f69b = lVar;
    }

    @Override // a4.d
    public Iterator iterator() {
        return new a();
    }
}
