package g4;

import c4.g0;
import c4.h0;
import v3.z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: q, reason: collision with root package name */
    private final u3.q f2327q;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2328q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f2329r;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ f4.d f2331t;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: g4.i$a$a, reason: collision with other inner class name */
        static final class C0043a implements f4.d {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ z f2332m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ g0 f2333n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ i f2334o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ f4.d f2335p;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: g4.i$a$a$a, reason: collision with other inner class name */
            static final class C0044a extends o3.l implements u3.p {

                /* renamed from: q, reason: collision with root package name */
                int f2336q;

                /* renamed from: r, reason: collision with root package name */
                final /* synthetic */ i f2337r;

                /* renamed from: s, reason: collision with root package name */
                final /* synthetic */ f4.d f2338s;

                /* renamed from: t, reason: collision with root package name */
                final /* synthetic */ Object f2339t;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0044a(i iVar, f4.d dVar, Object obj, m3.d dVar2) {
                    super(2, dVar2);
                    this.f2337r = iVar;
                    this.f2338s = dVar;
                    this.f2339t = obj;
                }

                @Override // o3.a
                public final m3.d o(Object obj, m3.d dVar) {
                    return new C0044a(this.f2337r, this.f2338s, this.f2339t, dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    Object objE = n3.b.e();
                    int i5 = this.f2336q;
                    if (i5 == 0) {
                        i3.q.b(obj);
                        u3.q qVar = this.f2337r.f2327q;
                        f4.d dVar = this.f2338s;
                        Object obj2 = this.f2339t;
                        this.f2336q = 1;
                        if (qVar.e(dVar, obj2, this) == objE) {
                            return objE;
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
                public final Object f(g0 g0Var, m3.d dVar) {
                    return ((C0044a) o(g0Var, dVar)).r(i3.x.f2830a);
                }
            }

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: g4.i$a$a$b */
            static final class b extends o3.d {

                /* renamed from: p, reason: collision with root package name */
                Object f2340p;

                /* renamed from: q, reason: collision with root package name */
                Object f2341q;

                /* renamed from: r, reason: collision with root package name */
                Object f2342r;

                /* renamed from: s, reason: collision with root package name */
                /* synthetic */ Object f2343s;

                /* renamed from: u, reason: collision with root package name */
                int f2345u;

                b(m3.d dVar) {
                    super(dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    this.f2343s = obj;
                    this.f2345u |= Integer.MIN_VALUE;
                    return C0043a.this.l(null, this);
                }
            }

            C0043a(z zVar, g0 g0Var, i iVar, f4.d dVar) {
                this.f2332m = zVar;
                this.f2333n = g0Var;
                this.f2334o = iVar;
                this.f2335p = dVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // f4.d
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object l(java.lang.Object r8, m3.d r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof g4.i.a.C0043a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    g4.i$a$a$b r0 = (g4.i.a.C0043a.b) r0
                    int r1 = r0.f2345u
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f2345u = r1
                    goto L18
                L13:
                    g4.i$a$a$b r0 = new g4.i$a$a$b
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f2343s
                    java.lang.Object r1 = n3.b.e()
                    int r2 = r0.f2345u
                    r3 = 1
                    if (r2 == 0) goto L3b
                    if (r2 != r3) goto L33
                    java.lang.Object r8 = r0.f2342r
                    c4.k1 r8 = (c4.k1) r8
                    java.lang.Object r8 = r0.f2341q
                    java.lang.Object r0 = r0.f2340p
                    g4.i$a$a r0 = (g4.i.a.C0043a) r0
                    i3.q.b(r9)
                    goto L5e
                L33:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L3b:
                    i3.q.b(r9)
                    v3.z r9 = r7.f2332m
                    java.lang.Object r9 = r9.f5627m
                    c4.k1 r9 = (c4.k1) r9
                    if (r9 == 0) goto L5d
                    g4.j r2 = new g4.j
                    r2.<init>()
                    r9.c(r2)
                    r0.f2340p = r7
                    r0.f2341q = r8
                    r0.f2342r = r9
                    r0.f2345u = r3
                    java.lang.Object r9 = r9.o(r0)
                    if (r9 != r1) goto L5d
                    return r1
                L5d:
                    r0 = r7
                L5e:
                    v3.z r9 = r0.f2332m
                    c4.g0 r1 = r0.f2333n
                    c4.i0 r3 = c4.i0.f1436p
                    g4.i$a$a$a r4 = new g4.i$a$a$a
                    g4.i r2 = r0.f2334o
                    f4.d r0 = r0.f2335p
                    r5 = 0
                    r4.<init>(r2, r0, r8, r5)
                    r5 = 1
                    r6 = 0
                    r2 = 0
                    c4.k1 r8 = c4.g.b(r1, r2, r3, r4, r5, r6)
                    r9.f5627m = r8
                    i3.x r8 = i3.x.f2830a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: g4.i.a.C0043a.l(java.lang.Object, m3.d):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f4.d dVar, m3.d dVar2) {
            super(2, dVar2);
            this.f2331t = dVar;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = i.this.new a(this.f2331t, dVar);
            aVar.f2329r = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2328q;
            if (i5 == 0) {
                i3.q.b(obj);
                g0 g0Var = (g0) this.f2329r;
                z zVar = new z();
                i iVar = i.this;
                f4.c cVar = iVar.f2323p;
                C0043a c0043a = new C0043a(zVar, g0Var, iVar, this.f2331t);
                this.f2328q = 1;
                if (cVar.a(c0043a, this) == objE) {
                    return objE;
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
        public final Object f(g0 g0Var, m3.d dVar) {
            return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    public /* synthetic */ i(u3.q qVar, f4.c cVar, m3.g gVar, int i5, e4.a aVar, int i6, v3.h hVar) {
        this(qVar, cVar, (i6 & 4) != 0 ? m3.h.f3540m : gVar, (i6 & 8) != 0 ? -2 : i5, (i6 & 16) != 0 ? e4.a.f1940m : aVar);
    }

    @Override // g4.e
    protected e g(m3.g gVar, int i5, e4.a aVar) {
        return new i(this.f2327q, this.f2323p, gVar, i5, aVar);
    }

    @Override // g4.g
    protected Object r(f4.d dVar, m3.d dVar2) {
        Object objD = h0.d(new a(dVar, null), dVar2);
        return objD == n3.b.e() ? objD : i3.x.f2830a;
    }

    public i(u3.q qVar, f4.c cVar, m3.g gVar, int i5, e4.a aVar) {
        super(cVar, gVar, i5, aVar);
        this.f2327q = qVar;
    }
}
