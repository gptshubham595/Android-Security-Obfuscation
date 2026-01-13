package v;

import c4.k;
import c4.k1;
import f0.l;
import f0.m;
import i3.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f3 extends x {
    public static final a C = new a(null);
    public static final int D = 8;
    private static final f4.s E = f4.h0.a(y.a.b());
    private static final AtomicReference F = new AtomicReference(Boolean.FALSE);
    private i.j0 A;
    private final c B;

    /* renamed from: a, reason: collision with root package name */
    private long f5217a;

    /* renamed from: b, reason: collision with root package name */
    private final v.e f5218b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f5219c;

    /* renamed from: d, reason: collision with root package name */
    private c4.k1 f5220d;

    /* renamed from: e, reason: collision with root package name */
    private Throwable f5221e;

    /* renamed from: f, reason: collision with root package name */
    private final List f5222f;

    /* renamed from: g, reason: collision with root package name */
    private List f5223g;

    /* renamed from: h, reason: collision with root package name */
    private i.n0 f5224h;

    /* renamed from: i, reason: collision with root package name */
    private final x.c f5225i;

    /* renamed from: j, reason: collision with root package name */
    private final List f5226j;

    /* renamed from: k, reason: collision with root package name */
    private final List f5227k;

    /* renamed from: l, reason: collision with root package name */
    private final i.m0 f5228l;

    /* renamed from: m, reason: collision with root package name */
    private final x1 f5229m;

    /* renamed from: n, reason: collision with root package name */
    private final i.m0 f5230n;

    /* renamed from: o, reason: collision with root package name */
    private final i.m0 f5231o;

    /* renamed from: p, reason: collision with root package name */
    private List f5232p;

    /* renamed from: q, reason: collision with root package name */
    private Set f5233q;

    /* renamed from: r, reason: collision with root package name */
    private c4.k f5234r;

    /* renamed from: s, reason: collision with root package name */
    private int f5235s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f5236t;

    /* renamed from: u, reason: collision with root package name */
    private b f5237u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f5238v;

    /* renamed from: w, reason: collision with root package name */
    private final f4.s f5239w;

    /* renamed from: x, reason: collision with root package name */
    private final d0.o f5240x;

    /* renamed from: y, reason: collision with root package name */
    private final c4.t f5241y;

    /* renamed from: z, reason: collision with root package name */
    private final m3.g f5242z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(c cVar) {
            y.f fVar;
            y.f fVarAdd;
            do {
                fVar = (y.f) f3.E.getValue();
                fVarAdd = fVar.add((Object) cVar);
                if (fVar == fVarAdd) {
                    return;
                }
            } while (!f3.E.c(fVar, fVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(c cVar) {
            y.f fVar;
            y.f fVarRemove;
            do {
                fVar = (y.f) f3.E.getValue();
                fVarRemove = fVar.remove((Object) cVar);
                if (fVar == fVarRemove) {
                    return;
                }
            } while (!f3.E.c(fVar, fVarRemove));
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f5243a;

        /* renamed from: b, reason: collision with root package name */
        private final Throwable f5244b;

        public b(boolean z4, Throwable th) {
            this.f5243a = z4;
            this.f5244b = th;
        }

        public Throwable a() {
            return this.f5244b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class c {
        public c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {

        /* renamed from: m, reason: collision with root package name */
        public static final d f5246m = new d("ShutDown", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final d f5247n = new d("ShuttingDown", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final d f5248o = new d("Inactive", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final d f5249p = new d("InactivePendingWork", 3);

        /* renamed from: q, reason: collision with root package name */
        public static final d f5250q = new d("Idle", 4);

        /* renamed from: r, reason: collision with root package name */
        public static final d f5251r = new d("PendingWork", 5);

        /* renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ d[] f5252s;

        /* renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ p3.a f5253t;

        static {
            d[] dVarArrA = a();
            f5252s = dVarArrA;
            f5253t = p3.b.a(dVarArrA);
        }

        private d(String str, int i5) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{f5246m, f5247n, f5248o, f5249p, f5250q, f5251r};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f5252s.clone();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f5254q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f5255r;

        e(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            e eVar = new e(dVar);
            eVar.f5255r = obj;
            return eVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            n3.b.e();
            if (this.f5254q != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3.q.b(obj);
            return o3.b.a(((d) this.f5255r) == d.f5246m);
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(d dVar, m3.d dVar2) {
            return ((e) o(dVar, dVar2)).r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        Object f5256q;

        /* renamed from: r, reason: collision with root package name */
        int f5257r;

        /* renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f5258s;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ u3.q f5260u;

        /* renamed from: v, reason: collision with root package name */
        final /* synthetic */ n1 f5261v;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f5262q;

            /* renamed from: r, reason: collision with root package name */
            private /* synthetic */ Object f5263r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ u3.q f5264s;

            /* renamed from: t, reason: collision with root package name */
            final /* synthetic */ n1 f5265t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u3.q qVar, n1 n1Var, m3.d dVar) {
                super(2, dVar);
                this.f5264s = qVar;
                this.f5265t = n1Var;
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                a aVar = new a(this.f5264s, this.f5265t, dVar);
                aVar.f5263r = obj;
                return aVar;
            }

            @Override // o3.a
            public final Object r(Object obj) {
                Object objE = n3.b.e();
                int i5 = this.f5262q;
                if (i5 == 0) {
                    i3.q.b(obj);
                    c4.g0 g0Var = (c4.g0) this.f5263r;
                    u3.q qVar = this.f5264s;
                    n1 n1Var = this.f5265t;
                    this.f5262q = 1;
                    if (qVar.e(g0Var, n1Var, this) == objE) {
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
            public final Object f(c4.g0 g0Var, m3.d dVar) {
                return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(u3.q qVar, n1 n1Var, m3.d dVar) {
            super(2, dVar);
            this.f5260u = qVar;
            this.f5261v = n1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final i3.x y(v.f3 r17, java.util.Set r18, f0.l r19) {
            /*
                r0 = r18
                java.lang.Object r1 = v.f3.O(r17)
                monitor-enter(r1)
                f4.s r2 = v.f3.Q(r17)     // Catch: java.lang.Throwable -> L6f
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L6f
                v.f3$d r2 = (v.f3.d) r2     // Catch: java.lang.Throwable -> L6f
                v.f3$d r3 = v.f3.d.f5250q     // Catch: java.lang.Throwable -> L6f
                int r2 = r2.compareTo(r3)     // Catch: java.lang.Throwable -> L6f
                if (r2 < 0) goto Laa
                i.n0 r2 = v.f3.N(r17)     // Catch: java.lang.Throwable -> L6f
                boolean r3 = r0 instanceof x.e     // Catch: java.lang.Throwable -> L6f
                r4 = 1
                if (r3 == 0) goto L7f
                x.e r0 = (x.e) r0     // Catch: java.lang.Throwable -> L6f
                i.y0 r0 = r0.b()     // Catch: java.lang.Throwable -> L6f
                java.lang.Object[] r3 = r0.f2693b     // Catch: java.lang.Throwable -> L6f
                long[] r0 = r0.f2692a     // Catch: java.lang.Throwable -> L6f
                int r5 = r0.length     // Catch: java.lang.Throwable -> L6f
                int r5 = r5 + (-2)
                if (r5 < 0) goto La5
                r6 = 0
                r7 = r6
            L33:
                r8 = r0[r7]     // Catch: java.lang.Throwable -> L6f
                long r10 = ~r8     // Catch: java.lang.Throwable -> L6f
                r12 = 7
                long r10 = r10 << r12
                long r10 = r10 & r8
                r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r10 = r10 & r12
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 == 0) goto L7a
                int r10 = r7 - r5
                int r10 = ~r10     // Catch: java.lang.Throwable -> L6f
                int r10 = r10 >>> 31
                r11 = 8
                int r10 = 8 - r10
                r12 = r6
            L4d:
                if (r12 >= r10) goto L78
                r13 = 255(0xff, double:1.26E-321)
                long r13 = r13 & r8
                r15 = 128(0x80, double:6.3E-322)
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 >= 0) goto L74
                int r13 = r7 << 3
                int r13 = r13 + r12
                r13 = r3[r13]     // Catch: java.lang.Throwable -> L6f
                boolean r14 = r13 instanceof f0.l0     // Catch: java.lang.Throwable -> L6f
                if (r14 == 0) goto L71
                r14 = r13
                f0.l0 r14 = (f0.l0) r14     // Catch: java.lang.Throwable -> L6f
                int r15 = f0.h.a(r4)     // Catch: java.lang.Throwable -> L6f
                boolean r14 = r14.p(r15)     // Catch: java.lang.Throwable -> L6f
                if (r14 != 0) goto L71
                goto L74
            L6f:
                r0 = move-exception
                goto Lbc
            L71:
                r2.h(r13)     // Catch: java.lang.Throwable -> L6f
            L74:
                long r8 = r8 >> r11
                int r12 = r12 + 1
                goto L4d
            L78:
                if (r10 != r11) goto La5
            L7a:
                if (r7 == r5) goto La5
                int r7 = r7 + 1
                goto L33
            L7f:
                java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L6f
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6f
            L85:
                boolean r3 = r0.hasNext()     // Catch: java.lang.Throwable -> L6f
                if (r3 == 0) goto La5
                java.lang.Object r3 = r0.next()     // Catch: java.lang.Throwable -> L6f
                boolean r5 = r3 instanceof f0.l0     // Catch: java.lang.Throwable -> L6f
                if (r5 == 0) goto La1
                r5 = r3
                f0.l0 r5 = (f0.l0) r5     // Catch: java.lang.Throwable -> L6f
                int r6 = f0.h.a(r4)     // Catch: java.lang.Throwable -> L6f
                boolean r5 = r5.p(r6)     // Catch: java.lang.Throwable -> L6f
                if (r5 != 0) goto La1
                goto L85
            La1:
                r2.h(r3)     // Catch: java.lang.Throwable -> L6f
                goto L85
            La5:
                c4.k r0 = v.f3.D(r17)     // Catch: java.lang.Throwable -> L6f
                goto Lab
            Laa:
                r0 = 0
            Lab:
                monitor-exit(r1)
                if (r0 == 0) goto Lb9
                i3.p$a r1 = i3.p.f2818m
                i3.x r1 = i3.x.f2830a
                java.lang.Object r1 = i3.p.a(r1)
                r0.v(r1)
            Lb9:
                i3.x r0 = i3.x.f2830a
                return r0
            Lbc:
                monitor-exit(r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: v.f3.f.y(v.f3, java.util.Set, f0.l):i3.x");
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            f fVar = f3.this.new f(this.f5260u, this.f5261v, dVar);
            fVar.f5258s = obj;
            return fVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.f3.f.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object f(c4.g0 g0Var, m3.d dVar) {
            return ((f) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends o3.l implements u3.q {

        /* renamed from: q, reason: collision with root package name */
        Object f5266q;

        /* renamed from: r, reason: collision with root package name */
        Object f5267r;

        /* renamed from: s, reason: collision with root package name */
        Object f5268s;

        /* renamed from: t, reason: collision with root package name */
        Object f5269t;

        /* renamed from: u, reason: collision with root package name */
        Object f5270u;

        /* renamed from: v, reason: collision with root package name */
        Object f5271v;

        /* renamed from: w, reason: collision with root package name */
        Object f5272w;

        /* renamed from: x, reason: collision with root package name */
        Object f5273x;

        /* renamed from: y, reason: collision with root package name */
        int f5274y;

        /* renamed from: z, reason: collision with root package name */
        /* synthetic */ Object f5275z;

        g(m3.d dVar) {
            super(3, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:111:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x016b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final i3.x A(v.f3 r23, i.n0 r24, i.n0 r25, java.util.List r26, java.util.List r27, i.n0 r28, java.util.List r29, i.n0 r30, java.util.Set r31, long r32) {
            /*
                Method dump skipped, instructions count: 897
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.f3.g.A(v.f3, i.n0, i.n0, java.util.List, java.util.List, i.n0, java.util.List, i.n0, java.util.Set, long):i3.x");
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static final void y(v.f3 r22, java.util.List r23, java.util.List r24, java.util.List r25, i.n0 r26, i.n0 r27, i.n0 r28, i.n0 r29) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.f3.g.y(v.f3, java.util.List, java.util.List, java.util.List, i.n0, i.n0, i.n0, i.n0):void");
        }

        private static final void z(List list, f3 f3Var) {
            list.clear();
            synchronized (f3Var.f5219c) {
                try {
                    List list2 = f3Var.f5227k;
                    int size = list2.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        list.add((r1) list2.get(i5));
                    }
                    f3Var.f5227k.clear();
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0118  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: v.f3.g.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.q
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object e(c4.g0 g0Var, n1 n1Var, m3.d dVar) {
            g gVar = f3.this.new g(dVar);
            gVar.f5275z = n1Var;
            return gVar.r(i3.x.f2830a);
        }
    }

    public f3(m3.g gVar) {
        v.e eVar = new v.e(new u3.a() { // from class: v.a3
            @Override // u3.a
            public final Object a() {
                return f3.f0(this.f5152m);
            }
        });
        this.f5218b = eVar;
        this.f5219c = new Object();
        this.f5222f = new ArrayList();
        this.f5224h = new i.n0(0, 1, null);
        this.f5225i = new x.c(new p0[16], 0);
        this.f5226j = new ArrayList();
        this.f5227k = new ArrayList();
        this.f5228l = x.b.e(null, 1, null);
        this.f5229m = new x1();
        this.f5230n = i.x0.b();
        this.f5231o = x.b.e(null, 1, null);
        this.f5239w = f4.h0.a(d.f5248o);
        this.f5240x = new d0.o();
        c4.t tVarA = c4.n1.a((c4.k1) gVar.a(c4.k1.f1445c));
        tVarA.f(new u3.l() { // from class: v.b3
            @Override // u3.l
            public final Object i(Object obj) {
                return f3.k0(this.f5173m, (Throwable) obj);
            }
        });
        this.f5241y = tVarA;
        this.f5242z = gVar.t(eVar).t(tVarA);
        this.B = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 A0(final p0 p0Var, final i.n0 n0Var) {
        Set set;
        if (p0Var.k() || p0Var.A() || ((set = this.f5233q) != null && set.contains(p0Var))) {
            return null;
        }
        f0.d dVarN = f0.l.f2063e.n(E0(p0Var), P0(p0Var, n0Var));
        try {
            f0.l lVarL = dVarN.l();
            if (n0Var != null) {
                try {
                    if (n0Var.e()) {
                        p0Var.B(new u3.a() { // from class: v.e3
                            @Override // u3.a
                            public final Object a() {
                                return f3.B0(n0Var, p0Var);
                            }
                        });
                    }
                } catch (Throwable th) {
                    dVarN.s(lVarL);
                    throw th;
                }
            }
            boolean zC = p0Var.C();
            dVarN.s(lVarL);
            if (zC) {
                return p0Var;
            }
            return null;
        } finally {
            d0(dVarN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i3.x B0(i.n0 r13, v.p0 r14) {
        /*
            java.lang.Object[] r0 = r13.f2693b
            long[] r13 = r13.f2692a
            int r1 = r13.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L43
            r2 = 0
            r3 = r2
        Lb:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L3e
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L3c
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L38
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r14.m(r9)
        L38:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L3c:
            if (r6 != r7) goto L43
        L3e:
            if (r3 == r1) goto L43
            int r3 = r3 + 1
            goto Lb
        L43:
            i3.x r13 = i3.x.f2830a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: v.f3.B0(i.n0, v.p0):i3.x");
    }

    private final void C0(Throwable th, p0 p0Var, boolean z4) throws Throwable {
        if (!((Boolean) F.get()).booleanValue() || (th instanceof j)) {
            synchronized (this.f5219c) {
                b bVar = this.f5237u;
                if (bVar != null) {
                    throw bVar.a();
                }
                this.f5237u = new b(false, th);
                i3.x xVar = i3.x.f2830a;
            }
            throw th;
        }
        synchronized (this.f5219c) {
            try {
                d0.v.a("Error was captured in composition while live edit was enabled.", th);
                this.f5226j.clear();
                this.f5225i.h();
                this.f5224h = new i.n0(0, 1, null);
                this.f5227k.clear();
                x.b.c(this.f5228l);
                this.f5230n.k();
                this.f5237u = new b(z4, th);
                if (p0Var != null) {
                    I0(p0Var);
                }
                i0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    static /* synthetic */ void D0(f3 f3Var, Throwable th, p0 p0Var, boolean z4, int i5, Object obj) throws Throwable {
        if ((i5 & 2) != 0) {
            p0Var = null;
        }
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        f3Var.C0(th, p0Var, z4);
    }

    private final u3.l E0(final p0 p0Var) {
        return new u3.l() { // from class: v.z2
            @Override // u3.l
            public final Object i(Object obj) {
                return f3.F0(p0Var, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x F0(p0 p0Var, Object obj) {
        p0Var.b(obj);
        return i3.x.f2830a;
    }

    private final Object G0(u3.q qVar, m3.d dVar) {
        Object objD = c4.g.d(this.f5218b, new f(qVar, o1.a(dVar.d()), null), dVar);
        return objD == n3.b.e() ? objD : i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H0() {
        boolean zQ0;
        j3.q.k();
        synchronized (this.f5219c) {
            if (this.f5224h.d()) {
                return q0();
            }
            List listV0 = v0();
            Set setA = x.f.a(this.f5224h);
            this.f5224h = new i.n0(0, 1, null);
            try {
                int size = listV0.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((p0) listV0.get(i5)).D(setA);
                    if (((d) this.f5239w.getValue()).compareTo(d.f5247n) <= 0) {
                        break;
                    }
                }
                synchronized (this.f5219c) {
                    if (i0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zQ0 = q0();
                }
                return zQ0;
            } catch (Throwable th) {
                synchronized (this.f5219c) {
                    this.f5224h.j(setA);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(p0 p0Var) {
        List arrayList = this.f5232p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f5232p = arrayList;
        }
        if (!arrayList.contains(p0Var)) {
            arrayList.add(p0Var);
        }
        L0(p0Var);
    }

    private final void J0(p0 p0Var) {
        i.j0 j0Var = this.A;
        if (j0Var != null) {
            Object[] objArr = j0Var.f2643a;
            int i5 = j0Var.f2644b;
            for (int i6 = 0; i6 < i5; i6++) {
                e.b.a(objArr[i6]);
                if (p0Var instanceof h0.r) {
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(c4.k1 k1Var) {
        synchronized (this.f5219c) {
            Throwable th = this.f5221e;
            if (th != null) {
                throw th;
            }
            if (((d) this.f5239w.getValue()).compareTo(d.f5247n) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.f5220d != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.f5220d = k1Var;
            i0();
        }
    }

    private final void L0(p0 p0Var) {
        if (this.f5222f.remove(p0Var)) {
            this.f5223g = null;
            O0(p0Var);
        }
    }

    private final void O0(p0 p0Var) {
        i.j0 j0Var = this.A;
        if (j0Var != null) {
            Object[] objArr = j0Var.f2643a;
            int i5 = j0Var.f2644b;
            for (int i6 = 0; i6 < i5; i6++) {
                e.b.a(objArr[i6]);
                if (p0Var instanceof h0.r) {
                    throw null;
                }
            }
        }
    }

    private final u3.l P0(final p0 p0Var, final i.n0 n0Var) {
        return new u3.l() { // from class: v.c3
            @Override // u3.l
            public final Object i(Object obj) {
                return f3.Q0(p0Var, n0Var, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x Q0(p0 p0Var, i.n0 n0Var, Object obj) {
        p0Var.m(obj);
        if (n0Var != null) {
            n0Var.h(obj);
        }
        return i3.x.f2830a;
    }

    private final void c0(p0 p0Var) {
        this.f5222f.add(p0Var);
        this.f5223g = null;
    }

    private final void d0(f0.d dVar) {
        try {
            if (dVar.C() instanceof m.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            dVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object e0(m3.d dVar) {
        c4.l lVar;
        if (r0()) {
            return i3.x.f2830a;
        }
        c4.l lVar2 = new c4.l(n3.b.c(dVar), 1);
        lVar2.B();
        synchronized (this.f5219c) {
            if (r0()) {
                lVar = lVar2;
            } else {
                this.f5234r = lVar2;
                lVar = null;
            }
        }
        if (lVar != null) {
            p.a aVar = i3.p.f2818m;
            lVar.v(i3.p.a(i3.x.f2830a));
        }
        Object objT = lVar2.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x f0(f3 f3Var) {
        c4.k kVarI0;
        synchronized (f3Var.f5219c) {
            kVarI0 = f3Var.i0();
            if (((d) f3Var.f5239w.getValue()).compareTo(d.f5247n) <= 0) {
                throw c4.b1.a("Recomposer shutdown; frame clock awaiter will never resume", f3Var.f5221e);
            }
        }
        if (kVarI0 != null) {
            p.a aVar = i3.p.f2818m;
            kVarI0.v(i3.p.a(i3.x.f2830a));
        }
        return i3.x.f2830a;
    }

    private final void h0() {
        Iterator it = v0().iterator();
        while (it.hasNext()) {
            O0((p0) it.next());
        }
        this.f5222f.clear();
        this.f5223g = j3.q.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c4.k i0() {
        d dVar;
        if (((d) this.f5239w.getValue()).compareTo(d.f5247n) <= 0) {
            h0();
            this.f5224h = new i.n0(0, 1, null);
            this.f5225i.h();
            this.f5226j.clear();
            this.f5227k.clear();
            this.f5232p = null;
            c4.k kVar = this.f5234r;
            if (kVar != null) {
                k.a.a(kVar, null, 1, null);
            }
            this.f5234r = null;
            this.f5237u = null;
            return null;
        }
        if (this.f5237u != null) {
            dVar = d.f5248o;
        } else if (this.f5220d == null) {
            this.f5224h = new i.n0(0, 1, null);
            this.f5225i.h();
            dVar = p0() ? d.f5249p : d.f5248o;
        } else {
            dVar = (this.f5225i.k() == 0 && !this.f5224h.e() && this.f5226j.isEmpty() && this.f5227k.isEmpty() && this.f5235s <= 0 && !p0() && !x.b.j(this.f5228l)) ? d.f5250q : d.f5251r;
        }
        this.f5239w.setValue(dVar);
        if (dVar != d.f5251r) {
            return null;
        }
        c4.k kVar2 = this.f5234r;
        this.f5234r = null;
        return kVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0() {
        int i5;
        i.r0 r0VarB;
        synchronized (this.f5219c) {
            try {
                if (x.b.j(this.f5228l)) {
                    i.r0 r0VarP = x.b.p(this.f5228l);
                    x.b.c(this.f5228l);
                    this.f5229m.b();
                    x.b.c(this.f5231o);
                    i.j0 j0Var = new i.j0(r0VarP.d());
                    Object[] objArr = r0VarP.f2643a;
                    int i6 = r0VarP.f2644b;
                    for (int i7 = 0; i7 < i6; i7++) {
                        r1 r1Var = (r1) objArr[i7];
                        j0Var.k(i3.t.a(r1Var, this.f5230n.e(r1Var)));
                    }
                    this.f5230n.k();
                    r0VarB = j0Var;
                } else {
                    r0VarB = i.s0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object[] objArr2 = r0VarB.f2643a;
        int i8 = r0VarB.f2644b;
        for (i5 = 0; i5 < i8; i5++) {
            i3.n nVar = (i3.n) objArr2[i5];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x k0(final f3 f3Var, final Throwable th) {
        c4.k kVar;
        c4.k kVar2;
        CancellationException cancellationExceptionA = c4.b1.a("Recomposer effect job completed", th);
        synchronized (f3Var.f5219c) {
            try {
                c4.k1 k1Var = f3Var.f5220d;
                kVar = null;
                if (k1Var != null) {
                    f3Var.f5239w.setValue(d.f5247n);
                    if (f3Var.f5236t) {
                        kVar2 = f3Var.f5234r;
                        if (kVar2 != null) {
                        }
                        f3Var.f5234r = null;
                        k1Var.f(new u3.l() { // from class: v.d3
                            @Override // u3.l
                            public final Object i(Object obj) {
                                return f3.l0(this.f5186m, th, (Throwable) obj);
                            }
                        });
                        kVar = kVar2;
                    } else {
                        k1Var.c(cancellationExceptionA);
                    }
                    kVar2 = null;
                    f3Var.f5234r = null;
                    k1Var.f(new u3.l() { // from class: v.d3
                        @Override // u3.l
                        public final Object i(Object obj) {
                            return f3.l0(this.f5186m, th, (Throwable) obj);
                        }
                    });
                    kVar = kVar2;
                } else {
                    f3Var.f5221e = cancellationExceptionA;
                    f3Var.f5239w.setValue(d.f5246m);
                    i3.x xVar = i3.x.f2830a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (kVar != null) {
            p.a aVar = i3.p.f2818m;
            kVar.v(i3.p.a(i3.x.f2830a));
        }
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x l0(f3 f3Var, Throwable th, Throwable th2) {
        synchronized (f3Var.f5219c) {
            if (th == null) {
                th = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        i3.c.a(th, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            f3Var.f5221e = th;
            f3Var.f5239w.setValue(d.f5246m);
        }
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0() {
        boolean zP0;
        synchronized (this.f5219c) {
            zP0 = p0();
        }
        return zP0;
    }

    private final boolean p0() {
        return !this.f5238v && this.f5218b.C();
    }

    private final boolean q0() {
        return this.f5225i.k() != 0 || p0() || x.b.j(this.f5228l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r0() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f5219c
            monitor-enter(r0)
            i.n0 r1 = r2.f5224h     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.e()     // Catch: java.lang.Throwable -> L1d
            if (r1 != 0) goto L1f
            x.c r1 = r2.f5225i     // Catch: java.lang.Throwable -> L1d
            int r1 = r1.k()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L14
            goto L1f
        L14:
            boolean r1 = r2.p0()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1b
            goto L1f
        L1b:
            r1 = 0
            goto L20
        L1d:
            r1 = move-exception
            goto L22
        L1f:
            r1 = 1
        L20:
            monitor-exit(r0)
            return r1
        L22:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v.f3.r0():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s0() {
        boolean z4;
        synchronized (this.f5219c) {
            z4 = this.f5236t;
        }
        if (!z4) {
            return true;
        }
        Iterator it = this.f5241y.k().iterator();
        while (it.hasNext()) {
            if (((c4.k1) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List u0() {
        List listV0;
        synchronized (this.f5219c) {
            listV0 = v0();
        }
        return listV0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List v0() {
        List list = this.f5223g;
        if (list != null) {
            return list;
        }
        List list2 = this.f5222f;
        List listK = list2.isEmpty() ? j3.q.k() : new ArrayList(list2);
        this.f5223g = listK;
        return listK;
    }

    private final void x0(p0 p0Var) {
        synchronized (this.f5219c) {
            List list = this.f5227k;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (v3.n.a(((r1) list.get(i5)).b(), p0Var)) {
                    i3.x xVar = i3.x.f2830a;
                    ArrayList arrayList = new ArrayList();
                    y0(arrayList, this, p0Var);
                    while (!arrayList.isEmpty()) {
                        z0(arrayList, null);
                        y0(arrayList, this, p0Var);
                    }
                    return;
                }
            }
        }
    }

    private static final void y0(List list, f3 f3Var, p0 p0Var) {
        list.clear();
        synchronized (f3Var.f5219c) {
            try {
                Iterator it = f3Var.f5227k.iterator();
                while (it.hasNext()) {
                    r1 r1Var = (r1) it.next();
                    if (v3.n.a(r1Var.b(), p0Var)) {
                        list.add(r1Var);
                        it.remove();
                    }
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0125, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012a, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0136, code lost:
    
        if (((i3.n) r10.get(r4)).d() == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0138, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013b, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0149, code lost:
    
        if (r9 >= r4) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014b, code lost:
    
        r11 = (i3.n) r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0155, code lost:
    
        if (r11.d() != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0157, code lost:
    
        r11 = (v.r1) r11.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0160, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0161, code lost:
    
        if (r11 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0163, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0166, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0169, code lost:
    
        r4 = r16.f5219c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016b, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016c, code lost:
    
        j3.q.u(r16.f5227k, r3);
        r3 = i3.x.f2830a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0173, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0174, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0182, code lost:
    
        if (r9 >= r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0184, code lost:
    
        r11 = r10.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018f, code lost:
    
        if (((i3.n) r11).d() == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0191, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0194, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0197, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List z0(java.util.List r17, i.n0 r18) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.f3.z0(java.util.List, i.n0):java.util.List");
    }

    public final void M0() {
        c4.k kVarI0;
        synchronized (this.f5219c) {
            if (this.f5238v) {
                this.f5238v = false;
                kVarI0 = i0();
            } else {
                kVarI0 = null;
            }
        }
        if (kVarI0 != null) {
            p.a aVar = i3.p.f2818m;
            kVarI0.v(i3.p.a(i3.x.f2830a));
        }
    }

    public final Object N0(m3.d dVar) {
        Object objG0 = G0(new g(null), dVar);
        return objG0 == n3.b.e() ? objG0 : i3.x.f2830a;
    }

    @Override // v.x
    public void a(p0 p0Var, u3.p pVar) throws Throwable {
        Throwable th;
        boolean z4;
        f3 f3Var;
        Throwable th2;
        boolean zK = p0Var.k();
        synchronized (this.f5219c) {
            try {
                d dVar = (d) this.f5239w.getValue();
                d dVar2 = d.f5247n;
                if (dVar.compareTo(dVar2) > 0) {
                    try {
                        boolean zContains = v0().contains(p0Var);
                        z4 = !zContains;
                        if (!zContains) {
                            J0(p0Var);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } else {
                    z4 = true;
                }
                try {
                    l.a aVar = f0.l.f2063e;
                    f0.d dVarN = aVar.n(E0(p0Var), P0(p0Var, null));
                    try {
                        f0.l lVarL = dVarN.l();
                        try {
                            p0Var.c(pVar);
                            i3.x xVar = i3.x.f2830a;
                            dVarN.s(lVarL);
                            d0(dVarN);
                            synchronized (this.f5219c) {
                                try {
                                    if (((d) this.f5239w.getValue()).compareTo(dVar2) > 0) {
                                        try {
                                            if (!v0().contains(p0Var)) {
                                                c0(p0Var);
                                            }
                                        } catch (Throwable th4) {
                                            th2 = th4;
                                            throw th2;
                                        }
                                    } else {
                                        O0(p0Var);
                                    }
                                    if (!zK) {
                                        aVar.f();
                                    }
                                    try {
                                        x0(p0Var);
                                        try {
                                            p0Var.h();
                                            p0Var.v();
                                            if (zK) {
                                                return;
                                            }
                                            aVar.f();
                                        } catch (Throwable th5) {
                                            D0(this, th5, null, false, 6, null);
                                        }
                                    } catch (Throwable th6) {
                                        C0(th6, p0Var, true);
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            }
                        } catch (Throwable th8) {
                            f3Var = this;
                            try {
                                dVarN.s(lVarL);
                                throw th8;
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th10 = th;
                                try {
                                    d0(dVarN);
                                    throw th10;
                                } catch (Throwable th11) {
                                    th = th11;
                                    Throwable th12 = th;
                                    if (z4) {
                                        synchronized (f3Var.f5219c) {
                                            O0(p0Var);
                                            i3.x xVar2 = i3.x.f2830a;
                                        }
                                    }
                                    C0(th12, p0Var, true);
                                }
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        f3Var = this;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    f3Var = this;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        }
    }

    @Override // v.x
    public i.y0 b(p0 p0Var, s3 s3Var, u3.p pVar) {
        try {
            s3 s3VarP = p0Var.p(s3Var);
            try {
                a(p0Var, pVar);
                i.y0 y0VarA = (i.n0) this.f5240x.a();
                if (y0VarA == null) {
                    y0VarA = i.z0.a();
                }
                return y0VarA;
            } finally {
                p0Var.p(s3VarP);
            }
        } finally {
            this.f5240x.b(null);
        }
    }

    @Override // v.x
    public boolean d() {
        return ((Boolean) F.get()).booleanValue();
    }

    @Override // v.x
    public boolean e() {
        return false;
    }

    @Override // v.x
    public boolean f() {
        return v.B();
    }

    @Override // v.x
    public long g() {
        return 1000;
    }

    public final void g0() {
        synchronized (this.f5219c) {
            try {
                if (((d) this.f5239w.getValue()).compareTo(d.f5250q) >= 0) {
                    this.f5239w.setValue(d.f5247n);
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
        k1.a.a(this.f5241y, null, 1, null);
    }

    @Override // v.x
    public w h() {
        return null;
    }

    @Override // v.x
    public m3.g j() {
        return this.f5242z;
    }

    @Override // v.x
    public void l(r1 r1Var) {
        c4.k kVarI0;
        synchronized (this.f5219c) {
            this.f5227k.add(r1Var);
            kVarI0 = i0();
        }
        if (kVarI0 != null) {
            p.a aVar = i3.p.f2818m;
            kVarI0.v(i3.p.a(i3.x.f2830a));
        }
    }

    @Override // v.x
    public void m(p0 p0Var) {
        c4.k kVarI0;
        synchronized (this.f5219c) {
            if (this.f5225i.i(p0Var)) {
                kVarI0 = null;
            } else {
                this.f5225i.b(p0Var);
                kVarI0 = i0();
            }
        }
        if (kVarI0 != null) {
            p.a aVar = i3.p.f2818m;
            kVarI0.v(i3.p.a(i3.x.f2830a));
        }
    }

    public final long m0() {
        return this.f5217a;
    }

    @Override // v.x
    public q1 n(r1 r1Var) {
        q1 q1Var;
        synchronized (this.f5219c) {
            q1Var = (q1) this.f5230n.t(r1Var);
        }
        return q1Var;
    }

    public final f4.f0 n0() {
        return this.f5239w;
    }

    @Override // v.x
    public i.y0 o(p0 p0Var, s3 s3Var, i.y0 y0Var) {
        try {
            H0();
            p0Var.D(x.f.a(y0Var));
            s3 s3VarP = p0Var.p(s3Var);
            try {
                p0 p0VarA0 = A0(p0Var, null);
                if (p0VarA0 != null) {
                    x0(p0Var);
                    p0VarA0.h();
                    p0VarA0.v();
                }
                i.y0 y0VarA = (i.n0) this.f5240x.a();
                if (y0VarA == null) {
                    y0VarA = i.z0.a();
                }
                return y0VarA;
            } finally {
                p0Var.p(s3VarP);
            }
        } finally {
            this.f5240x.b(null);
        }
    }

    @Override // v.x
    public void r(w2 w2Var) {
        i.n0 n0VarB = (i.n0) this.f5240x.a();
        if (n0VarB == null) {
            n0VarB = i.z0.b();
            this.f5240x.b(n0VarB);
        }
        n0VarB.h(w2Var);
    }

    @Override // v.x
    public void s(p0 p0Var) {
        synchronized (this.f5219c) {
            try {
                Set linkedHashSet = this.f5233q;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f5233q = linkedHashSet;
                }
                linkedHashSet.add(p0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object t0(m3.d dVar) {
        Object objJ = f4.e.j(n0(), new e(null), dVar);
        return objJ == n3.b.e() ? objJ : i3.x.f2830a;
    }

    @Override // v.x
    public void v(p0 p0Var) {
        synchronized (this.f5219c) {
            L0(p0Var);
            this.f5225i.n(p0Var);
            this.f5226j.remove(p0Var);
            i3.x xVar = i3.x.f2830a;
        }
    }

    public final void w0() {
        synchronized (this.f5219c) {
            this.f5238v = true;
            i3.x xVar = i3.x.f2830a;
        }
    }

    @Override // v.x
    public void p(Set set) {
    }
}
