package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d0 implements b0 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2162q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f2163r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ f0 f2164s;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: f4.d0$a$a, reason: collision with other inner class name */
        static final class C0037a implements d {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ v3.w f2165m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ d f2166n;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: f4.d0$a$a$a, reason: collision with other inner class name */
            static final class C0038a extends o3.d {

                /* renamed from: p, reason: collision with root package name */
                /* synthetic */ Object f2167p;

                /* renamed from: r, reason: collision with root package name */
                int f2169r;

                C0038a(m3.d dVar) {
                    super(dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    this.f2167p = obj;
                    this.f2169r |= Integer.MIN_VALUE;
                    return C0037a.this.a(0, this);
                }
            }

            C0037a(v3.w wVar, d dVar) {
                this.f2165m = wVar;
                this.f2166n = dVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object a(int r5, m3.d r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof f4.d0.a.C0037a.C0038a
                    if (r0 == 0) goto L13
                    r0 = r6
                    f4.d0$a$a$a r0 = (f4.d0.a.C0037a.C0038a) r0
                    int r1 = r0.f2169r
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f2169r = r1
                    goto L18
                L13:
                    f4.d0$a$a$a r0 = new f4.d0$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f2167p
                    java.lang.Object r1 = n3.b.e()
                    int r2 = r0.f2169r
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    i3.q.b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    i3.q.b(r6)
                    if (r5 <= 0) goto L4e
                    v3.w r5 = r4.f2165m
                    boolean r6 = r5.f5624m
                    if (r6 != 0) goto L4e
                    r5.f5624m = r3
                    f4.d r5 = r4.f2166n
                    f4.z r6 = f4.z.f2266m
                    r0.f2169r = r3
                    java.lang.Object r5 = r5.l(r6, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    i3.x r5 = i3.x.f2830a
                    return r5
                L4e:
                    i3.x r5 = i3.x.f2830a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: f4.d0.a.C0037a.a(int, m3.d):java.lang.Object");
            }

            @Override // f4.d
            public /* bridge */ /* synthetic */ Object l(Object obj, m3.d dVar) {
                return a(((Number) obj).intValue(), dVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f0 f0Var, m3.d dVar) {
            super(2, dVar);
            this.f2164s = f0Var;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = new a(this.f2164s, dVar);
            aVar.f2163r = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2162q;
            if (i5 == 0) {
                i3.q.b(obj);
                d dVar = (d) this.f2163r;
                v3.w wVar = new v3.w();
                f0 f0Var = this.f2164s;
                C0037a c0037a = new C0037a(wVar, dVar);
                this.f2162q = 1;
                if (f0Var.a(c0037a, this) == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
            }
            throw new i3.f();
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(d dVar, m3.d dVar2) {
            return ((a) o(dVar, dVar2)).r(i3.x.f2830a);
        }
    }

    @Override // f4.b0
    public c a(f0 f0Var) {
        return e.k(new a(f0Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
