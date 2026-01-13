package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class f implements Set, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final w0 f2544m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.k implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        Object f2545o;

        /* renamed from: p, reason: collision with root package name */
        Object f2546p;

        /* renamed from: q, reason: collision with root package name */
        int f2547q;

        /* renamed from: r, reason: collision with root package name */
        int f2548r;

        /* renamed from: s, reason: collision with root package name */
        int f2549s;

        /* renamed from: t, reason: collision with root package name */
        int f2550t;

        /* renamed from: u, reason: collision with root package name */
        long f2551u;

        /* renamed from: v, reason: collision with root package name */
        int f2552v;

        /* renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f2553w;

        a(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = f.this.new a(dVar);
            aVar.f2553w = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:20:0x00a8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a5 -> B:21:0x00aa). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b8 -> B:26:0x00b9). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r21) {
            /*
                Method dump skipped, instructions count: 194
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: i.f.a.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object f(a4.f fVar, m3.d dVar) {
            return ((a) o(fVar, dVar)).r(i3.x.f2830a);
        }
    }

    public f(w0 w0Var) {
        v3.n.e(w0Var, "parent");
        this.f2544m = w0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean c(Map.Entry entry) {
        v3.n.e(entry, "element");
        return v3.n.a(this.f2544m.e(entry.getKey()), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return c((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        v3.n.e(collection, "elements");
        Collection<Map.Entry> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : collection2) {
            if (!v3.n.a(this.f2544m.e(entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    public int d() {
        return this.f2544m.f2678e;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f2544m.h();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return a4.g.a(new a(null));
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        v3.n.e(objArr, "array");
        return v3.g.b(this, objArr);
    }
}
