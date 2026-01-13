package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class o0 extends a1 implements Set, w3.e {

    /* renamed from: n, reason: collision with root package name */
    private final n0 f2606n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Iterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private int f2607m = -1;

        /* renamed from: n, reason: collision with root package name */
        private final Iterator f2608n;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: i.o0$a$a, reason: collision with other inner class name */
        static final class C0049a extends o3.k implements u3.p {

            /* renamed from: o, reason: collision with root package name */
            Object f2610o;

            /* renamed from: p, reason: collision with root package name */
            Object f2611p;

            /* renamed from: q, reason: collision with root package name */
            Object f2612q;

            /* renamed from: r, reason: collision with root package name */
            int f2613r;

            /* renamed from: s, reason: collision with root package name */
            int f2614s;

            /* renamed from: t, reason: collision with root package name */
            int f2615t;

            /* renamed from: u, reason: collision with root package name */
            int f2616u;

            /* renamed from: v, reason: collision with root package name */
            long f2617v;

            /* renamed from: w, reason: collision with root package name */
            int f2618w;

            /* renamed from: x, reason: collision with root package name */
            private /* synthetic */ Object f2619x;

            /* renamed from: y, reason: collision with root package name */
            final /* synthetic */ o0 f2620y;

            /* renamed from: z, reason: collision with root package name */
            final /* synthetic */ a f2621z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0049a(o0 o0Var, a aVar, m3.d dVar) {
                super(2, dVar);
                this.f2620y = o0Var;
                this.f2621z = aVar;
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                C0049a c0049a = new C0049a(this.f2620y, this.f2621z, dVar);
                c0049a.f2619x = obj;
                return c0049a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005d -> B:23:0x00b3). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:14:0x0073). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007c -> B:20:0x00a7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a4 -> B:20:0x00a7). Please report as a decompilation issue!!! */
            @Override // o3.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object r(java.lang.Object r22) {
                /*
                    Method dump skipped, instructions count: 187
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: i.o0.a.C0049a.r(java.lang.Object):java.lang.Object");
            }

            @Override // u3.p
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Object f(a4.f fVar, m3.d dVar) {
                return ((C0049a) o(fVar, dVar)).r(i3.x.f2830a);
            }
        }

        a() {
            this.f2608n = a4.g.a(new C0049a(o0.this, this, null));
        }

        public final void b(int i5) {
            this.f2607m = i5;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2608n.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f2608n.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f2607m != -1) {
                o0.this.f2606n.A(this.f2607m);
                this.f2607m = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(n0 n0Var) {
        super(n0Var);
        v3.n.e(n0Var, "parent");
        this.f2606n = n0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f2606n.h(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2606n.j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f2606n.m();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f2606n.y(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2606n.z(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2606n.C(collection);
    }
}
