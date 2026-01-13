package f0;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import v.k4;
import v.o2;
import v.s0;
import v.t0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: l, reason: collision with root package name */
    public static final int f2023l = 8;

    /* renamed from: a, reason: collision with root package name */
    private final u3.l f2024a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2026c;

    /* renamed from: h, reason: collision with root package name */
    private g f2031h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f2032i;

    /* renamed from: j, reason: collision with root package name */
    private a f2033j;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f2025b = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    private final u3.p f2027d = new u3.p() { // from class: f0.d0
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return g0.e(this.f2016m, (Set) obj, (l) obj2);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final u3.l f2028e = new u3.l() { // from class: f0.e0
        @Override // u3.l
        public final Object i(Object obj) {
            return g0.k(this.f2019m, obj);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private final x.c f2029f = new x.c(new a[16], 0);

    /* renamed from: g, reason: collision with root package name */
    private final Object f2030g = new Object();

    /* renamed from: k, reason: collision with root package name */
    private long f2034k = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final u3.l f2035a;

        /* renamed from: b, reason: collision with root package name */
        private Object f2036b;

        /* renamed from: c, reason: collision with root package name */
        private i.i0 f2037c;

        /* renamed from: j, reason: collision with root package name */
        private int f2044j;

        /* renamed from: d, reason: collision with root package name */
        private int f2038d = -1;

        /* renamed from: e, reason: collision with root package name */
        private final i.m0 f2039e = x.g.d(null, 1, null);

        /* renamed from: f, reason: collision with root package name */
        private final i.m0 f2040f = new i.m0(0, 1, null);

        /* renamed from: g, reason: collision with root package name */
        private final i.n0 f2041g = new i.n0(0, 1, null);

        /* renamed from: h, reason: collision with root package name */
        private final x.c f2042h = new x.c(new s0[16], 0);

        /* renamed from: i, reason: collision with root package name */
        private final t0 f2043i = new C0034a();

        /* renamed from: k, reason: collision with root package name */
        private final i.m0 f2045k = x.g.d(null, 1, null);

        /* renamed from: l, reason: collision with root package name */
        private final HashMap f2046l = new HashMap();

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: f0.g0$a$a, reason: collision with other inner class name */
        public static final class C0034a implements t0 {
            C0034a() {
            }

            @Override // v.t0
            public void a(s0 s0Var) {
                a.this.f2044j--;
            }

            @Override // v.t0
            public void b(s0 s0Var) {
                a.this.f2044j++;
            }
        }

        public a(u3.l lVar) {
            this.f2035a = lVar;
        }

        private final void d(Object obj) {
            int i5 = this.f2038d;
            i.i0 i0Var = this.f2037c;
            if (i0Var == null) {
                return;
            }
            long[] jArr = i0Var.f2624a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j5 = jArr[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j5) < 128) {
                            int i9 = (i6 << 3) + i8;
                            Object obj2 = i0Var.f2625b[i9];
                            boolean z4 = i0Var.f2626c[i9] != i5;
                            if (z4) {
                                l(obj, obj2);
                            }
                            if (z4) {
                                i0Var.s(i9);
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i7 != 8) {
                        return;
                    }
                }
                if (i6 == length) {
                    return;
                } else {
                    i6++;
                }
            }
        }

        private final void k(Object obj, int i5, Object obj2, i.i0 i0Var) {
            int i6;
            int i7;
            int i8;
            if (this.f2044j > 0) {
                return;
            }
            int iQ = i0Var.q(obj, i5, -1);
            int i9 = 2;
            if (!(obj instanceof s0) || iQ == i5) {
                i6 = 2;
                i7 = -1;
            } else {
                s0.a aVarN = ((s0) obj).n();
                this.f2046l.put(obj, aVarN.a());
                i.p0 p0VarB = aVarN.b();
                i.m0 m0Var = this.f2045k;
                x.g.h(m0Var, obj);
                Object[] objArr = p0VarB.f2625b;
                long[] jArr = p0VarB.f2624a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j5 = jArr[i10];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j5 & 255) < 128) {
                                    i8 = i9;
                                    k0 k0Var = (k0) objArr[(i10 << 3) + i12];
                                    if (k0Var instanceof l0) {
                                        ((l0) k0Var).q(h.a(i8));
                                    }
                                    x.g.a(m0Var, k0Var, obj);
                                } else {
                                    i8 = i9;
                                }
                                j5 >>= 8;
                                i12++;
                                i9 = i8;
                            }
                            i6 = i9;
                            if (i11 != 8) {
                                break;
                            }
                        } else {
                            i6 = i9;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        i9 = i6;
                    }
                } else {
                    i6 = 2;
                }
                i7 = -1;
            }
            if (iQ == i7) {
                if (obj instanceof l0) {
                    ((l0) obj).q(h.a(i6));
                }
                x.g.a(this.f2039e, obj, obj2);
            }
        }

        private final void l(Object obj, Object obj2) {
            x.g.g(this.f2039e, obj2, obj);
            if (!(obj2 instanceof s0) || x.g.e(this.f2039e, obj2)) {
                return;
            }
            x.g.h(this.f2045k, obj2);
            this.f2046l.remove(obj2);
        }

        public final void c() {
            x.g.b(this.f2039e);
            this.f2040f.k();
            x.g.b(this.f2045k);
            this.f2046l.clear();
        }

        public final u3.l e() {
            return this.f2035a;
        }

        public final boolean f() {
            return this.f2040f.i();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void g() {
            /*
                r17 = this;
                r0 = r17
                i.n0 r1 = r0.f2041g
                u3.l r2 = r0.f2035a
                java.lang.Object[] r3 = r1.f2693b
                long[] r4 = r1.f2692a
                int r5 = r4.length
                int r5 = r5 + (-2)
                if (r5 < 0) goto L49
                r6 = 0
                r7 = r6
            L11:
                r8 = r4[r7]
                long r10 = ~r8
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L44
                int r10 = r7 - r5
                int r10 = ~r10
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L2b:
                if (r12 >= r10) goto L42
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L3e
                int r13 = r7 << 3
                int r13 = r13 + r12
                r13 = r3[r13]
                r2.i(r13)
            L3e:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L2b
            L42:
                if (r10 != r11) goto L49
            L44:
                if (r7 == r5) goto L49
                int r7 = r7 + 1
                goto L11
            L49:
                r1.m()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.g0.a.g():void");
        }

        public final void h(Object obj, u3.l lVar, u3.a aVar) {
            Object obj2 = this.f2036b;
            i.i0 i0Var = this.f2037c;
            int i5 = this.f2038d;
            this.f2036b = obj;
            this.f2037c = (i.i0) this.f2040f.e(obj);
            if (this.f2038d == -1) {
                this.f2038d = Long.hashCode(v.M().i());
            }
            t0 t0Var = this.f2043i;
            x.c cVarA = k4.a();
            try {
                cVarA.b(t0Var);
                l.f2063e.g(lVar, null, aVar);
                cVarA.p(cVarA.k() - 1);
                Object obj3 = this.f2036b;
                v3.n.b(obj3);
                d(obj3);
                this.f2036b = obj2;
                this.f2037c = i0Var;
                this.f2038d = i5;
            } catch (Throwable th) {
                cVarA.p(cVarA.k() - 1);
                throw th;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x0245  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x02a8 A[PHI: r11
          0x02a8: PHI (r11v44 boolean) = (r11v43 boolean), (r11v45 boolean) binds: [B:113:0x0280, B:121:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0402 A[PHI: r13
          0x0402: PHI (r13v8 boolean) = (r13v7 boolean), (r13v10 boolean) binds: [B:172:0x03d6, B:180:0x0400] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:185:0x0414  */
        /* JADX WARN: Removed duplicated region for block: B:219:0x04ca A[PHI: r11
          0x04ca: PHI (r11v15 boolean) = (r11v14 boolean), (r11v16 boolean) binds: [B:210:0x04a2, B:218:0x04c8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:224:0x04dc  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x04e6  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0146 A[PHI: r37
          0x0146: PHI (r37v5 boolean) = (r37v4 boolean), (r37v6 boolean) binds: [B:47:0x011a, B:56:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0233 A[PHI: r11
          0x0233: PHI (r11v55 boolean) = (r11v54 boolean), (r11v56 boolean) binds: [B:88:0x020b, B:96:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean i(java.util.Set r44) {
            /*
                Method dump skipped, instructions count: 1377
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.g0.a.i(java.util.Set):boolean");
        }

        public final void j(Object obj) {
            Object obj2 = this.f2036b;
            v3.n.b(obj2);
            int i5 = this.f2038d;
            i.i0 i0Var = this.f2037c;
            if (i0Var == null) {
                i0Var = new i.i0(0, 1, null);
                this.f2037c = i0Var;
                this.f2040f.w(obj2, i0Var);
                i3.x xVar = i3.x.f2830a;
            }
            k(obj, i5, obj2, i0Var);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m(u3.l r34) {
            /*
                Method dump skipped, instructions count: 225
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: f0.g0.a.m(u3.l):void");
        }

        public final void n(s0 s0Var) {
            long[] jArr;
            long[] jArr2;
            int i5;
            i.i0 i0Var;
            i.m0 m0Var = this.f2040f;
            int iHashCode = Long.hashCode(v.M().i());
            Object objE = this.f2039e.e(s0Var);
            if (objE == null) {
                return;
            }
            if (!(objE instanceof i.n0)) {
                i.i0 i0Var2 = (i.i0) m0Var.e(objE);
                if (i0Var2 == null) {
                    i0Var2 = new i.i0(0, 1, null);
                    m0Var.w(objE, i0Var2);
                    i3.x xVar = i3.x.f2830a;
                }
                k(s0Var, iHashCode, objE, i0Var2);
                return;
            }
            i.n0 n0Var = (i.n0) objE;
            Object[] objArr = n0Var.f2693b;
            long[] jArr3 = n0Var.f2692a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j5 = jArr3[i6];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j5 & 255) < 128) {
                            i5 = i7;
                            Object obj = objArr[(i6 << 3) + i9];
                            i.i0 i0Var3 = (i.i0) m0Var.e(obj);
                            jArr2 = jArr3;
                            if (i0Var3 == null) {
                                i0Var = new i.i0(0, 1, null);
                                m0Var.w(obj, i0Var);
                                i3.x xVar2 = i3.x.f2830a;
                            } else {
                                i0Var = i0Var3;
                            }
                            k(s0Var, iHashCode, obj, i0Var);
                        } else {
                            jArr2 = jArr3;
                            i5 = i7;
                        }
                        j5 >>= i5;
                        i9++;
                        i7 = i5;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i8 != i7) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i6 == length) {
                    return;
                }
                i6++;
                jArr3 = jArr;
            }
        }
    }

    public g0(u3.l lVar) {
        this.f2024a = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set set) {
        Object obj;
        Set setT;
        do {
            obj = this.f2025b.get();
            if (obj == null) {
                setT = set;
            } else if (obj instanceof Set) {
                setT = j3.q.n(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new i3.f();
                }
                setT = j3.q.T((Collection) obj, j3.q.e(set));
            }
        } while (!v.a0.a(this.f2025b, obj, setT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x e(g0 g0Var, Set set, l lVar) {
        g0Var.d(set);
        if (g0Var.h()) {
            g0Var.n();
        }
        return i3.x.f2830a;
    }

    private final boolean h() {
        boolean z4;
        synchronized (this.f2030g) {
            z4 = this.f2026c;
        }
        if (z4) {
            return false;
        }
        boolean z5 = false;
        while (true) {
            Set setL = l();
            if (setL == null) {
                return z5;
            }
            synchronized (this.f2030g) {
                try {
                    x.c cVar = this.f2029f;
                    Object[] objArr = cVar.f5856m;
                    int iK = cVar.k();
                    for (int i5 = 0; i5 < iK; i5++) {
                        z5 = ((a) objArr[i5]).i(setL) || z5;
                    }
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final a i(u3.l lVar) {
        Object obj;
        x.c cVar = this.f2029f;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        int i5 = 0;
        while (true) {
            if (i5 >= iK) {
                obj = null;
                break;
            }
            obj = objArr[i5];
            if (((a) obj).e() == lVar) {
                break;
            }
            i5++;
        }
        a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        v3.n.c(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar2 = new a((u3.l) v3.d0.c(lVar, 1));
        this.f2029f.b(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x k(g0 g0Var, Object obj) {
        if (!g0Var.f2032i) {
            synchronized (g0Var.f2030g) {
                a aVar = g0Var.f2033j;
                v3.n.b(aVar);
                aVar.j(obj);
                i3.x xVar = i3.x.f2830a;
            }
        }
        return i3.x.f2830a;
    }

    private final Set l() {
        Object obj;
        Object objSubList;
        Set set;
        do {
            obj = this.f2025b.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new i3.f();
                }
                List list = (List) obj;
                Set set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!v.a0.a(this.f2025b, obj, objSubList));
        return set;
    }

    private final Void m() {
        v.v.u("Unexpected notification");
        throw new i3.f();
    }

    private final void n() {
        this.f2024a.i(new u3.a() { // from class: f0.f0
            @Override // u3.a
            public final Object a() {
                return g0.o(this.f2022m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x o(g0 g0Var) {
        do {
            synchronized (g0Var.f2030g) {
                try {
                    if (!g0Var.f2026c) {
                        g0Var.f2026c = true;
                        try {
                            x.c cVar = g0Var.f2029f;
                            Object[] objArr = cVar.f5856m;
                            int iK = cVar.k();
                            for (int i5 = 0; i5 < iK; i5++) {
                                ((a) objArr[i5]).g();
                            }
                            g0Var.f2026c = false;
                        } finally {
                        }
                    }
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (g0Var.h());
        return i3.x.f2830a;
    }

    public final void f() {
        synchronized (this.f2030g) {
            try {
                x.c cVar = this.f2029f;
                Object[] objArr = cVar.f5856m;
                int iK = cVar.k();
                for (int i5 = 0; i5 < iK; i5++) {
                    ((a) objArr[i5]).c();
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(u3.l lVar) {
        synchronized (this.f2030g) {
            try {
                x.c cVar = this.f2029f;
                int iK = cVar.k();
                int i5 = 0;
                for (int i6 = 0; i6 < iK; i6++) {
                    a aVar = (a) cVar.f5856m[i6];
                    aVar.m(lVar);
                    if (!aVar.f()) {
                        i5++;
                    } else if (i5 > 0) {
                        Object[] objArr = cVar.f5856m;
                        objArr[i6 - i5] = objArr[i6];
                    }
                }
                int i7 = iK - i5;
                j3.k.o(cVar.f5856m, null, i7, iK);
                cVar.u(i7);
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Object obj, u3.l lVar, u3.a aVar) {
        a aVarI;
        synchronized (this.f2030g) {
            aVarI = i(lVar);
        }
        boolean z4 = this.f2032i;
        a aVar2 = this.f2033j;
        long j5 = this.f2034k;
        if (j5 != -1) {
            if (!(j5 == d0.t.a())) {
                o2.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j5 + "), currentThread={id=" + d0.t.a() + ", name=" + d0.t.b() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.f2032i = false;
            this.f2033j = aVarI;
            this.f2034k = d0.t.a();
            aVarI.h(obj, this.f2028e, aVar);
        } finally {
            this.f2033j = aVar2;
            this.f2032i = z4;
            this.f2034k = j5;
        }
    }

    public final void p() {
        this.f2031h = l.f2063e.h(this.f2027d);
    }

    public final void q() {
        g gVar = this.f2031h;
        if (gVar != null) {
            gVar.a();
        }
    }
}
