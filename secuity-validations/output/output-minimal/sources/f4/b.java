package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b implements c {

    /* renamed from: m, reason: collision with root package name */
    private final c f2149m;

    /* renamed from: n, reason: collision with root package name */
    public final u3.l f2150n;

    /* renamed from: o, reason: collision with root package name */
    public final u3.p f2151o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a implements d {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v3.z f2153n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ d f2154o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: f4.b$a$a, reason: collision with other inner class name */
        static final class C0036a extends o3.d {

            /* renamed from: p, reason: collision with root package name */
            /* synthetic */ Object f2155p;

            /* renamed from: r, reason: collision with root package name */
            int f2157r;

            C0036a(m3.d dVar) {
                super(dVar);
            }

            @Override // o3.a
            public final Object r(Object obj) {
                this.f2155p = obj;
                this.f2157r |= Integer.MIN_VALUE;
                return a.this.l(null, this);
            }
        }

        a(v3.z zVar, d dVar) {
            this.f2153n = zVar;
            this.f2154o = dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // f4.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object l(java.lang.Object r6, m3.d r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof f4.b.a.C0036a
                if (r0 == 0) goto L13
                r0 = r7
                f4.b$a$a r0 = (f4.b.a.C0036a) r0
                int r1 = r0.f2157r
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f2157r = r1
                goto L18
            L13:
                f4.b$a$a r0 = new f4.b$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f2155p
                java.lang.Object r1 = n3.b.e()
                int r2 = r0.f2157r
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                i3.q.b(r7)
                goto L67
            L29:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L31:
                i3.q.b(r7)
                f4.b r7 = f4.b.this
                u3.l r7 = r7.f2150n
                java.lang.Object r7 = r7.i(r6)
                v3.z r2 = r5.f2153n
                java.lang.Object r2 = r2.f5627m
                h4.d0 r4 = g4.p.f2351a
                if (r2 == r4) goto L58
                f4.b r4 = f4.b.this
                u3.p r4 = r4.f2151o
                java.lang.Object r2 = r4.f(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L55
                goto L58
            L55:
                i3.x r6 = i3.x.f2830a
                return r6
            L58:
                v3.z r2 = r5.f2153n
                r2.f5627m = r7
                f4.d r7 = r5.f2154o
                r0.f2157r = r3
                java.lang.Object r6 = r7.l(r6, r0)
                if (r6 != r1) goto L67
                return r1
            L67:
                i3.x r6 = i3.x.f2830a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.b.a.l(java.lang.Object, m3.d):java.lang.Object");
        }
    }

    public b(c cVar, u3.l lVar, u3.p pVar) {
        this.f2149m = cVar;
        this.f2150n = lVar;
        this.f2151o = pVar;
    }

    @Override // f4.c
    public Object a(d dVar, m3.d dVar2) {
        v3.z zVar = new v3.z();
        zVar.f5627m = g4.p.f2351a;
        Object objA = this.f2149m.a(new a(zVar, dVar), dVar2);
        return objA == n3.b.e() ? objA : i3.x.f2830a;
    }
}
