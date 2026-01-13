package h;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b implements Iterable {

    /* renamed from: m, reason: collision with root package name */
    c f2372m;

    /* renamed from: n, reason: collision with root package name */
    private c f2373n;

    /* renamed from: o, reason: collision with root package name */
    private final WeakHashMap f2374o = new WeakHashMap();

    /* renamed from: p, reason: collision with root package name */
    private int f2375p = 0;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // h.b.e
        c b(c cVar) {
            return cVar.f2379p;
        }

        @Override // h.b.e
        c c(c cVar) {
            return cVar.f2378o;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: h.b$b, reason: collision with other inner class name */
    private static class C0045b extends e {
        C0045b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // h.b.e
        c b(c cVar) {
            return cVar.f2378o;
        }

        @Override // h.b.e
        c c(c cVar) {
            return cVar.f2379p;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class c implements Map.Entry {

        /* renamed from: m, reason: collision with root package name */
        final Object f2376m;

        /* renamed from: n, reason: collision with root package name */
        final Object f2377n;

        /* renamed from: o, reason: collision with root package name */
        c f2378o;

        /* renamed from: p, reason: collision with root package name */
        c f2379p;

        c(Object obj, Object obj2) {
            this.f2376m = obj;
            this.f2377n = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f2376m.equals(cVar.f2376m) && this.f2377n.equals(cVar.f2377n);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f2376m;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f2377n;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f2376m.hashCode() ^ this.f2377n.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f2376m + "=" + this.f2377n;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public class d extends f implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        private c f2380m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f2381n = true;

        d() {
        }

        @Override // h.b.f
        void a(c cVar) {
            c cVar2 = this.f2380m;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f2379p;
                this.f2380m = cVar3;
                this.f2381n = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f2381n) {
                this.f2381n = false;
                this.f2380m = b.this.f2372m;
            } else {
                c cVar = this.f2380m;
                this.f2380m = cVar != null ? cVar.f2378o : null;
            }
            return this.f2380m;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f2381n) {
                return b.this.f2372m != null;
            }
            c cVar = this.f2380m;
            return (cVar == null || cVar.f2378o == null) ? false : true;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static abstract class e extends f implements Iterator {

        /* renamed from: m, reason: collision with root package name */
        c f2383m;

        /* renamed from: n, reason: collision with root package name */
        c f2384n;

        e(c cVar, c cVar2) {
            this.f2383m = cVar2;
            this.f2384n = cVar;
        }

        private c e() {
            c cVar = this.f2384n;
            c cVar2 = this.f2383m;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // h.b.f
        public void a(c cVar) {
            if (this.f2383m == cVar && cVar == this.f2384n) {
                this.f2384n = null;
                this.f2383m = null;
            }
            c cVar2 = this.f2383m;
            if (cVar2 == cVar) {
                this.f2383m = b(cVar2);
            }
            if (this.f2384n == cVar) {
                this.f2384n = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f2384n;
            this.f2384n = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2384n != null;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class f {
        abstract void a(c cVar);
    }

    public Map.Entry a() {
        return this.f2372m;
    }

    protected abstract c b(Object obj);

    public d c() {
        d dVar = new d();
        this.f2374o.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry d() {
        return this.f2373n;
    }

    public Iterator descendingIterator() {
        C0045b c0045b = new C0045b(this.f2373n, this.f2372m);
        this.f2374o.put(c0045b, Boolean.FALSE);
        return c0045b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    c g(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f2375p++;
        c cVar2 = this.f2373n;
        if (cVar2 == null) {
            this.f2372m = cVar;
            this.f2373n = cVar;
            return cVar;
        }
        cVar2.f2378o = cVar;
        cVar.f2379p = cVar2;
        this.f2373n = cVar;
        return cVar;
    }

    public Object h(Object obj) {
        c cVarB = b(obj);
        if (cVarB == null) {
            return null;
        }
        this.f2375p--;
        if (!this.f2374o.isEmpty()) {
            Iterator it = this.f2374o.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(cVarB);
            }
        }
        c cVar = cVarB.f2379p;
        if (cVar != null) {
            cVar.f2378o = cVarB.f2378o;
        } else {
            this.f2372m = cVarB.f2378o;
        }
        c cVar2 = cVarB.f2378o;
        if (cVar2 != null) {
            cVar2.f2379p = cVar;
        } else {
            this.f2373n = cVar;
        }
        cVarB.f2378o = null;
        cVarB.f2379p = null;
        return cVarB.f2377n;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f2372m, this.f2373n);
        this.f2374o.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f2375p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
