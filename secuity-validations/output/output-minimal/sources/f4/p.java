package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class p {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u3.p f2215m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v3.z f2216n;

        /* renamed from: f4.p$a$a, reason: collision with other inner class name */
        public static final class C0039a extends o3.d {

            /* renamed from: p, reason: collision with root package name */
            Object f2217p;

            /* renamed from: q, reason: collision with root package name */
            /* synthetic */ Object f2218q;

            /* renamed from: r, reason: collision with root package name */
            int f2219r;

            /* renamed from: t, reason: collision with root package name */
            Object f2221t;

            public C0039a(m3.d dVar) {
                super(dVar);
            }

            @Override // o3.a
            public final Object r(Object obj) {
                this.f2218q = obj;
                this.f2219r |= Integer.MIN_VALUE;
                return a.this.l(null, this);
            }
        }

        public a(u3.p pVar, v3.z zVar) {
            this.f2215m = pVar;
            this.f2216n = zVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // f4.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object l(java.lang.Object r5, m3.d r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof f4.p.a.C0039a
                if (r0 == 0) goto L13
                r0 = r6
                f4.p$a$a r0 = (f4.p.a.C0039a) r0
                int r1 = r0.f2219r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f2219r = r1
                goto L18
            L13:
                f4.p$a$a r0 = new f4.p$a$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f2218q
                java.lang.Object r1 = n3.b.e()
                int r2 = r0.f2219r
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f2221t
                java.lang.Object r0 = r0.f2217p
                f4.p$a r0 = (f4.p.a) r0
                i3.q.b(r6)
                goto L52
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                i3.q.b(r6)
                u3.p r6 = r4.f2215m
                r0.f2217p = r4
                r0.f2221t = r5
                r0.f2219r = r3
                r2 = 6
                v3.m.a(r2)
                java.lang.Object r6 = r6.f(r5, r0)
                r0 = 7
                v3.m.a(r0)
                if (r6 != r1) goto L51
                return r1
            L51:
                r0 = r4
            L52:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto L5d
                i3.x r5 = i3.x.f2830a
                return r5
            L5d:
                v3.z r6 = r0.f2216n
                r6.f5627m = r5
                g4.a r5 = new g4.a
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.p.a.l(java.lang.Object, m3.d):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2222p;

        /* renamed from: q, reason: collision with root package name */
        Object f2223q;

        /* renamed from: r, reason: collision with root package name */
        Object f2224r;

        /* renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f2225s;

        /* renamed from: t, reason: collision with root package name */
        int f2226t;

        b(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2225s = obj;
            this.f2226t |= Integer.MIN_VALUE;
            return e.j(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(f4.c r4, u3.p r5, m3.d r6) {
        /*
            boolean r0 = r6 instanceof f4.p.b
            if (r0 == 0) goto L13
            r0 = r6
            f4.p$b r0 = (f4.p.b) r0
            int r1 = r0.f2226t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2226t = r1
            goto L18
        L13:
            f4.p$b r0 = new f4.p$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f2225s
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f2226t
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r4 = r0.f2224r
            f4.p$a r4 = (f4.p.a) r4
            java.lang.Object r5 = r0.f2223q
            v3.z r5 = (v3.z) r5
            java.lang.Object r0 = r0.f2222p
            u3.p r0 = (u3.p) r0
            i3.q.b(r6)     // Catch: g4.a -> L35
            goto L6a
        L35:
            r6 = move-exception
            goto L67
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            i3.q.b(r6)
            v3.z r6 = new v3.z
            r6.<init>()
            h4.d0 r2 = g4.p.f2351a
            r6.f5627m = r2
            f4.p$a r2 = new f4.p$a
            r2.<init>(r5, r6)
            r0.f2222p = r5     // Catch: g4.a -> L62
            r0.f2223q = r6     // Catch: g4.a -> L62
            r0.f2224r = r2     // Catch: g4.a -> L62
            r0.f2226t = r3     // Catch: g4.a -> L62
            java.lang.Object r4 = r4.a(r2, r0)     // Catch: g4.a -> L62
            if (r4 != r1) goto L5f
            return r1
        L5f:
            r0 = r5
            r5 = r6
            goto L6a
        L62:
            r4 = move-exception
            r0 = r5
            r5 = r6
            r6 = r4
            r4 = r2
        L67:
            g4.l.a(r6, r4)
        L6a:
            java.lang.Object r4 = r5.f5627m
            h4.d0 r5 = g4.p.f2351a
            if (r4 == r5) goto L71
            return r4
        L71:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Expected at least one element matching the predicate "
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.p.a(f4.c, u3.p, m3.d):java.lang.Object");
    }
}
