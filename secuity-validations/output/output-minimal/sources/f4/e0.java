package f4;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e0 implements b0 {

    /* renamed from: b, reason: collision with root package name */
    private final long f2170b;

    /* renamed from: c, reason: collision with root package name */
    private final long f2171c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.q {

        /* renamed from: q, reason: collision with root package name */
        int f2172q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f2173r;

        /* renamed from: s, reason: collision with root package name */
        /* synthetic */ int f2174s;

        a(m3.d dVar) {
            super(3, dVar);
        }

        @Override // u3.q
        public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
            return u((d) obj, ((Number) obj2).intValue(), (m3.d) obj3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.l(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.l(r10, r9) != r0) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008e A[PHI: r1
          0x008e: PHI (r1v5 f4.d) = (r1v3 f4.d), (r1v4 f4.d), (r1v11 f4.d) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r9.f2172q
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3c
                if (r1 == r6) goto L38
                if (r1 == r5) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.f2173r
                f4.d r1 = (f4.d) r1
                i3.q.b(r10)
                goto L8e
            L28:
                java.lang.Object r1 = r9.f2173r
                f4.d r1 = (f4.d) r1
                i3.q.b(r10)
                goto L7d
            L30:
                java.lang.Object r1 = r9.f2173r
                f4.d r1 = (f4.d) r1
                i3.q.b(r10)
                goto L64
            L38:
                i3.q.b(r10)
                goto L9c
            L3c:
                i3.q.b(r10)
                java.lang.Object r10 = r9.f2173r
                r1 = r10
                f4.d r1 = (f4.d) r1
                int r10 = r9.f2174s
                if (r10 <= 0) goto L53
                f4.z r10 = f4.z.f2266m
                r9.f2172q = r6
                java.lang.Object r10 = r1.l(r10, r9)
                if (r10 != r0) goto L9c
                goto L9b
            L53:
                f4.e0 r10 = f4.e0.this
                long r6 = f4.e0.c(r10)
                r9.f2173r = r1
                r9.f2172q = r5
                java.lang.Object r10 = c4.o0.a(r6, r9)
                if (r10 != r0) goto L64
                goto L9b
            L64:
                f4.e0 r10 = f4.e0.this
                long r5 = f4.e0.b(r10)
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L8e
                f4.z r10 = f4.z.f2267n
                r9.f2173r = r1
                r9.f2172q = r4
                java.lang.Object r10 = r1.l(r10, r9)
                if (r10 != r0) goto L7d
                goto L9b
            L7d:
                f4.e0 r10 = f4.e0.this
                long r4 = f4.e0.b(r10)
                r9.f2173r = r1
                r9.f2172q = r3
                java.lang.Object r10 = c4.o0.a(r4, r9)
                if (r10 != r0) goto L8e
                goto L9b
            L8e:
                f4.z r10 = f4.z.f2268o
                r3 = 0
                r9.f2173r = r3
                r9.f2172q = r2
                java.lang.Object r10 = r1.l(r10, r9)
                if (r10 != r0) goto L9c
            L9b:
                return r0
            L9c:
                i3.x r10 = i3.x.f2830a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.e0.a.r(java.lang.Object):java.lang.Object");
        }

        public final Object u(d dVar, int i5, m3.d dVar2) {
            a aVar = e0.this.new a(dVar2);
            aVar.f2173r = dVar;
            aVar.f2174s = i5;
            return aVar.r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2176q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f2177r;

        b(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            b bVar = new b(dVar);
            bVar.f2177r = obj;
            return bVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            n3.b.e();
            if (this.f2176q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3.q.b(obj);
            return o3.b.a(((z) this.f2177r) != z.f2266m);
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(z zVar, m3.d dVar) {
            return ((b) o(zVar, dVar)).r(i3.x.f2830a);
        }
    }

    public e0(long j5, long j6) {
        this.f2170b = j5;
        this.f2171c = j6;
        if (j5 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j5 + " ms) cannot be negative").toString());
        }
        if (j6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j6 + " ms) cannot be negative").toString());
    }

    @Override // f4.b0
    public c a(f0 f0Var) {
        return e.f(e.g(e.o(f0Var, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f2170b == e0Var.f2170b && this.f2171c == e0Var.f2171c;
    }

    public int hashCode() {
        return (Long.hashCode(this.f2170b) * 31) + Long.hashCode(this.f2171c);
    }

    public String toString() {
        List listD = j3.q.d(2);
        if (this.f2170b > 0) {
            listD.add("stopTimeout=" + this.f2170b + "ms");
        }
        if (this.f2171c < Long.MAX_VALUE) {
            listD.add("replayExpiration=" + this.f2171c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + j3.q.N(j3.q.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
