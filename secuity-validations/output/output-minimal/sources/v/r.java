package v;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import v.n2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r implements l {
    private boolean A;
    private int C;
    private int D;
    private boolean E;
    private final c F;
    private final ArrayList G;
    private boolean H;
    private boolean I;
    private t3 J;
    private u3 K;
    private x3 L;
    private boolean M;
    private n2 N;
    private w.a O;
    private final w.b P;
    private v.b Q;
    private w.c R;
    private s3 S;
    private final h0.h T;
    private final m3.g U;
    private boolean V;
    private long W;
    private h0.e X;

    /* renamed from: b, reason: collision with root package name */
    private final v.d f5414b;

    /* renamed from: c, reason: collision with root package name */
    private final x f5415c;

    /* renamed from: d, reason: collision with root package name */
    private final u3 f5416d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f5417e;

    /* renamed from: f, reason: collision with root package name */
    private w.a f5418f;

    /* renamed from: g, reason: collision with root package name */
    private w.a f5419g;

    /* renamed from: h, reason: collision with root package name */
    private final k0 f5420h;

    /* renamed from: i, reason: collision with root package name */
    private final b0 f5421i;

    /* renamed from: k, reason: collision with root package name */
    private m2 f5423k;

    /* renamed from: l, reason: collision with root package name */
    private int f5424l;

    /* renamed from: m, reason: collision with root package name */
    private int f5425m;

    /* renamed from: n, reason: collision with root package name */
    private int f5426n;

    /* renamed from: p, reason: collision with root package name */
    private int[] f5428p;

    /* renamed from: q, reason: collision with root package name */
    private i.b0 f5429q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f5430r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f5431s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f5432t;

    /* renamed from: x, reason: collision with root package name */
    private i.d0 f5436x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f5437y;

    /* renamed from: j, reason: collision with root package name */
    private final ArrayList f5422j = s4.c(null, 1, null);

    /* renamed from: o, reason: collision with root package name */
    private final e1 f5427o = new e1();

    /* renamed from: u, reason: collision with root package name */
    private final List f5433u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    private final e1 f5434v = new e1();

    /* renamed from: w, reason: collision with root package name */
    private n2 f5435w = d0.k.a();

    /* renamed from: z, reason: collision with root package name */
    private final e1 f5438z = new e1();
    private int B = -1;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public final class b extends x {

        /* renamed from: a, reason: collision with root package name */
        private final long f5440a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f5441b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f5442c;

        /* renamed from: d, reason: collision with root package name */
        private final k0 f5443d;

        /* renamed from: e, reason: collision with root package name */
        private Set f5444e;

        /* renamed from: f, reason: collision with root package name */
        private final Set f5445f = new LinkedHashSet();

        /* renamed from: g, reason: collision with root package name */
        private final v1 f5446g = k4.d(d0.k.a(), k4.g());

        public b(long j5, boolean z4, boolean z5, k0 k0Var) {
            this.f5440a = j5;
            this.f5441b = z4;
            this.f5442c = z5;
            this.f5443d = k0Var;
        }

        private final n2 y() {
            return (n2) this.f5446g.getValue();
        }

        private final void z(n2 n2Var) {
            this.f5446g.setValue(n2Var);
        }

        public final void A(n2 n2Var) {
            z(n2Var);
        }

        @Override // v.x
        public void a(p0 p0Var, u3.p pVar) {
            r.this.f5415c.a(p0Var, pVar);
        }

        @Override // v.x
        public i.y0 b(p0 p0Var, s3 s3Var, u3.p pVar) {
            return r.this.f5415c.b(p0Var, s3Var, pVar);
        }

        @Override // v.x
        public void c() {
            r.this.C--;
        }

        @Override // v.x
        public boolean d() {
            return r.this.f5415c.d();
        }

        @Override // v.x
        public boolean e() {
            return this.f5441b;
        }

        @Override // v.x
        public boolean f() {
            return this.f5442c;
        }

        @Override // v.x
        public long g() {
            return this.f5440a;
        }

        @Override // v.x
        public w h() {
            return r.this.F0();
        }

        @Override // v.x
        public n2 i() {
            return y();
        }

        @Override // v.x
        public m3.g j() {
            return r.this.f5415c.j();
        }

        @Override // v.x
        public k0 k() {
            return this.f5443d;
        }

        @Override // v.x
        public void l(r1 r1Var) {
            r.this.f5415c.l(r1Var);
        }

        @Override // v.x
        public void m(p0 p0Var) {
            r.this.f5415c.m(r.this.F0());
            r.this.f5415c.m(p0Var);
        }

        @Override // v.x
        public q1 n(r1 r1Var) {
            return r.this.f5415c.n(r1Var);
        }

        @Override // v.x
        public i.y0 o(p0 p0Var, s3 s3Var, i.y0 y0Var) {
            return r.this.f5415c.o(p0Var, s3Var, y0Var);
        }

        @Override // v.x
        public void p(Set set) {
            Set hashSet = this.f5444e;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.f5444e = hashSet;
            }
            hashSet.add(set);
        }

        @Override // v.x
        public void q(l lVar) {
            v3.n.c(lVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.q((r) lVar);
            this.f5445f.add(lVar);
        }

        @Override // v.x
        public void r(w2 w2Var) {
            r.this.f5415c.r(w2Var);
        }

        @Override // v.x
        public void s(p0 p0Var) {
            r.this.f5415c.s(p0Var);
        }

        @Override // v.x
        public void t() {
            r.this.C++;
        }

        @Override // v.x
        public void u(l lVar) {
            Set<Set> set = this.f5444e;
            if (set != null) {
                for (Set set2 : set) {
                    v3.n.c(lVar, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((r) lVar).f5416d);
                }
            }
            v3.d0.a(this.f5445f).remove(lVar);
        }

        @Override // v.x
        public void v(p0 p0Var) {
            r.this.f5415c.v(p0Var);
        }

        public final void w() {
            if (this.f5445f.isEmpty()) {
                return;
            }
            Set set = this.f5444e;
            if (set != null) {
                for (r rVar : this.f5445f) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(rVar.f5416d);
                    }
                }
            }
            this.f5445f.clear();
        }

        public final Set x() {
            return this.f5445f;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c implements t0 {
        c() {
        }

        @Override // v.t0
        public void a(s0 s0Var) {
            r.this.C--;
        }

        @Override // v.t0
        public void b(s0 s0Var) {
            r.this.C++;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d implements u3.p {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f5449m;

        d(p1 p1Var, Object obj) {
            this.f5449m = obj;
        }

        public final void c(l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
            } else {
                if (v.L()) {
                    v.U(316014703, i5, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3477)");
                }
                throw null;
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public r(v.d dVar, x xVar, u3 u3Var, Set set, w.a aVar, w.a aVar2, k0 k0Var, b0 b0Var) {
        this.f5414b = dVar;
        this.f5415c = xVar;
        this.f5416d = u3Var;
        this.f5417e = set;
        this.f5418f = aVar;
        this.f5419g = aVar2;
        this.f5420h = k0Var;
        this.f5421i = b0Var;
        this.E = xVar.f() || xVar.d();
        this.F = new c();
        this.G = s4.c(null, 1, null);
        t3 t3VarW = u3Var.w();
        t3VarW.d();
        this.J = t3VarW;
        u3 u3Var2 = new u3();
        if (xVar.f()) {
            u3Var2.j();
        }
        if (xVar.d()) {
            u3Var2.i();
        }
        this.K = u3Var2;
        x3 x3VarX = u3Var2.x();
        x3VarX.J(true);
        this.L = x3VarX;
        this.P = new w.b(this, this.f5418f);
        t3 t3VarW2 = this.K.w();
        try {
            v.b bVarA = t3VarW2.a(0);
            t3VarW2.d();
            this.Q = bVarA;
            this.R = new w.c();
            this.T = new h0.h(this);
            m3.g gVarJ = xVar.j();
            m3.g gVarI0 = I0();
            this.U = gVarJ.t(gVarI0 == null ? m3.h.f3540m : gVarI0);
        } catch (Throwable th) {
            t3VarW2.d();
            throw th;
        }
    }

    private final void A0(int i5, boolean z4) {
        m2 m2Var = (m2) s4.i(this.f5422j);
        if (m2Var != null && !z4) {
            m2Var.l(m2Var.a() + 1);
        }
        this.f5423k = m2Var;
        this.f5424l = this.f5427o.g() + i5;
        this.f5426n = this.f5427o.g();
        this.f5425m = this.f5427o.g() + i5;
    }

    private final u3.l B0(w2 w2Var) {
        this.f5420h.a();
        return w2Var.f(this.D);
    }

    private final void C0() {
        this.P.n();
        if (!s4.e(this.f5422j)) {
            v.t("Start/end imbalance");
        }
        f0();
    }

    private final void D0() {
        u3 u3Var = new u3();
        if (this.E) {
            u3Var.j();
        }
        if (this.f5415c.d()) {
            u3Var.i();
        }
        this.K = u3Var;
        x3 x3VarX = u3Var.x();
        x3VarX.J(true);
        this.L = x3VarX;
    }

    private final void D1(int i5, int i6) {
        if (I1(i5) != i6) {
            if (i5 < 0) {
                i.b0 b0Var = this.f5429q;
                if (b0Var == null) {
                    b0Var = new i.b0(0, 1, null);
                    this.f5429q = b0Var;
                }
                b0Var.r(i5, i6);
                return;
            }
            int[] iArr = this.f5428p;
            if (iArr == null) {
                int[] iArr2 = new int[this.J.x()];
                j3.k.p(iArr2, -1, 0, 0, 6, null);
                this.f5428p = iArr2;
                iArr = iArr2;
            }
            iArr[i5] = i6;
        }
    }

    private final void E1(int i5, int i6) {
        int iI1 = I1(i5);
        if (iI1 != i6) {
            int i7 = i6 - iI1;
            int iD = s4.d(this.f5422j) - 1;
            while (i5 != -1) {
                int iI12 = I1(i5) + i7;
                D1(i5, iI12);
                int i8 = iD;
                while (true) {
                    if (-1 < i8) {
                        m2 m2Var = (m2) s4.h(this.f5422j, i8);
                        if (m2Var != null && m2Var.n(i5, iI12)) {
                            iD = i8 - 1;
                            break;
                        }
                        i8--;
                    } else {
                        break;
                    }
                }
                if (i5 < 0) {
                    i5 = this.J.u();
                } else if (this.J.K(i5)) {
                    return;
                } else {
                    i5 = this.J.Q(i5);
                }
            }
        }
    }

    private final n2 F1(n2 n2Var, n2 n2Var2) {
        n2.a aVarBuilder = n2Var.builder();
        aVarBuilder.putAll(n2Var2);
        n2 n2VarI = aVarBuilder.i();
        v1(204, v.G());
        G1(n2VarI);
        G1(n2Var2);
        t0();
        return n2VarI;
    }

    private final void G1(Object obj) {
        U0();
        H1(obj);
    }

    private final int I1(int i5) {
        int i6;
        if (i5 >= 0) {
            int[] iArr = this.f5428p;
            return (iArr == null || (i6 = iArr[i5]) < 0) ? this.J.O(i5) : i6;
        }
        i.b0 b0Var = this.f5429q;
        if (b0Var == null || !b0Var.a(i5)) {
            return 0;
        }
        return b0Var.c(i5);
    }

    private final Object J0(t3 t3Var) {
        return t3Var.M(t3Var.u());
    }

    private final void J1() {
        if (!this.f5432t) {
            v.t("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.f5432t = false;
    }

    private final void K1() {
        if (this.f5432t) {
            v.t("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    private final int L0(t3 t3Var, int i5) {
        Object objA;
        if (!t3Var.H(i5)) {
            int iD = t3Var.D(i5);
            return (iD != 207 || (objA = t3Var.A(i5)) == null || v3.n.a(objA, l.f5366a.a())) ? iD : objA.hashCode();
        }
        Object objE = t3Var.E(i5);
        if (objE != null) {
            return objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
        }
        return 0;
    }

    private final void M0(List list) throws Throwable {
        w.b bVar;
        w.a aVar;
        w.b bVar2;
        w.a aVar2;
        t3 t3Var;
        i.d0 d0Var;
        w.b bVar3;
        w.a aVar3;
        w.b bVar4;
        int i5;
        boolean zP;
        int i6;
        w.b bVar5 = this.P;
        w.a aVar4 = this.f5419g;
        w.a aVarO = bVar5.o();
        try {
            bVar5.T(aVar4);
            this.P.R();
            int size = list.size();
            int i7 = 0;
            int i8 = 0;
            while (i8 < size) {
                try {
                    i3.n nVar = (i3.n) list.get(i8);
                    final r1 r1Var = (r1) nVar.a();
                    r1 r1Var2 = (r1) nVar.b();
                    v.b bVarA = r1Var.a();
                    int iC = r1Var.g().c(bVarA);
                    d0.h hVar = new d0.h(i7, 1, null);
                    this.P.e(hVar, bVarA);
                    if (r1Var2 == null) {
                        if (v3.n.a(r1Var.g(), this.K)) {
                            j0();
                        }
                        final t3 t3VarW = r1Var.g().w();
                        try {
                            t3VarW.R(iC);
                            this.P.z(iC);
                            final w.a aVar5 = new w.a();
                            d1(this, null, null, null, null, new u3.a() { // from class: v.m
                                @Override // u3.a
                                public final Object a() {
                                    return r.N0(this.f5381m, aVar5, t3VarW, r1Var);
                                }
                            }, 15, null);
                            this.P.s(aVar5, hVar);
                            i3.x xVar = i3.x.f2830a;
                            t3VarW.d();
                            i6 = size;
                            bVar2 = bVar5;
                            aVar2 = aVarO;
                            i5 = i8;
                        } finally {
                        }
                    } else {
                        q1 q1VarN = this.f5415c.n(r1Var2);
                        u3 u3VarG = r1Var2.g();
                        v.b bVarA2 = r1Var2.a();
                        List listR = v.r(u3VarG, bVarA2);
                        if (!listR.isEmpty()) {
                            this.P.b(listR, hVar);
                            if (v3.n.a(r1Var.g(), this.f5416d)) {
                                int iC2 = this.f5416d.c(bVarA);
                                D1(iC2, I1(iC2) + listR.size());
                            }
                        }
                        this.P.c(q1VarN, this.f5415c, r1Var2, r1Var);
                        t3 t3VarW2 = u3VarG.w();
                        try {
                            t3 t3Var2 = this.J;
                            int[] iArr = this.f5428p;
                            i.d0 d0Var2 = this.f5436x;
                            this.f5428p = null;
                            this.f5436x = null;
                            try {
                                this.J = t3VarW2;
                                int iC3 = u3VarG.c(bVarA2);
                                t3VarW2.R(iC3);
                                this.P.z(iC3);
                                w.a aVar6 = new w.a();
                                w.b bVar6 = this.P;
                                w.a aVarO2 = bVar6.o();
                                try {
                                    bVar6.T(aVar6);
                                    t3Var = t3VarW2;
                                } catch (Throwable th) {
                                    th = th;
                                    d0Var = d0Var2;
                                    t3Var = t3VarW2;
                                }
                                try {
                                    bVar4 = this.P;
                                    i5 = i8;
                                    zP = bVar4.p();
                                    i6 = size;
                                    try {
                                        bVar4.U(false);
                                        r1Var2.h();
                                        try {
                                            d0Var = d0Var2;
                                            bVar2 = bVar5;
                                            aVar2 = aVarO;
                                            aVar3 = aVarO2;
                                            bVar3 = bVar6;
                                            try {
                                                c1(r1Var2.b(), r1Var.b(), Integer.valueOf(t3Var.k()), r1Var2.d(), new u3.a() { // from class: v.n
                                                    @Override // u3.a
                                                    public final Object a() {
                                                        return r.O0(this.f5392m, r1Var);
                                                    }
                                                });
                                            } catch (Throwable th2) {
                                                th = th2;
                                                bVar4.U(zP);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            d0Var = d0Var2;
                                            aVar3 = aVarO2;
                                            bVar3 = bVar6;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        d0Var = d0Var2;
                                        bVar3 = bVar6;
                                        aVar3 = aVarO2;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    d0Var = d0Var2;
                                    bVar3 = bVar6;
                                    aVar3 = aVarO2;
                                    bVar3.T(aVar3);
                                    throw th;
                                }
                                try {
                                    bVar4.U(zP);
                                    try {
                                        bVar3.T(aVar3);
                                        this.P.s(aVar6, hVar);
                                        i3.x xVar2 = i3.x.f2830a;
                                        try {
                                            this.J = t3Var2;
                                            this.f5428p = iArr;
                                            this.f5436x = d0Var;
                                            try {
                                                t3Var.d();
                                            } catch (Throwable th6) {
                                                th = th6;
                                                bVar = bVar2;
                                                aVar = aVar2;
                                                bVar.T(aVar);
                                                throw th;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            t3Var.d();
                                            throw th;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        this.J = t3Var2;
                                        this.f5428p = iArr;
                                        this.f5436x = d0Var;
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    bVar3.T(aVar3);
                                    throw th;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                d0Var = d0Var2;
                                t3Var = t3VarW2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            t3Var = t3VarW2;
                        }
                    }
                    this.P.W();
                    i8 = i5 + 1;
                    size = i6;
                    bVar5 = bVar2;
                    aVarO = aVar2;
                    i7 = 0;
                } catch (Throwable th12) {
                    th = th12;
                    bVar2 = bVar5;
                    aVar2 = aVarO;
                }
            }
            w.b bVar7 = bVar5;
            w.a aVar7 = aVarO;
            this.P.h();
            this.P.z(0);
            bVar7.T(aVar7);
        } catch (Throwable th13) {
            th = th13;
            bVar = bVar5;
            aVar = aVarO;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x N0(r rVar, w.a aVar, t3 t3Var, r1 r1Var) {
        w.b bVar = rVar.P;
        w.a aVarO = bVar.o();
        try {
            bVar.T(aVar);
            t3 t3Var2 = rVar.J;
            int[] iArr = rVar.f5428p;
            i.d0 d0Var = rVar.f5436x;
            rVar.f5428p = null;
            rVar.f5436x = null;
            try {
                rVar.J = t3Var;
                w.b bVar2 = rVar.P;
                boolean zP = bVar2.p();
                try {
                    bVar2.U(false);
                    r1Var.c();
                    rVar.R0(null, r1Var.e(), r1Var.f(), true);
                    bVar2.U(zP);
                    i3.x xVar = i3.x.f2830a;
                    bVar.T(aVarO);
                    return i3.x.f2830a;
                } catch (Throwable th) {
                    bVar2.U(zP);
                    throw th;
                }
            } finally {
                rVar.J = t3Var2;
                rVar.f5428p = iArr;
                rVar.f5436x = d0Var;
            }
        } catch (Throwable th2) {
            bVar.T(aVarO);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x O0(r rVar, r1 r1Var) {
        r1Var.c();
        rVar.R0(null, r1Var.e(), r1Var.f(), true);
        return i3.x.f2830a;
    }

    private final int Q0(int i5) {
        return (-2) - i5;
    }

    private final void R0(p1 p1Var, n2 n2Var, Object obj, boolean z4) {
        w1(126665345, p1Var);
        G1(obj);
        long jH = h();
        try {
            this.W = 126665345;
            boolean z5 = false;
            if (r()) {
                x3.r0(this.L, 0, 1, null);
            }
            if (!r() && !v3.n.a(this.J.l(), n2Var)) {
                z5 = true;
            }
            if (z5) {
                h1(n2Var);
            }
            t1(202, v.C(), c1.f5177a.a(), n2Var);
            this.N = null;
            if (!r() || z4) {
                boolean z6 = this.f5437y;
                this.f5437y = z5;
                d0.g.a(this, d0.f.b(316014703, true, new d(p1Var, obj)));
                this.f5437y = z6;
            } else {
                this.M = true;
                x3 x3Var = this.L;
                this.f5415c.l(new r1(p1Var, obj, F0(), this.K, x3Var.B(x3Var.C0(x3Var.a0())), j3.q.k(), k0(), null));
            }
        } catch (Throwable th) {
            try {
                throw h0.d.b(th, new u3.a() { // from class: v.q
                    @Override // u3.a
                    public final Object a() {
                        return r.S0(this.f5408m);
                    }
                });
            } finally {
                t0();
                this.N = null;
                this.W = jH;
                u0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List S0(r rVar) {
        return rVar.m0();
    }

    private final Object W0(t3 t3Var, int i5) {
        return t3Var.M(i5);
    }

    private final int X0(int i5, int i6, int i7, int i8) {
        int iQ = this.J.Q(i6);
        while (iQ != i7 && !this.J.K(iQ)) {
            iQ = this.J.Q(iQ);
        }
        if (this.J.K(iQ)) {
            i8 = 0;
        }
        if (iQ == i6) {
            return i8;
        }
        int iI1 = (I1(iQ) - this.J.O(i6)) + i8;
        loop1: while (i8 < iI1 && iQ != i5) {
            iQ++;
            while (iQ < i5) {
                int iF = this.J.F(iQ) + iQ;
                if (i5 >= iF) {
                    i8 += this.J.K(iQ) ? 1 : I1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return i8;
    }

    private final void Y() {
        f0();
        s4.a(this.f5422j);
        this.f5427o.a();
        this.f5434v.a();
        this.f5438z.a();
        this.f5436x = null;
        this.R.a();
        this.W = 0;
        this.C = 0;
        this.f5432t = false;
        this.V = false;
        this.A = false;
        this.H = false;
        this.f5431s = false;
        this.B = -1;
        if (!this.J.i()) {
            this.J.d();
        }
        if (this.L.Y()) {
            return;
        }
        D0();
    }

    private final int a1(int i5) {
        int iQ = this.J.Q(i5) + 1;
        int i6 = 0;
        while (iQ < i5) {
            if (!this.J.H(iQ)) {
                i6++;
            }
            iQ += this.J.F(iQ);
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object c1(v.p0 r7, v.p0 r8, java.lang.Integer r9, java.util.List r10, u3.a r11) {
        /*
            r6 = this;
            boolean r0 = r6.H
            int r1 = r6.f5424l
            r2 = 1
            r6.H = r2     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r6.f5424l = r2     // Catch: java.lang.Throwable -> L26
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L26
        Le:
            if (r2 >= r3) goto L2f
            java.lang.Object r4 = r10.get(r2)     // Catch: java.lang.Throwable -> L26
            i3.n r4 = (i3.n) r4     // Catch: java.lang.Throwable -> L26
            java.lang.Object r5 = r4.a()     // Catch: java.lang.Throwable -> L26
            v.w2 r5 = (v.w2) r5     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r4.b()     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L28
            r6.A1(r5, r4)     // Catch: java.lang.Throwable -> L26
            goto L2c
        L26:
            r7 = move-exception
            goto L48
        L28:
            r4 = 0
            r6.A1(r5, r4)     // Catch: java.lang.Throwable -> L26
        L2c:
            int r2 = r2 + 1
            goto Le
        L2f:
            if (r7 == 0) goto L3f
            if (r9 == 0) goto L38
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L26
            goto L39
        L38:
            r9 = -1
        L39:
            java.lang.Object r7 = r7.y(r8, r9, r11)     // Catch: java.lang.Throwable -> L26
            if (r7 != 0) goto L43
        L3f:
            java.lang.Object r7 = r11.a()     // Catch: java.lang.Throwable -> L26
        L43:
            r6.H = r0
            r6.f5424l = r1
            return r7
        L48:
            r6.H = r0
            r6.f5424l = r1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r.c1(v.p0, v.p0, java.lang.Integer, java.util.List, u3.a):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d0() {
        /*
            r4 = this;
            boolean r0 = r4.r()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"
            if (r0 == 0) goto L20
            v.w2 r0 = new v.w2
            v.b0 r2 = r4.F0()
            v3.n.c(r2, r1)
            r0.<init>(r2)
            java.util.ArrayList r1 = r4.G
            v.s4.j(r1, r0)
            r4.H1(r0)
            r4.z0(r0)
            return
        L20:
            java.util.List r0 = r4.f5433u
            v.t3 r2 = r4.J
            int r2 = r2.u()
            v.f1 r0 = v.v.n(r0, r2)
            v.t3 r2 = r4.J
            java.lang.Object r2 = r2.L()
            v.l$a r3 = v.l.f5366a
            java.lang.Object r3 = r3.a()
            boolean r3 = v3.n.a(r2, r3)
            if (r3 == 0) goto L4e
            v.w2 r2 = new v.w2
            v.b0 r3 = r4.F0()
            v3.n.c(r3, r1)
            r2.<init>(r3)
            r4.H1(r2)
            goto L55
        L4e:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            v3.n.c(r2, r1)
            v.w2 r2 = (v.w2) r2
        L55:
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L67
            boolean r0 = r2.l()
            if (r0 == 0) goto L62
            r2.G(r1)
        L62:
            if (r0 == 0) goto L65
            goto L67
        L65:
            r0 = r1
            goto L68
        L67:
            r0 = r3
        L68:
            r2.I(r0)
            java.util.ArrayList r0 = r4.G
            v.s4.j(r0, r2)
            r4.z0(r2)
            boolean r0 = r2.m()
            if (r0 == 0) goto L93
            r2.H(r1)
            r2.L(r3)
            w.b r0 = r4.P
            r0.X(r2)
            boolean r0 = r4.A
            if (r0 != 0) goto L93
            boolean r0 = r2.r()
            if (r0 == 0) goto L93
            r4.A = r3
            r2.K(r3)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r.d0():void");
    }

    static /* synthetic */ Object d1(r rVar, p0 p0Var, p0 p0Var2, Integer num, List list, u3.a aVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            p0Var = null;
        }
        if ((i5 & 2) != 0) {
            p0Var2 = null;
        }
        if ((i5 & 4) != 0) {
            num = null;
        }
        if ((i5 & 8) != 0) {
            list = j3.q.k();
        }
        return rVar.c1(p0Var, p0Var2, num, list, aVar);
    }

    private final void e1() {
        boolean z4 = this.H;
        this.H = true;
        int iU = this.J.u();
        int iF = this.J.F(iU) + iU;
        int i5 = this.f5424l;
        long jH = h();
        int i6 = this.f5425m;
        int i7 = this.f5426n;
        f1 f1VarA = v.A(this.f5433u, this.J.k(), iF);
        boolean z5 = false;
        int i8 = iU;
        while (f1VarA != null) {
            int iB = f1VarA.b();
            w2 w2VarC = f1VarA.c();
            v.R(this.f5433u, iB);
            if (f1VarA.d()) {
                this.J.R(iB);
                int iK = this.J.k();
                i1(i8, iK, iU);
                this.f5424l = X0(iB, iK, iU, i5);
                this.f5426n = a1(iK);
                this.W = i0(this.J.Q(iK), iU, jH);
                this.N = null;
                w2VarC.e(this);
                this.N = null;
                this.J.S(iU);
                z5 = true;
                i8 = iK;
            } else {
                s4.j(this.G, w2VarC);
                this.f5420h.a();
                w2VarC.B();
                s4.i(this.G);
            }
            f1VarA = v.A(this.f5433u, this.J.k(), iF);
        }
        if (z5) {
            i1(i8, iU, iU);
            this.J.U();
            int iI1 = I1(iU);
            this.f5424l = i5 + iI1;
            this.f5425m = i6 + iI1;
            this.f5426n = i7;
        } else {
            p1();
        }
        this.W = jH;
        this.H = z4;
    }

    private final void f0() {
        this.f5423k = null;
        this.f5424l = 0;
        this.f5425m = 0;
        this.W = 0L;
        this.f5432t = false;
        this.P.S();
        s4.a(this.G);
        g0();
    }

    private final void f1() {
        l1(this.J.k());
        this.P.P();
    }

    private final void g0() {
        this.f5428p = null;
        this.f5429q = null;
    }

    private final void g1(v.b bVar) {
        if (this.R.e()) {
            this.P.t(bVar, this.K);
        } else {
            this.P.u(bVar, this.K, this.R);
            this.R = new w.c();
        }
    }

    private final void h1(n2 n2Var) {
        i.d0 d0Var = this.f5436x;
        if (d0Var == null) {
            d0Var = new i.d0(0, 1, null);
            this.f5436x = d0Var;
        }
        d0Var.q(this.J.k(), n2Var);
    }

    private final long i0(int i5, int i6, long j5) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i7 = 3;
        int i8 = 0;
        while (i5 >= 0) {
            if (i5 == i6) {
                jRotateLeft = Long.rotateLeft(j5, i8);
            } else {
                int iL0 = L0(this.J, i5);
                if (iL0 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iL0, i8);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iL0, i7)) ^ Long.rotateLeft(this.J.H(i5) ? 0 : a1(i5), i8);
                    i7 = (i7 + 6) % 64;
                    i8 = (i8 + 6) % 64;
                    i5 = this.J.Q(i5);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    private final void i1(int i5, int i6, int i7) {
        t3 t3Var = this.J;
        int iN = v.N(t3Var, i5, i6, i7);
        while (i5 > 0 && i5 != iN) {
            if (t3Var.K(i5)) {
                this.P.A();
            }
            i5 = t3Var.Q(i5);
        }
        r0(i6, iN);
    }

    private final void j0() {
        if (!this.L.Y()) {
            v.t("Check failed");
        }
        D0();
    }

    private final v.b j1() {
        int i5;
        int i6;
        if (r()) {
            if (!v.K(this.L)) {
                return null;
            }
            int iZ = this.L.Z() - 1;
            int iC0 = this.L.C0(iZ);
            while (true) {
                int i7 = iC0;
                i6 = iZ;
                iZ = i7;
                if (iZ == this.L.a0() || iZ < 0) {
                    break;
                }
                iC0 = this.L.C0(iZ);
            }
            return this.L.B(i6);
        }
        if (!v.J(this.J)) {
            return null;
        }
        int iK = this.J.k() - 1;
        int iQ = this.J.Q(iK);
        while (true) {
            int i8 = iQ;
            i5 = iK;
            iK = i8;
            if (iK == this.J.u() || iK < 0) {
                break;
            }
            iQ = this.J.Q(iK);
        }
        return this.J.a(i5);
    }

    private final n2 k0() {
        n2 n2Var = this.N;
        return n2Var != null ? n2Var : l0(this.J.u());
    }

    private final void k1() {
        if (this.f5416d.k()) {
            F0().Z();
            w.a aVar = new w.a();
            this.O = aVar;
            t3 t3VarW = this.f5416d.w();
            try {
                this.J = t3VarW;
                w.b bVar = this.P;
                w.a aVarO = bVar.o();
                try {
                    bVar.T(aVar);
                    l1(0);
                    this.P.M();
                    bVar.T(aVarO);
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    bVar.T(aVarO);
                    throw th;
                }
            } finally {
                t3VarW.d();
            }
        }
    }

    private final n2 l0(int i5) {
        n2 n2Var;
        if (r() && this.M) {
            int iA0 = this.L.a0();
            while (iA0 > 0) {
                if (this.L.f0(iA0) == 202 && v3.n.a(this.L.g0(iA0), v.C())) {
                    Object objD0 = this.L.d0(iA0);
                    v3.n.c(objD0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    n2 n2Var2 = (n2) objD0;
                    this.N = n2Var2;
                    return n2Var2;
                }
                iA0 = this.L.C0(iA0);
            }
        }
        if (this.J.x() > 0) {
            while (i5 > 0) {
                if (this.J.D(i5) == 202 && v3.n.a(this.J.E(i5), v.C())) {
                    i.d0 d0Var = this.f5436x;
                    if (d0Var == null || (n2Var = (n2) d0Var.b(i5)) == null) {
                        Object objA = this.J.A(i5);
                        v3.n.c(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        n2Var = (n2) objA;
                    }
                    this.N = n2Var;
                    return n2Var;
                }
                i5 = this.J.Q(i5);
            }
        }
        n2 n2Var3 = this.f5435w;
        this.N = n2Var3;
        return n2Var3;
    }

    private final void l1(int i5) {
        boolean zK = this.J.K(i5);
        if (zK) {
            this.P.i();
            this.P.w(this.J.M(i5));
        }
        m1(this, i5, i5, zK, 0);
        this.P.i();
        if (zK) {
            this.P.A();
        }
    }

    private final List m0() {
        if (!this.E) {
            return j3.q.k();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(h0.b.c(this.L, null, 0, null, 7, null));
        arrayList.addAll(h0.b.a(this.J));
        arrayList.addAll(Y0());
        return arrayList;
    }

    private static final int m1(r rVar, int i5, int i6, boolean z4, int i7) {
        t3 t3Var = rVar.J;
        if (t3Var.G(i6)) {
            int iD = t3Var.D(i6);
            Object objE = t3Var.E(i6);
            if (iD != 206 || !v3.n.a(objE, v.H())) {
                if (t3Var.K(i6)) {
                    return 1;
                }
                return t3Var.O(i6);
            }
            Object objC = t3Var.C(i6, 0);
            a aVar = objC instanceof a ? (a) objC : null;
            if (aVar != null) {
                for (r rVar2 : aVar.a().x()) {
                    rVar2.k1();
                    rVar.f5415c.s(rVar2.F0());
                }
            }
            return t3Var.O(i6);
        }
        if (!t3Var.e(i6)) {
            if (t3Var.K(i6)) {
                return 1;
            }
            return t3Var.O(i6);
        }
        int iF = t3Var.F(i6) + i6;
        int iM1 = 0;
        for (int iF2 = i6 + 1; iF2 < iF; iF2 += t3Var.F(iF2)) {
            boolean zK = t3Var.K(iF2);
            if (zK) {
                rVar.P.i();
                rVar.P.w(t3Var.M(iF2));
            }
            iM1 += m1(rVar, i5, iF2, zK || z4, zK ? 0 : i7 + iM1);
            if (zK) {
                rVar.P.i();
                rVar.P.A();
            }
        }
        if (t3Var.K(i6)) {
            return 1;
        }
        return iM1;
    }

    private final void o1() {
        this.f5425m += this.J.T();
    }

    private final void p0(i.m0 m0Var, u3.p pVar) {
        if (this.H) {
            v.t("Reentrant composition is not supported");
        }
        this.f5420h.a();
        d0.u uVar = d0.u.f1560a;
        Object objA = uVar.a("Compose:recompose");
        try {
            this.D = Long.hashCode(f0.v.M().i());
            this.f5436x = null;
            C1(m0Var);
            this.f5424l = 0;
            this.H = true;
            try {
                z1();
                Object objU0 = U0();
                if (objU0 != pVar && pVar != null) {
                    H1(pVar);
                }
                c cVar = this.F;
                x.c cVarA = k4.a();
                try {
                    cVarA.b(cVar);
                    if (pVar != null) {
                        v1(200, v.D());
                        d0.g.a(this, pVar);
                        t0();
                    } else if ((!this.f5431s && !this.f5437y) || objU0 == null || v3.n.a(objU0, l.f5366a.a())) {
                        n1();
                    } else {
                        v1(200, v.D());
                        d0.g.a(this, (u3.p) v3.d0.c(objU0, 2));
                        t0();
                    }
                    cVarA.p(cVarA.k() - 1);
                    w0();
                    this.H = false;
                    this.f5433u.clear();
                    j0();
                    i3.x xVar = i3.x.f2830a;
                    uVar.b(objA);
                } catch (Throwable th) {
                    cVarA.p(cVarA.k() - 1);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            d0.u.f1560a.b(objA);
            throw th2;
        }
    }

    private final void p1() {
        this.f5425m = this.J.v();
        this.J.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q0(r rVar) {
        return rVar.m0();
    }

    private final List q1(int i5, Integer num) {
        if (!this.E) {
            return j3.q.k();
        }
        t3 t3VarW = this.f5416d.w();
        try {
            return h0.b.g(t3VarW, i5, num);
        } finally {
            t3VarW.d();
        }
    }

    private final void r0(int i5, int i6) {
        if (i5 <= 0 || i5 == i6) {
            return;
        }
        r0(this.J.Q(i5), i6);
        if (this.J.K(i5)) {
            this.P.w(W0(this.J, i5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        n3 n3Var = obj2 instanceof n3 ? (n3) obj2 : null;
        return (n3Var != null ? n3Var.b() : null) == obj;
    }

    private final void s0(boolean z4) {
        long jRotateRight;
        long j5;
        int iW;
        List list;
        List list2;
        long jRotateRight2;
        long j6;
        int iE = this.f5427o.e() - 1;
        if (r()) {
            int iA0 = this.L.a0();
            int iF0 = this.L.f0(iA0);
            Object objG0 = this.L.g0(iA0);
            Object objD0 = this.L.d0(iA0);
            if (objG0 != null) {
                int iOrdinal = objG0 instanceof Enum ? ((Enum) objG0).ordinal() : objG0.hashCode();
                jRotateRight2 = Long.rotateRight(h() ^ 0, 3);
                j6 = iOrdinal;
            } else if (objD0 == null || iF0 != 207 || v3.n.a(objD0, l.f5366a.a())) {
                jRotateRight2 = Long.rotateRight(h() ^ iE, 3);
                j6 = iF0;
            } else {
                this.W = Long.rotateRight(objD0.hashCode() ^ Long.rotateRight(h() ^ iE, 3), 3);
            }
            this.W = Long.rotateRight(jRotateRight2 ^ j6, 3);
        } else {
            int iU = this.J.u();
            int iD = this.J.D(iU);
            Object objE = this.J.E(iU);
            Object objA = this.J.A(iU);
            if (objE != null) {
                int iOrdinal2 = objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
                jRotateRight = Long.rotateRight(h() ^ 0, 3);
                j5 = iOrdinal2;
            } else if (objA == null || iD != 207 || v3.n.a(objA, l.f5366a.a())) {
                jRotateRight = Long.rotateRight(h() ^ iE, 3);
                j5 = iD;
            } else {
                this.W = Long.rotateRight(objA.hashCode() ^ Long.rotateRight(h() ^ iE, 3), 3);
            }
            this.W = Long.rotateRight(jRotateRight ^ j5, 3);
        }
        int i5 = this.f5425m;
        m2 m2Var = this.f5423k;
        if (m2Var != null && m2Var.b().size() > 0) {
            List listB = m2Var.b();
            List listF = m2Var.f();
            Set setE = f0.c.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i6 = 0;
            int i7 = 0;
            int iO = 0;
            while (i6 < size2) {
                i1 i1Var = (i1) listB.get(i6);
                if (setE.contains(i1Var)) {
                    list = listB;
                    if (!linkedHashSet.contains(i1Var)) {
                        if (i7 < size) {
                            i1 i1Var2 = (i1) listF.get(i7);
                            if (i1Var2 != i1Var) {
                                int iG = m2Var.g(i1Var2);
                                linkedHashSet.add(i1Var2);
                                if (iG != iO) {
                                    int iO2 = m2Var.o(i1Var2);
                                    list2 = listF;
                                    this.P.x(m2Var.e() + iG, iO + m2Var.e(), iO2);
                                    m2Var.j(iG, iO, iO2);
                                } else {
                                    list2 = listF;
                                }
                            } else {
                                list2 = listF;
                                i6++;
                            }
                            i7++;
                            iO += m2Var.o(i1Var2);
                            listB = list;
                            listF = list2;
                        }
                    }
                    listB = list;
                } else {
                    this.P.Q(m2Var.g(i1Var) + m2Var.e(), i1Var.c());
                    m2Var.n(i1Var.b(), 0);
                    this.P.y(i1Var.b());
                    this.J.R(i1Var.b());
                    f1();
                    this.J.T();
                    list = listB;
                    v.S(this.f5433u, i1Var.b(), i1Var.b() + this.J.F(i1Var.b()));
                }
                i6++;
                listB = list;
            }
            this.P.i();
            if (listB.size() > 0) {
                this.P.y(this.J.m());
                this.J.U();
            }
        }
        boolean zR = r();
        if (!zR && (iW = this.J.w()) > 0) {
            this.P.Y(iW);
        }
        int i8 = this.f5424l;
        while (!this.J.I()) {
            int iK = this.J.k();
            f1();
            this.P.Q(i8, this.J.T());
            v.S(this.f5433u, iK, this.J.k());
        }
        if (zR) {
            if (z4) {
                this.R.c();
                i5 = 1;
            }
            this.J.f();
            int iA02 = this.L.a0();
            this.L.R();
            if (!this.J.t()) {
                int iQ0 = Q0(iA02);
                this.L.S();
                this.L.J(true);
                g1(this.Q);
                this.V = false;
                if (!this.f5416d.isEmpty()) {
                    D1(iQ0, 0);
                    E1(iQ0, i5);
                }
            }
        } else {
            if (z4) {
                this.P.A();
            }
            this.P.g();
            int iU2 = this.J.u();
            if (i5 != I1(iU2)) {
                E1(iU2, i5);
            }
            if (z4) {
                i5 = 1;
            }
            this.J.g();
            this.P.i();
        }
        A0(i5, zR);
    }

    private final void t0() {
        s0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void t1(int r11, java.lang.Object r12, int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r.t1(int, java.lang.Object, int, java.lang.Object):void");
    }

    private final void u1(int i5) {
        t1(i5, null, c1.f5177a.a(), null);
    }

    private final void v1(int i5, Object obj) {
        t1(i5, obj, c1.f5177a.a(), null);
    }

    private final void w0() {
        t0();
        this.f5415c.c();
        t0();
        this.P.k();
        C0();
        this.J.d();
        this.f5431s = false;
        this.f5437y = v.p(this.f5438z.g());
    }

    private final void x0() {
        if (this.L.Y()) {
            x3 x3VarX = this.K.x();
            this.L = x3VarX;
            x3VarX.U0();
            this.M = false;
            this.N = null;
        }
    }

    private final void x1(boolean z4, Object obj) {
        if (z4) {
            this.J.X();
            return;
        }
        if (obj != null && this.J.l() != obj) {
            this.P.a0(obj);
        }
        this.J.W();
    }

    private final void y0(boolean z4, m2 m2Var) {
        s4.j(this.f5422j, this.f5423k);
        this.f5423k = m2Var;
        this.f5427o.h(this.f5425m);
        this.f5427o.h(this.f5426n);
        this.f5427o.h(this.f5424l);
        if (z4) {
            this.f5424l = 0;
        }
        this.f5425m = 0;
        this.f5426n = 0;
    }

    private final void z0(w2 w2Var) {
        w2Var.P(this.D);
        this.f5420h.a();
    }

    private final void z1() {
        this.f5426n = 0;
        this.J = this.f5416d.w();
        u1(100);
        this.f5415c.t();
        n2 n2VarI = this.f5415c.i();
        this.f5438z.h(v.q(this.f5437y));
        this.f5437y = L(n2VarI);
        this.N = null;
        if (!this.f5430r) {
            this.f5430r = this.f5415c.e();
        }
        if (!this.E) {
            this.E = this.f5415c.f();
        }
        if (this.E) {
            d0 d0VarC = h0.j.c();
            v3.n.c(d0VarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            n2VarI = n2VarI.g(d0VarC, new v4(I0()));
        }
        this.f5435w = n2VarI;
        Set set = (Set) j0.b(n2VarI, h0.o.c());
        if (set != null) {
            set.add(n());
            this.f5415c.p(set);
        }
        u1(Long.hashCode(this.f5415c.g()));
    }

    @Override // v.l
    public void A(Object obj) {
        B1(obj);
    }

    public final boolean A1(w2 w2Var, Object obj) {
        v.b bVarH = w2Var.h();
        if (bVarH == null) {
            return false;
        }
        int iD = bVarH.d(this.J.z());
        if (!this.H || iD < this.J.k()) {
            return false;
        }
        v.I(this.f5433u, iD, w2Var, obj);
        return true;
    }

    @Override // v.l
    public void B() {
        t1(125, null, c1.f5177a.c(), null);
        this.f5432t = true;
    }

    public final void B1(Object obj) {
        if (obj instanceof m3) {
            n3 n3Var = new n3((m3) obj, j1());
            if (r()) {
                this.P.N(n3Var);
            }
            this.f5417e.add(obj);
            obj = n3Var;
        }
        H1(obj);
    }

    @Override // v.l
    public boolean C() {
        w2 w2VarG0;
        return (r() || this.A || this.f5437y || (w2VarG0 = G0()) == null || w2VarG0.n() || this.f5431s) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C1(i.m0 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.util.List r2 = r0.f5433u
            int r2 = j3.q.m(r2)
        La:
            r3 = -1
            if (r3 >= r2) goto L3f
            java.util.List r3 = r0.f5433u
            java.lang.Object r3 = r3.get(r2)
            v.f1 r3 = (v.f1) r3
            v.w2 r4 = r3.c()
            v.b r4 = r4.h()
            if (r4 == 0) goto L37
            boolean r5 = r4.b()
            if (r5 == 0) goto L37
            int r5 = r3.b()
            int r6 = r4.a()
            if (r5 == r6) goto L3c
            int r4 = r4.a()
            r3.f(r4)
            goto L3c
        L37:
            java.util.List r3 = r0.f5433u
            r3.remove(r2)
        L3c:
            int r2 = r2 + (-1)
            goto La
        L3f:
            java.lang.Object[] r2 = r1.f2675b
            java.lang.Object[] r3 = r1.f2676c
            long[] r1 = r1.f2674a
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto La2
            r6 = 0
        L4b:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L9d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L65:
            if (r11 >= r9) goto L9b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L97
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            java.lang.String r14 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            v3.n.c(r13, r14)
            v.w2 r13 = (v.w2) r13
            v.b r14 = r13.h()
            if (r14 == 0) goto L97
            int r14 = r14.a()
            java.util.List r15 = r0.f5433u
            v.q3 r5 = v.q3.f5413a
            if (r12 != r5) goto L8f
            r12 = 0
        L8f:
            v.f1 r5 = new v.f1
            r5.<init>(r13, r14, r12)
            r15.add(r5)
        L97:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L65
        L9b:
            if (r9 != r10) goto La2
        L9d:
            if (r6 == r4) goto La2
            int r6 = r6 + 1
            goto L4b
        La2:
            java.util.List r1 = r0.f5433u
            java.util.Comparator r2 = v.v.i()
            j3.q.t(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r.C1(i.m0):void");
    }

    @Override // v.l
    public x E() {
        v1(206, v.H());
        if (r()) {
            x3.r0(this.L, 0, 1, null);
        }
        Object objU0 = U0();
        a aVar = objU0 instanceof a ? (a) objU0 : null;
        if (aVar == null) {
            long jH = h();
            boolean z4 = this.f5430r;
            boolean z5 = this.E;
            b0 b0VarF0 = F0();
            if (b0VarF0 == null) {
                b0VarF0 = null;
            }
            aVar = new a(new b(jH, z4, z5, b0VarF0 != null ? b0VarF0.P() : null));
            H1(aVar);
        }
        aVar.a().A(k0());
        t0();
        return aVar.a();
    }

    public final boolean E0() {
        return this.C > 0;
    }

    @Override // v.l
    public void F() {
        t0();
        t0();
        this.f5437y = v.p(this.f5438z.g());
        this.N = null;
    }

    public b0 F0() {
        return this.f5421i;
    }

    @Override // v.l
    public void G() {
        t0();
    }

    public final w2 G0() {
        ArrayList arrayList = this.G;
        if (this.C == 0 && s4.f(arrayList)) {
            return (w2) s4.g(arrayList);
        }
        return null;
    }

    @Override // v.l
    public void H() {
        s0(true);
    }

    public final w.a H0() {
        return this.O;
    }

    public final void H1(Object obj) {
        if (r()) {
            this.L.j1(obj);
            return;
        }
        if (!this.J.r()) {
            w.b bVar = this.P;
            t3 t3Var = this.J;
            bVar.a(t3Var.a(t3Var.u()), obj);
            return;
        }
        int iQ = this.J.q() - 1;
        if (!this.P.q()) {
            this.P.c0(obj, iQ);
            return;
        }
        w.b bVar2 = this.P;
        t3 t3Var2 = this.J;
        bVar2.Z(obj, t3Var2.a(t3Var2.u()), iQ);
    }

    @Override // v.l
    public void I() {
        t0();
        w2 w2VarG0 = G0();
        if (w2VarG0 == null || !w2VarG0.t()) {
            return;
        }
        w2VarG0.E(true);
    }

    public final h0.h I0() {
        if (this.E) {
            return this.T;
        }
        return null;
    }

    @Override // v.l
    public void J(u3.a aVar) {
        J1();
        if (!r()) {
            v.t("createNode() can only be called when inserting");
        }
        int iC = this.f5427o.c();
        x3 x3Var = this.L;
        v.b bVarB = x3Var.B(x3Var.a0());
        this.f5425m++;
        this.R.b(aVar, iC, bVarB);
    }

    @Override // v.l
    public v.d K() {
        return this.f5414b;
    }

    public final t3 K0() {
        return this.J;
    }

    @Override // v.l
    public boolean L(Object obj) {
        if (v3.n.a(U0(), obj)) {
            return false;
        }
        H1(obj);
        return true;
    }

    @Override // v.l
    public void M(int i5) {
        if (this.f5423k != null) {
            t1(i5, null, c1.f5177a.a(), null);
            return;
        }
        K1();
        this.W = Long.rotateLeft(Long.rotateLeft(h(), 3) ^ i5, 3) ^ this.f5426n;
        this.f5426n++;
        t3 t3Var = this.J;
        if (r()) {
            t3Var.c();
            this.L.e1(i5, l.f5366a.a());
            y0(false, null);
            return;
        }
        if (t3Var.n() == i5 && !t3Var.s()) {
            t3Var.W();
            y0(false, null);
            return;
        }
        if (!t3Var.I()) {
            int i6 = this.f5424l;
            int iK = t3Var.k();
            f1();
            this.P.Q(i6, t3Var.T());
            v.S(this.f5433u, iK, t3Var.k());
        }
        t3Var.c();
        this.V = true;
        this.N = null;
        x0();
        x3 x3Var = this.L;
        x3Var.F();
        int iZ = x3Var.Z();
        x3Var.e1(i5, l.f5366a.a());
        this.Q = x3Var.B(iZ);
        y0(false, null);
    }

    @Override // v.l
    public void N(int i5, Object obj) {
        if (!r() && this.J.n() == i5 && !v3.n.a(this.J.l(), obj) && this.B < 0) {
            this.B = this.J.k();
            this.A = true;
        }
        t1(i5, null, c1.f5177a.a(), obj);
    }

    @Override // v.l
    public r3 O() {
        v.b bVarA;
        w2 w2Var = null;
        w2 w2Var2 = s4.f(this.G) ? (w2) s4.i(this.G) : null;
        if (w2Var2 != null) {
            w2Var2.I(false);
            u3.l lVarB0 = B0(w2Var2);
            if (lVarB0 != null) {
                this.P.f(lVarB0, F0());
            }
            if (w2Var2.q()) {
                w2Var2.L(false);
                this.P.j(w2Var2);
                w2Var2.M(false);
                if (w2Var2.p()) {
                    w2Var2.K(false);
                    this.A = false;
                }
            }
        }
        if (w2Var2 != null && !w2Var2.s() && (w2Var2.t() || this.f5430r)) {
            if (w2Var2.h() == null) {
                if (r()) {
                    x3 x3Var = this.L;
                    bVarA = x3Var.B(x3Var.a0());
                } else {
                    t3 t3Var = this.J;
                    bVarA = t3Var.a(t3Var.u());
                }
                w2Var2.D(bVarA);
            }
            w2Var2.F(false);
            w2Var = w2Var2;
        }
        s0(false);
        return w2Var;
    }

    @Override // v.l
    public void P(u3.a aVar) {
        this.P.V(aVar);
    }

    public void P0(List list) {
        try {
            M0(list);
            f0();
        } catch (Throwable th) {
            Y();
            throw th;
        }
    }

    @Override // v.l
    public void Q(t2[] t2VarArr) {
        n2 n2VarF1;
        n2 n2VarK0 = k0();
        v1(201, v.F());
        boolean z4 = true;
        boolean z5 = false;
        if (r()) {
            n2VarF1 = F1(n2VarK0, j0.d(t2VarArr, n2VarK0, null, 4, null));
            this.M = true;
        } else {
            Object objB = this.J.B(0);
            v3.n.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            n2 n2Var = (n2) objB;
            Object objB2 = this.J.B(1);
            v3.n.c(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            n2 n2Var2 = (n2) objB2;
            n2 n2VarC = j0.c(t2VarArr, n2VarK0, n2Var2);
            if (C() && !this.A && v3.n.a(n2Var2, n2VarC)) {
                o1();
                n2VarF1 = n2Var;
            } else {
                n2VarF1 = F1(n2VarK0, n2VarC);
                if (!this.A && v3.n.a(n2VarF1, n2Var)) {
                    z4 = false;
                }
                z5 = z4;
            }
        }
        if (z5 && !r()) {
            h1(n2VarF1);
        }
        this.f5438z.h(v.q(this.f5437y));
        this.f5437y = z5;
        this.N = n2VarF1;
        t1(202, v.C(), c1.f5177a.a(), n2VarF1);
    }

    @Override // v.l
    public void R(Object obj, u3.p pVar) {
        if (r()) {
            this.R.f(obj, pVar);
        } else {
            this.P.b0(obj, pVar);
        }
    }

    @Override // v.l
    public void S(t2 t2Var) {
        y4 y4Var;
        n2 n2VarK0 = k0();
        v1(201, v.F());
        Object objJ = j();
        if (v3.n.a(objJ, l.f5366a.a())) {
            y4Var = null;
        } else {
            v3.n.c(objJ, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            y4Var = (y4) objJ;
        }
        d0 d0VarB = t2Var.b();
        v3.n.c(d0VarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        v3.n.c(t2Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        y4 y4VarB = d0VarB.b(t2Var, y4Var);
        boolean zA = v3.n.a(y4VarB, y4Var);
        if (!zA) {
            A(y4VarB);
        }
        boolean z4 = true;
        boolean z5 = false;
        if (r()) {
            if (t2Var.a() || !j0.a(n2VarK0, d0VarB)) {
                n2VarK0 = n2VarK0.g(d0VarB, y4VarB);
            }
            this.M = true;
        } else {
            t3 t3Var = this.J;
            Object objA = t3Var.A(t3Var.k());
            v3.n.c(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            n2 n2Var = (n2) objA;
            if (!(C() && zA) && (t2Var.a() || !j0.a(n2VarK0, d0VarB))) {
                n2VarK0 = n2VarK0.g(d0VarB, y4VarB);
            } else if ((zA && !this.f5437y) || !this.f5437y) {
                n2VarK0 = n2Var;
            }
            if (!this.A && n2Var == n2VarK0) {
                z4 = false;
            }
            z5 = z4;
        }
        if (z5 && !r()) {
            h1(n2VarK0);
        }
        this.f5438z.h(v.q(this.f5437y));
        this.f5437y = z5;
        this.N = n2VarK0;
        t1(202, v.C(), c1.f5177a.a(), n2VarK0);
    }

    public final boolean T0() {
        return this.H;
    }

    public final Object U0() {
        if (r()) {
            K1();
            return l.f5366a.a();
        }
        Object objL = this.J.L();
        return (!this.A || (objL instanceof p3)) ? objL : l.f5366a.a();
    }

    public final Object V0() {
        if (r()) {
            K1();
            return l.f5366a.a();
        }
        Object objL = this.J.L();
        return (!this.A || (objL instanceof p3)) ? objL instanceof n3 ? ((n3) objL).b() : objL : l.f5366a.a();
    }

    public final List Y0() {
        w wVarH = this.f5415c.h();
        b0 b0Var = wVarH instanceof b0 ? (b0) wVarH : null;
        if (b0Var == null) {
            return j3.q.k();
        }
        Integer numE = h0.b.e(b0Var.Q(), this.f5415c);
        if (numE == null) {
            return j3.q.k();
        }
        t3 t3VarW = b0Var.Q().w();
        try {
            return h0.b.g(t3VarW, numE.intValue(), 0);
        } finally {
            t3VarW.d();
        }
    }

    public final void Z0(u3.a aVar) {
        if (this.H) {
            v.t("Preparing a composition while composing is not supported");
        }
        this.H = true;
        try {
            aVar.a();
        } finally {
            this.H = false;
        }
    }

    @Override // v.l
    public void a() {
        this.f5430r = true;
        this.E = true;
        this.f5416d.j();
        this.K.j();
        this.L.s1();
    }

    @Override // v.l
    public u2 b() {
        return G0();
    }

    public final boolean b1(i.m0 m0Var, s3 s3Var) {
        if (!this.f5418f.c()) {
            v.t("Expected applyChanges() to have been called");
        }
        if (x.g.f(m0Var) <= 0 && this.f5433u.isEmpty() && !this.f5431s) {
            return false;
        }
        this.S = s3Var;
        try {
            p0(m0Var, null);
            this.S = null;
            return this.f5418f.d();
        } catch (Throwable th) {
            this.S = null;
            throw th;
        }
    }

    @Override // v.l
    public boolean c(boolean z4) {
        Object objU0 = U0();
        if ((objU0 instanceof Boolean) && z4 == ((Boolean) objU0).booleanValue()) {
            return false;
        }
        H1(Boolean.valueOf(z4));
        return true;
    }

    @Override // v.l
    public void d() {
        if (this.A && this.J.u() == this.B) {
            this.B = -1;
            this.A = false;
        }
        s0(false);
    }

    @Override // v.l
    public void e(u2 u2Var) {
        w2 w2Var = u2Var instanceof w2 ? (w2) u2Var : null;
        if (w2Var != null) {
            w2Var.O(true);
        }
    }

    public final void e0() {
        this.f5436x = null;
    }

    @Override // v.l
    public void f() {
        if (!(this.f5425m == 0)) {
            v.t("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (r()) {
            return;
        }
        w2 w2VarG0 = G0();
        if (w2VarG0 != null) {
            w2VarG0.C();
        }
        if (this.f5433u.isEmpty()) {
            p1();
        } else {
            e1();
        }
    }

    @Override // v.l
    public void g(int i5) {
        t1(i5, null, c1.f5177a.a(), null);
    }

    @Override // v.l
    public long h() {
        return this.W;
    }

    public final void h0(i.m0 m0Var, u3.p pVar, s3 s3Var) {
        if (!this.f5418f.c()) {
            v.t("Expected applyChanges() to have been called");
        }
        this.S = s3Var;
        try {
            p0(m0Var, pVar);
        } finally {
            this.S = null;
        }
    }

    @Override // v.l
    public boolean i(boolean z4, int i5) {
        w2 w2VarG0;
        if ((i5 & 1) != 0 || (!r() && !this.A)) {
            return z4 || !C();
        }
        s3 s3Var = this.S;
        if (s3Var == null || (w2VarG0 = G0()) == null || !s3Var.a() || w2VarG0.q()) {
            return true;
        }
        w2VarG0.O(true);
        w2VarG0.M(this.A);
        w2VarG0.H(true);
        this.P.O(w2VarG0);
        this.f5415c.r(w2VarG0);
        return false;
    }

    @Override // v.l
    public Object j() {
        return V0();
    }

    @Override // v.l
    public boolean k(float f5) {
        Object objU0 = U0();
        if ((objU0 instanceof Float) && f5 == ((Number) objU0).floatValue()) {
            return false;
        }
        H1(Float.valueOf(f5));
        return true;
    }

    @Override // v.l
    public boolean l(int i5) {
        Object objU0 = U0();
        if ((objU0 instanceof Integer) && i5 == ((Number) objU0).intValue()) {
            return false;
        }
        H1(Integer.valueOf(i5));
        return true;
    }

    @Override // v.l
    public boolean m(long j5) {
        Object objU0 = U0();
        if ((objU0 instanceof Long) && j5 == ((Number) objU0).longValue()) {
            return false;
        }
        H1(Long.valueOf(j5));
        return true;
    }

    @Override // v.l
    public h0.e n() {
        h0.e eVar = this.X;
        if (eVar != null) {
            return eVar;
        }
        z zVar = new z(F0());
        this.X = zVar;
        return zVar;
    }

    public final void n0() {
        s4.a(this.G);
        this.f5433u.clear();
        this.f5418f.a();
        this.f5436x = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n1() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.r.n1():void");
    }

    @Override // v.l
    public boolean o(Object obj) {
        if (U0() == obj) {
            return false;
        }
        H1(obj);
        return true;
    }

    public final void o0() {
        d0.u uVar = d0.u.f1560a;
        Object objA = uVar.a("Compose:Composer.dispose");
        try {
            this.f5415c.u(this);
            n0();
            K().clear();
            this.I = true;
            i3.x xVar = i3.x.f2830a;
            uVar.b(objA);
        } catch (Throwable th) {
            d0.u.f1560a.b(objA);
            throw th;
        }
    }

    @Override // v.l
    public m3.g p() {
        return this.U;
    }

    @Override // v.l
    public Object q(d0 d0Var) {
        return j0.b(k0(), d0Var);
    }

    @Override // v.l
    public boolean r() {
        return this.V;
    }

    @Override // v.l
    public void s() {
        t0();
        t0();
        this.f5437y = v.p(this.f5438z.g());
        this.N = null;
    }

    public final List s1(final Object obj) {
        List listT;
        if (!this.E) {
            return j3.q.k();
        }
        h0.q qVarD = h0.b.d(this.f5416d, new u3.l() { // from class: v.p
            @Override // u3.l
            public final Object i(Object obj2) {
                return Boolean.valueOf(r.r1(obj, obj2));
            }
        });
        return (qVarD == null || (listT = j3.q.T(q1(qVarD.a(), qVarD.b()), Y0())) == null) ? j3.q.k() : listT;
    }

    @Override // v.l
    public i0 t() {
        return k0();
    }

    @Override // v.l
    public boolean u() {
        w2 w2VarG0;
        return !C() || this.f5437y || ((w2VarG0 = G0()) != null && w2VarG0.k());
    }

    public void u0() {
        t0();
    }

    @Override // v.l
    public void v() {
        J1();
        if (r()) {
            v.t("useNode() called while inserting");
        }
        Object objJ0 = J0(this.J);
        this.P.w(objJ0);
        if (this.A && (objJ0 instanceof h)) {
            this.P.d0(objJ0);
        }
    }

    public final void v0() {
        if (!(!this.H && this.B == 100)) {
            o2.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.B = -1;
        this.A = false;
    }

    @Override // v.l
    public void w(boolean z4) {
        if (!(this.f5425m == 0)) {
            v.t("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (r()) {
            return;
        }
        if (!z4) {
            p1();
            return;
        }
        int iK = this.J.k();
        int iJ = this.J.j();
        this.P.d();
        v.S(this.f5433u, iK, iJ);
        this.J.U();
    }

    public void w1(int i5, Object obj) {
        t1(i5, obj, c1.f5177a.a(), null);
    }

    @Override // v.l
    public void x() {
        t1(-127, null, c1.f5177a.a(), null);
    }

    @Override // v.l
    public l y(int i5) {
        M(i5);
        d0();
        return this;
    }

    public final void y1() {
        this.B = 100;
        this.A = true;
    }

    @Override // v.l
    public void z() {
        t0();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements p3 {

        /* renamed from: m, reason: collision with root package name */
        private final b f5439m;

        public a(b bVar) {
            this.f5439m = bVar;
        }

        public final b a() {
            return this.f5439m;
        }

        @Override // v.m3
        public void g() {
            this.f5439m.w();
        }

        @Override // v.m3
        public void i() {
            this.f5439m.w();
        }

        @Override // v.m3
        public void d() {
        }
    }
}
