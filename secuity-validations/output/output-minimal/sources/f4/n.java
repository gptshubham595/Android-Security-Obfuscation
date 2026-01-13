package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class n {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ c f2200m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.p f2201n;

        public a(c cVar, u3.p pVar) {
            this.f2200m = cVar;
            this.f2201n = pVar;
        }

        @Override // f4.c
        public Object a(d dVar, m3.d dVar2) {
            Object objA = this.f2200m.a(new b(new v3.w(), dVar, this.f2201n), dVar2);
            return objA == n3.b.e() ? objA : i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b implements d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ v3.w f2202m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ d f2203n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f2204o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends o3.d {

            /* renamed from: p, reason: collision with root package name */
            Object f2205p;

            /* renamed from: q, reason: collision with root package name */
            Object f2206q;

            /* renamed from: r, reason: collision with root package name */
            /* synthetic */ Object f2207r;

            /* renamed from: t, reason: collision with root package name */
            int f2209t;

            a(m3.d dVar) {
                super(dVar);
            }

            @Override // o3.a
            public final Object r(Object obj) {
                this.f2207r = obj;
                this.f2209t |= Integer.MIN_VALUE;
                return b.this.l(null, this);
            }
        }

        b(v3.w wVar, d dVar, u3.p pVar) {
            this.f2202m = wVar;
            this.f2203n = dVar;
            this.f2204o = pVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.l(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.l(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // f4.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object l(java.lang.Object r7, m3.d r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof f4.n.b.a
                if (r0 == 0) goto L13
                r0 = r8
                f4.n$b$a r0 = (f4.n.b.a) r0
                int r1 = r0.f2209t
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f2209t = r1
                goto L18
            L13:
                f4.n$b$a r0 = new f4.n$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f2207r
                java.lang.Object r1 = n3.b.e()
                int r2 = r0.f2209t
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                i3.q.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f2206q
                java.lang.Object r2 = r0.f2205p
                f4.n$b r2 = (f4.n.b) r2
                i3.q.b(r8)
                goto L6c
            L41:
                i3.q.b(r8)
                goto L59
            L45:
                i3.q.b(r8)
                v3.w r8 = r6.f2202m
                boolean r8 = r8.f5624m
                if (r8 == 0) goto L5c
                f4.d r8 = r6.f2203n
                r0.f2209t = r5
                java.lang.Object r7 = r8.l(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                i3.x r7 = i3.x.f2830a
                return r7
            L5c:
                u3.p r8 = r6.f2204o
                r0.f2205p = r6
                r0.f2206q = r7
                r0.f2209t = r4
                java.lang.Object r8 = r8.f(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                v3.w r8 = r2.f2202m
                r8.f5624m = r5
                f4.d r8 = r2.f2203n
                r2 = 0
                r0.f2205p = r2
                r0.f2206q = r2
                r0.f2209t = r3
                java.lang.Object r7 = r8.l(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                i3.x r7 = i3.x.f2830a
                return r7
            L8b:
                i3.x r7 = i3.x.f2830a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.n.b.l(java.lang.Object, m3.d):java.lang.Object");
        }
    }

    public static final c a(c cVar, u3.p pVar) {
        return new a(cVar, pVar);
    }
}
