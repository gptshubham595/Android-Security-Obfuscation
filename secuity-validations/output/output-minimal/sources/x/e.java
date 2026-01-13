package x;

import i.y0;
import i3.x;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import o3.k;
import u3.p;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements Set, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final y0 f5865m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends k implements p {

        /* renamed from: o, reason: collision with root package name */
        Object f5866o;

        /* renamed from: p, reason: collision with root package name */
        Object f5867p;

        /* renamed from: q, reason: collision with root package name */
        int f5868q;

        /* renamed from: r, reason: collision with root package name */
        int f5869r;

        /* renamed from: s, reason: collision with root package name */
        int f5870s;

        /* renamed from: t, reason: collision with root package name */
        int f5871t;

        /* renamed from: u, reason: collision with root package name */
        long f5872u;

        /* renamed from: v, reason: collision with root package name */
        int f5873v;

        /* renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f5874w;

        a(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = e.this.new a(dVar);
            aVar.f5874w = obj;
            return aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0058 -> B:23:0x009d). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:14:0x006b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0074 -> B:20:0x0094). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0091 -> B:20:0x0094). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                java.lang.Object r1 = n3.b.e()
                int r2 = r0.f5873v
                r3 = 0
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L33
                if (r2 != r5) goto L2b
                int r2 = r0.f5871t
                int r6 = r0.f5870s
                long r7 = r0.f5872u
                int r9 = r0.f5869r
                int r10 = r0.f5868q
                java.lang.Object r11 = r0.f5867p
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.f5866o
                java.lang.Object[] r12 = (java.lang.Object[]) r12
                java.lang.Object r13 = r0.f5874w
                a4.f r13 = (a4.f) r13
                i3.q.b(r21)
                goto L94
            L2b:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L33:
                i3.q.b(r21)
                java.lang.Object r2 = r0.f5874w
                a4.f r2 = (a4.f) r2
                x.e r6 = x.e.this
                i.y0 r6 = r6.b()
                java.lang.Object[] r7 = r6.f2693b
                long[] r6 = r6.f2692a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto La2
                r9 = r3
            L4a:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto L9d
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = r3
                r18 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r18
            L6b:
                if (r2 >= r6) goto L97
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L94
                int r14 = r9 << 3
                int r14 = r14 + r2
                r14 = r12[r14]
                r0.f5874w = r13
                r0.f5866o = r12
                r0.f5867p = r11
                r0.f5868q = r10
                r0.f5869r = r9
                r0.f5872u = r7
                r0.f5870s = r6
                r0.f5871t = r2
                r0.f5873v = r5
                java.lang.Object r14 = r13.b(r14, r0)
                if (r14 != r1) goto L94
                return r1
            L94:
                long r7 = r7 >> r4
                int r2 = r2 + r5
                goto L6b
            L97:
                if (r6 != r4) goto La2
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
            L9d:
                if (r9 == r8) goto La2
                int r9 = r9 + 1
                goto L4a
            La2:
                i3.x r1 = i3.x.f2830a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: x.e.a.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object f(a4.f fVar, m3.d dVar) {
            return ((a) o(fVar, dVar)).r(x.f2830a);
        }
    }

    public e(y0 y0Var) {
        this.f5865m = y0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final y0 b() {
        return this.f5865m;
    }

    public int c() {
        return this.f5865m.c();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f5865m.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!this.f5865m.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f5865m.d();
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
        return c();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return v3.g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return v3.g.b(this, objArr);
    }
}
