package f4;

import c4.k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class q {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2227q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ b0 f2228r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ c f2229s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ r f2230t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ Object f2231u;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: f4.q$a$a, reason: collision with other inner class name */
        static final class C0040a extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f2232q;

            /* renamed from: r, reason: collision with root package name */
            /* synthetic */ int f2233r;

            C0040a(m3.d dVar) {
                super(2, dVar);
            }

            @Override // u3.p
            public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
                return u(((Number) obj).intValue(), (m3.d) obj2);
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                C0040a c0040a = new C0040a(dVar);
                c0040a.f2233r = ((Number) obj).intValue();
                return c0040a;
            }

            @Override // o3.a
            public final Object r(Object obj) {
                n3.b.e();
                if (this.f2232q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
                return o3.b.a(this.f2233r > 0);
            }

            public final Object u(int i5, m3.d dVar) {
                return ((C0040a) o(Integer.valueOf(i5), dVar)).r(i3.x.f2830a);
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f2234q;

            /* renamed from: r, reason: collision with root package name */
            /* synthetic */ Object f2235r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ c f2236s;

            /* renamed from: t, reason: collision with root package name */
            final /* synthetic */ r f2237t;

            /* renamed from: u, reason: collision with root package name */
            final /* synthetic */ Object f2238u;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: f4.q$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0041a {

                /* renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f2239a;

                static {
                    int[] iArr = new int[z.values().length];
                    try {
                        iArr[z.f2266m.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[z.f2267n.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[z.f2268o.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f2239a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(c cVar, r rVar, Object obj, m3.d dVar) {
                super(2, dVar);
                this.f2236s = cVar;
                this.f2237t = rVar;
                this.f2238u = obj;
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                b bVar = new b(this.f2236s, this.f2237t, this.f2238u, dVar);
                bVar.f2235r = obj;
                return bVar;
            }

            @Override // o3.a
            public final Object r(Object obj) {
                Object objE = n3.b.e();
                int i5 = this.f2234q;
                if (i5 == 0) {
                    i3.q.b(obj);
                    int i6 = C0041a.f2239a[((z) this.f2235r).ordinal()];
                    if (i6 == 1) {
                        c cVar = this.f2236s;
                        r rVar = this.f2237t;
                        this.f2234q = 1;
                        if (cVar.a(rVar, this) == objE) {
                            return objE;
                        }
                    } else if (i6 != 2) {
                        if (i6 != 3) {
                            throw new i3.l();
                        }
                        Object obj2 = this.f2238u;
                        if (obj2 == x.f2263a) {
                            this.f2237t.j();
                        } else {
                            o3.b.a(this.f2237t.k(obj2));
                        }
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3.q.b(obj);
                }
                return i3.x.f2830a;
            }

            @Override // u3.p
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object f(z zVar, m3.d dVar) {
                return ((b) o(zVar, dVar)).r(i3.x.f2830a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b0 b0Var, c cVar, r rVar, Object obj, m3.d dVar) {
            super(2, dVar);
            this.f2228r = b0Var;
            this.f2229s = cVar;
            this.f2230t = rVar;
            this.f2231u = obj;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return new a(this.f2228r, this.f2229s, this.f2230t, this.f2231u, dVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.a(r1, r7) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (f4.e.e(r8, r1, r7) == r0) goto L28;
         */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r7.f2227q
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                i3.q.b(r8)
                goto L5c
            L21:
                i3.q.b(r8)
                goto L8d
            L25:
                i3.q.b(r8)
                f4.b0 r8 = r7.f2228r
                f4.b0$a r1 = f4.b0.f2158a
                f4.b0 r6 = r1.c()
                if (r8 != r6) goto L3f
                f4.c r8 = r7.f2229s
                f4.r r1 = r7.f2230t
                r7.f2227q = r5
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                f4.b0 r8 = r7.f2228r
                f4.b0 r1 = r1.d()
                r5 = 0
                if (r8 != r1) goto L69
                f4.r r8 = r7.f2230t
                f4.f0 r8 = r8.n()
                f4.q$a$a r1 = new f4.q$a$a
                r1.<init>(r5)
                r7.f2227q = r4
                java.lang.Object r8 = f4.e.j(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                f4.c r8 = r7.f2229s
                f4.r r1 = r7.f2230t
                r7.f2227q = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                f4.b0 r8 = r7.f2228r
                f4.r r1 = r7.f2230t
                f4.f0 r1 = r1.n()
                f4.c r8 = r8.a(r1)
                f4.c r8 = f4.e.f(r8)
                f4.q$a$b r1 = new f4.q$a$b
                f4.c r3 = r7.f2229s
                f4.r r4 = r7.f2230t
                java.lang.Object r6 = r7.f2231u
                r1.<init>(r3, r4, r6, r5)
                r7.f2227q = r2
                java.lang.Object r8 = f4.e.e(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                i3.x r8 = i3.x.f2830a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.q.a.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(c4.g0 g0Var, m3.d dVar) {
            return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    public static final f0 a(s sVar) {
        return new t(sVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final f4.a0 b(f4.c r7, int r8) {
        /*
            e4.g$a r0 = e4.g.f1985f
            int r0 = r0.a()
            int r0 = y3.g.e(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof g4.e
            if (r1 == 0) goto L3c
            r1 = r7
            g4.e r1 = (g4.e) r1
            f4.c r2 = r1.h()
            if (r2 == 0) goto L3c
            f4.a0 r7 = new f4.a0
            int r3 = r1.f2314n
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            e4.a r4 = r1.f2315o
            e4.a r5 = e4.a.f1940m
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = r6
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            e4.a r8 = r1.f2315o
            m3.g r1 = r1.f2313m
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            f4.a0 r8 = new f4.a0
            e4.a r1 = e4.a.f1940m
            m3.h r2 = m3.h.f3540m
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.q.b(f4.c, int):f4.a0");
    }

    private static final k1 c(c4.g0 g0Var, m3.g gVar, c cVar, r rVar, b0 b0Var, Object obj) {
        return c4.g.a(g0Var, gVar, v3.n.a(b0Var, b0.f2158a.c()) ? c4.i0.f1433m : c4.i0.f1436p, new a(b0Var, cVar, rVar, obj, null));
    }

    public static final f0 d(c cVar, c4.g0 g0Var, b0 b0Var, Object obj) {
        a0 a0VarB = b(cVar, 1);
        s sVarA = h0.a(obj);
        return new t(sVarA, c(g0Var, a0VarB.f2148d, a0VarB.f2145a, sVarA, b0Var, obj));
    }
}
