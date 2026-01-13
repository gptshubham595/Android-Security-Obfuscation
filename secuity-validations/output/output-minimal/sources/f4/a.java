package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements c {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: f4.a$a, reason: collision with other inner class name */
    static final class C0035a extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2141p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f2142q;

        /* renamed from: s, reason: collision with root package name */
        int f2144s;

        C0035a(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2142q = obj;
            this.f2144s |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // f4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(f4.d r6, m3.d r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof f4.a.C0035a
            if (r0 == 0) goto L13
            r0 = r7
            f4.a$a r0 = (f4.a.C0035a) r0
            int r1 = r0.f2144s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2144s = r1
            goto L18
        L13:
            f4.a$a r0 = new f4.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2142q
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f2144s
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f2141p
            g4.r r6 = (g4.r) r6
            i3.q.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            i3.q.b(r7)
            g4.r r7 = new g4.r
            m3.g r2 = r0.d()
            r7.<init>(r6, r2)
            r0.f2141p = r7     // Catch: java.lang.Throwable -> L55
            r0.f2144s = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.d(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.s()
            i3.x r6 = i3.x.f2830a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.s()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.a.a(f4.d, m3.d):java.lang.Object");
    }

    public abstract Object d(d dVar, m3.d dVar2);
}
