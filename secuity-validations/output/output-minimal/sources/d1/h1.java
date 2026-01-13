package d1;

import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h1 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f1689c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f1690d = 8;

    /* renamed from: a, reason: collision with root package name */
    private final x.c f1691a = new x.c(new g0[16], 0);

    /* renamed from: b, reason: collision with root package name */
    private g0[] f1692b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: d1.h1$a$a, reason: collision with other inner class name */
        private static final class C0028a implements Comparator {

            /* renamed from: a, reason: collision with root package name */
            public static final C0028a f1693a = new C0028a();

            private C0028a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(g0 g0Var, g0 g0Var2) {
                int iF = v3.n.f(g0Var2.R(), g0Var.R());
                return iF != 0 ? iF : v3.n.f(g0Var.hashCode(), g0Var2.hashCode());
            }
        }

        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    private final void b(g0 g0Var) {
        if (g0Var.U() > 0) {
            g0Var.G();
            g0Var.H1(false);
            x.c cVarF0 = g0Var.F0();
            Object[] objArr = cVarF0.f5856m;
            int iK = cVarF0.k();
            for (int i5 = 0; i5 < iK; i5++) {
                b((g0) objArr[i5]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r5 = this;
            x.c r0 = r5.f1691a
            d1.h1$a$a r1 = d1.h1.a.C0028a.f1693a
            r0.v(r1)
            x.c r0 = r5.f1691a
            int r0 = r0.k()
            d1.g0[] r1 = r5.f1692b
            if (r1 == 0) goto L14
            int r2 = r1.length
            if (r2 >= r0) goto L22
        L14:
            x.c r1 = r5.f1691a
            int r1 = r1.k()
            r2 = 16
            int r1 = java.lang.Math.max(r2, r1)
            d1.g0[] r1 = new d1.g0[r1]
        L22:
            r2 = 0
            r5.f1692b = r2
            r3 = 0
        L26:
            if (r3 >= r0) goto L33
            x.c r4 = r5.f1691a
            java.lang.Object[] r4 = r4.f5856m
            r4 = r4[r3]
            r1[r3] = r4
            int r3 = r3 + 1
            goto L26
        L33:
            x.c r3 = r5.f1691a
            r3.h()
            int r0 = r0 + (-1)
        L3a:
            r3 = -1
            if (r3 >= r0) goto L50
            r3 = r1[r0]
            v3.n.b(r3)
            boolean r4 = r3.q0()
            if (r4 == 0) goto L4b
            r5.b(r3)
        L4b:
            r1[r0] = r2
            int r0 = r0 + (-1)
            goto L3a
        L50:
            r5.f1692b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.h1.a():void");
    }

    public final boolean c() {
        return this.f1691a.k() != 0;
    }

    public final void d(g0 g0Var) {
        if (g0Var.U() > 0) {
            this.f1691a.b(g0Var);
            g0Var.H1(true);
        }
    }

    public final void e(g0 g0Var) {
        if (g0Var.U() > 0) {
            this.f1691a.h();
            this.f1691a.b(g0Var);
            g0Var.H1(true);
        }
    }

    public final void f(g0 g0Var) {
        this.f1691a.n(g0Var);
    }
}
