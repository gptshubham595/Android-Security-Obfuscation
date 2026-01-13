package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class g {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2179p;

        /* renamed from: q, reason: collision with root package name */
        Object f2180q;

        /* renamed from: r, reason: collision with root package name */
        Object f2181r;

        /* renamed from: s, reason: collision with root package name */
        boolean f2182s;

        /* renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f2183t;

        /* renamed from: u, reason: collision with root package name */
        int f2184u;

        a(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2183t = obj;
            this.f2184u |= Integer.MIN_VALUE;
            return g.c(null, null, false, this);
        }
    }

    public static final Object b(d dVar, e4.v vVar, m3.d dVar2) {
        Object objC = c(dVar, vVar, true, dVar2);
        return objC == n3.b.e() ? objC : i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.l(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(f4.d r6, e4.v r7, boolean r8, m3.d r9) {
        /*
            boolean r0 = r9 instanceof f4.g.a
            if (r0 == 0) goto L13
            r0 = r9
            f4.g$a r0 = (f4.g.a) r0
            int r1 = r0.f2184u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2184u = r1
            goto L18
        L13:
            f4.g$a r0 = new f4.g$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f2183t
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f2184u
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f2182s
            java.lang.Object r6 = r0.f2181r
            e4.i r6 = (e4.i) r6
            java.lang.Object r7 = r0.f2180q
            e4.v r7 = (e4.v) r7
            java.lang.Object r2 = r0.f2179p
            f4.d r2 = (f4.d) r2
            i3.q.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f2182s
            java.lang.Object r6 = r0.f2181r
            e4.i r6 = (e4.i) r6
            java.lang.Object r7 = r0.f2180q
            e4.v r7 = (e4.v) r7
            java.lang.Object r2 = r0.f2179p
            f4.d r2 = (f4.d) r2
            i3.q.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            i3.q.b(r9)
            f4.e.i(r6)
            e4.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f2179p = r6     // Catch: java.lang.Throwable -> L3c
            r0.f2180q = r7     // Catch: java.lang.Throwable -> L3c
            r0.f2181r = r9     // Catch: java.lang.Throwable -> L3c
            r0.f2182s = r8     // Catch: java.lang.Throwable -> L3c
            r0.f2184u = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f2179p = r2     // Catch: java.lang.Throwable -> L3c
            r0.f2180q = r7     // Catch: java.lang.Throwable -> L3c
            r0.f2181r = r6     // Catch: java.lang.Throwable -> L3c
            r0.f2182s = r8     // Catch: java.lang.Throwable -> L3c
            r0.f2184u = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.l(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            e4.n.a(r7, r6)
        L9a:
            i3.x r6 = i3.x.f2830a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            e4.n.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.g.c(f4.d, e4.v, boolean, m3.d):java.lang.Object");
    }
}
