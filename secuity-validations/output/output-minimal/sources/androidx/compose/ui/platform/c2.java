package androidx.compose.ui.platform;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c2 {

    /* renamed from: a, reason: collision with root package name */
    public static final c2 f568a = new c2();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f569b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicBoolean f570c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final int f571d = 8;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        Object f572q;

        /* renamed from: r, reason: collision with root package name */
        Object f573r;

        /* renamed from: s, reason: collision with root package name */
        int f574s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ e4.g f575t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e4.g gVar, m3.d dVar) {
            super(2, dVar);
            this.f575t = gVar;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            return new a(this.f575t, dVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:17:0x0038, B:19:0x0040, B:14:0x002b, B:20:0x0054, B:13:0x0026), top: B:27:0x0007 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:17:0x0038). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r5.f574s
                r2 = 1
                if (r1 == 0) goto L21
                if (r1 != r2) goto L19
                java.lang.Object r1 = r5.f573r
                e4.i r1 = (e4.i) r1
                java.lang.Object r3 = r5.f572q
                e4.v r3 = (e4.v) r3
                i3.q.b(r6)     // Catch: java.lang.Throwable -> L17
                goto L38
            L17:
                r6 = move-exception
                goto L5d
            L19:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L21:
                i3.q.b(r6)
                e4.g r3 = r5.f575t
                e4.i r6 = r3.iterator()     // Catch: java.lang.Throwable -> L17
                r1 = r6
            L2b:
                r5.f572q = r3     // Catch: java.lang.Throwable -> L17
                r5.f573r = r1     // Catch: java.lang.Throwable -> L17
                r5.f574s = r2     // Catch: java.lang.Throwable -> L17
                java.lang.Object r6 = r1.a(r5)     // Catch: java.lang.Throwable -> L17
                if (r6 != r0) goto L38
                return r0
            L38:
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L17
                boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L17
                if (r6 == 0) goto L54
                java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L17
                i3.x r6 = (i3.x) r6     // Catch: java.lang.Throwable -> L17
                java.util.concurrent.atomic.AtomicBoolean r6 = androidx.compose.ui.platform.c2.a()     // Catch: java.lang.Throwable -> L17
                r4 = 0
                r6.set(r4)     // Catch: java.lang.Throwable -> L17
                f0.l$a r6 = f0.l.f2063e     // Catch: java.lang.Throwable -> L17
                r6.m()     // Catch: java.lang.Throwable -> L17
                goto L2b
            L54:
                i3.x r6 = i3.x.f2830a     // Catch: java.lang.Throwable -> L17
                r6 = 0
                e4.n.a(r3, r6)
                i3.x r6 = i3.x.f2830a
                return r6
            L5d:
                throw r6     // Catch: java.lang.Throwable -> L5e
            L5e:
                r0 = move-exception
                e4.n.a(r3, r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.c2.a.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(c4.g0 g0Var, m3.d dVar) {
            return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ e4.g f576n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e4.g gVar) {
            super(1);
            this.f576n = gVar;
        }

        public final void c(Object obj) {
            if (c2.f570c.compareAndSet(false, true)) {
                this.f576n.u(i3.x.f2830a);
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c(obj);
            return i3.x.f2830a;
        }
    }

    private c2() {
    }

    public final void b() {
        if (f569b.compareAndSet(false, true)) {
            e4.g gVarB = e4.j.b(1, null, null, 6, null);
            c4.i.b(c4.h0.a(q0.f810y.b()), null, null, new a(gVarB, null), 3, null);
            f0.l.f2063e.j(new b(gVarB));
        }
    }
}
