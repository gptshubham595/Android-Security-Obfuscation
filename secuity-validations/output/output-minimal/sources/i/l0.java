package i;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class l0 extends v0 implements Set, w3.e {

    /* renamed from: n, reason: collision with root package name */
    private final k0 f2582n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Iterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private int f2583m = -1;

        /* renamed from: n, reason: collision with root package name */
        private final Iterator f2584n;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: i.l0$a$a, reason: collision with other inner class name */
        static final class C0048a extends o3.k implements u3.p {

            /* renamed from: o, reason: collision with root package name */
            Object f2586o;

            /* renamed from: p, reason: collision with root package name */
            Object f2587p;

            /* renamed from: q, reason: collision with root package name */
            Object f2588q;

            /* renamed from: r, reason: collision with root package name */
            int f2589r;

            /* renamed from: s, reason: collision with root package name */
            int f2590s;

            /* renamed from: t, reason: collision with root package name */
            private /* synthetic */ Object f2591t;

            /* renamed from: u, reason: collision with root package name */
            final /* synthetic */ l0 f2592u;

            /* renamed from: v, reason: collision with root package name */
            final /* synthetic */ a f2593v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0048a(l0 l0Var, a aVar, m3.d dVar) {
                super(2, dVar);
                this.f2592u = l0Var;
                this.f2593v = aVar;
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                C0048a c0048a = new C0048a(this.f2592u, this.f2593v, dVar);
                c0048a.f2591t = obj;
                return c0048a;
            }

            @Override // o3.a
            public final Object r(Object obj) {
                l0 l0Var;
                int i5;
                a aVar;
                long[] jArr;
                a4.f fVar;
                Object objE = n3.b.e();
                int i6 = this.f2590s;
                if (i6 == 0) {
                    i3.q.b(obj);
                    a4.f fVar2 = (a4.f) this.f2591t;
                    k0 k0Var = this.f2592u.f2582n;
                    a aVar2 = this.f2593v;
                    l0Var = this.f2592u;
                    long[] jArr2 = k0Var.f2659c;
                    i5 = k0Var.f2661e;
                    aVar = aVar2;
                    jArr = jArr2;
                    fVar = fVar2;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = this.f2589r;
                    jArr = (long[]) this.f2588q;
                    l0Var = (l0) this.f2587p;
                    aVar = (a) this.f2586o;
                    fVar = (a4.f) this.f2591t;
                    i3.q.b(obj);
                }
                while (i5 != Integer.MAX_VALUE) {
                    int i7 = (int) ((jArr[i5] >> 31) & 2147483647L);
                    aVar.b(i5);
                    Object obj2 = l0Var.f2582n.f2658b[i5];
                    this.f2591t = fVar;
                    this.f2586o = aVar;
                    this.f2587p = l0Var;
                    this.f2588q = jArr;
                    this.f2589r = i7;
                    this.f2590s = 1;
                    if (fVar.b(obj2, this) == objE) {
                        return objE;
                    }
                    i5 = i7;
                }
                return i3.x.f2830a;
            }

            @Override // u3.p
            /* renamed from: t, reason: merged with bridge method [inline-methods] */
            public final Object f(a4.f fVar, m3.d dVar) {
                return ((C0048a) o(fVar, dVar)).r(i3.x.f2830a);
            }
        }

        a() {
            this.f2584n = a4.g.a(new C0048a(l0.this, this, null));
        }

        public final void b(int i5) {
            this.f2583m = i5;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2584n.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f2584n.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f2583m != -1) {
                l0.this.f2582n.z(this.f2583m);
                this.f2583m = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(k0 k0Var) {
        super(k0Var);
        v3.n.e(k0Var, "parent");
        this.f2582n = k0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f2582n.g(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2582n.h(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f2582n.k();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f2582n.x(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2582n.y(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        v3.n.e(collection, "elements");
        return this.f2582n.B(collection);
    }
}
