package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class o {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2210a = h4.e0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.q {

        /* renamed from: q, reason: collision with root package name */
        int f2211q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f2212r;

        /* renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f2213s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ u3.p f2214t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u3.p pVar, m3.d dVar) {
            super(3, dVar);
            this.f2214t = pVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.l(r6, r5) == r0) goto L15;
         */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r5.f2211q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                i3.q.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f2212r
                f4.d r1 = (f4.d) r1
                i3.q.b(r6)
                goto L39
            L22:
                i3.q.b(r6)
                java.lang.Object r6 = r5.f2212r
                r1 = r6
                f4.d r1 = (f4.d) r1
                java.lang.Object r6 = r5.f2213s
                u3.p r4 = r5.f2214t
                r5.f2212r = r1
                r5.f2211q = r3
                java.lang.Object r6 = r4.f(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.f2212r = r3
                r5.f2211q = r2
                java.lang.Object r6 = r1.l(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                i3.x r6 = i3.x.f2830a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: f4.o.a.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.q
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object e(d dVar, Object obj, m3.d dVar2) {
            a aVar = new a(this.f2214t, dVar2);
            aVar.f2212r = dVar;
            aVar.f2213s = obj;
            return aVar.r(i3.x.f2830a);
        }
    }

    public static final c a(c cVar, u3.p pVar) {
        return e.o(cVar, new a(pVar, null));
    }

    public static final c b(c cVar, u3.q qVar) {
        return new g4.i(qVar, cVar, null, 0, null, 28, null);
    }
}
