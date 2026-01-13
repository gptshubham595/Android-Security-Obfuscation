package androidx.compose.ui.layout;

import androidx.compose.ui.layout.v;
import androidx.compose.ui.layout.w;
import androidx.compose.ui.platform.v2;
import d1.g0;
import d1.i1;
import d1.k0;
import d1.q0;
import d1.r0;
import d1.t0;
import f0.l;
import i.e0;
import i.m0;
import i.x0;
import java.util.List;
import java.util.Map;
import v.g2;
import v.j2;
import v.n4;
import v.o3;
import v.s3;
import v.v1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g implements v.h {
    private int A;

    /* renamed from: m, reason: collision with root package name */
    private final g0 f343m;

    /* renamed from: n, reason: collision with root package name */
    private v.x f344n;

    /* renamed from: o, reason: collision with root package name */
    private w f345o;

    /* renamed from: p, reason: collision with root package name */
    private int f346p;

    /* renamed from: q, reason: collision with root package name */
    private int f347q;

    /* renamed from: z, reason: collision with root package name */
    private int f356z;

    /* renamed from: r, reason: collision with root package name */
    private final m0 f348r = x0.b();

    /* renamed from: s, reason: collision with root package name */
    private final m0 f349s = x0.b();

    /* renamed from: t, reason: collision with root package name */
    private final c f350t = new c();

    /* renamed from: u, reason: collision with root package name */
    private final a f351u = new a();

    /* renamed from: v, reason: collision with root package name */
    private final m0 f352v = x0.b();

    /* renamed from: w, reason: collision with root package name */
    private final w.a f353w = new w.a(null, 1, null);

    /* renamed from: x, reason: collision with root package name */
    private final m0 f354x = x0.b();

    /* renamed from: y, reason: collision with root package name */
    private final x.c f355y = new x.c(new Object[16], 0);
    private final String B = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class a implements b1.s, i {

        /* renamed from: m, reason: collision with root package name */
        private final /* synthetic */ c f357m;

        public a() {
            this.f357m = g.this.f350t;
        }

        @Override // y1.d
        public long F0(float f5) {
            return this.f357m.F0(f5);
        }

        @Override // y1.k
        public float J() {
            return this.f357m.J();
        }

        @Override // y1.d
        public float K0(int i5) {
            return this.f357m.K0(i5);
        }

        @Override // y1.d
        public float M0(float f5) {
            return this.f357m.M0(f5);
        }

        @Override // b1.h
        public boolean O() {
            return this.f357m.O();
        }

        @Override // y1.k
        public long R(float f5) {
            return this.f357m.R(f5);
        }

        @Override // y1.d
        public float S(float f5) {
            return this.f357m.S(f5);
        }

        @Override // b1.s
        public List V(Object obj, u3.p pVar) {
            g0 g0Var = (g0) g.this.f349s.e(obj);
            return (g0Var == null || g.this.f343m.S().indexOf(g0Var) >= g.this.f346p) ? g.this.q(obj, pVar) : g0Var.N();
        }

        @Override // androidx.compose.ui.layout.i
        public b1.q Y(int i5, int i6, Map map, u3.l lVar) {
            return this.f357m.Y(i5, i6, map, lVar);
        }

        @Override // androidx.compose.ui.layout.i
        public b1.q f0(int i5, int i6, Map map, u3.l lVar, u3.l lVar2) {
            return this.f357m.f0(i5, i6, map, lVar, lVar2);
        }

        @Override // y1.k
        public float g0(long j5) {
            return this.f357m.g0(j5);
        }

        @Override // y1.d
        public float getDensity() {
            return this.f357m.getDensity();
        }

        @Override // b1.h
        public y1.s getLayoutDirection() {
            return this.f357m.getLayoutDirection();
        }

        @Override // y1.d
        public int o0(float f5) {
            return this.f357m.o0(f5);
        }

        @Override // y1.d
        public long t0(long j5) {
            return this.f357m.t0(j5);
        }

        @Override // y1.d
        public float x0(long j5) {
            return this.f357m.x0(j5);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class c implements b1.s {

        /* renamed from: m, reason: collision with root package name */
        private y1.s f367m = y1.s.f6145n;

        /* renamed from: n, reason: collision with root package name */
        private float f368n;

        /* renamed from: o, reason: collision with root package name */
        private float f369o;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a implements b1.q {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f371a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f372b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map f373c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ u3.l f374d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f375e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ g f376f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ u3.l f377g;

            a(int i5, int i6, Map map, u3.l lVar, c cVar, g gVar, u3.l lVar2) {
                this.f371a = i5;
                this.f372b = i6;
                this.f373c = map;
                this.f374d = lVar;
                this.f375e = cVar;
                this.f376f = gVar;
                this.f377g = lVar2;
            }

            @Override // b1.q
            public void A() {
                q0 q0VarB2;
                if (!this.f375e.O() || (q0VarB2 = this.f376f.f343m.X().b2()) == null) {
                    this.f377g.i(this.f376f.f343m.X().h1());
                } else {
                    this.f377g.i(q0VarB2.h1());
                }
            }

            @Override // b1.q
            public u3.l B() {
                return this.f374d;
            }

            @Override // b1.q
            public int a() {
                return this.f372b;
            }

            @Override // b1.q
            public int b() {
                return this.f371a;
            }

            @Override // b1.q
            public Map z() {
                return this.f373c;
            }
        }

        public c() {
        }

        @Override // y1.k
        public float J() {
            return this.f369o;
        }

        @Override // b1.h
        public boolean O() {
            return g.this.f343m.e0() == g0.e.f1670p || g.this.f343m.e0() == g0.e.f1668n;
        }

        @Override // b1.s
        public List V(Object obj, u3.p pVar) {
            return g.this.O(obj, pVar);
        }

        public void d(float f5) {
            this.f368n = f5;
        }

        @Override // androidx.compose.ui.layout.i
        public b1.q f0(int i5, int i6, Map map, u3.l lVar, u3.l lVar2) {
            if (!((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0)) {
                a1.a.b("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(i5, i6, map, lVar, this, g.this, lVar2);
        }

        @Override // y1.d
        public float getDensity() {
            return this.f368n;
        }

        @Override // b1.h
        public y1.s getLayoutDirection() {
            return this.f367m;
        }

        public void v(float f5) {
            this.f369o = f5;
        }

        public void w(y1.s sVar) {
            this.f367m = sVar;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d extends g0.f {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ u3.p f379c;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class a implements b1.q {

            /* renamed from: a, reason: collision with root package name */
            private final /* synthetic */ b1.q f380a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f381b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f382c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ b1.q f383d;

            public a(b1.q qVar, g gVar, int i5, b1.q qVar2) {
                this.f381b = gVar;
                this.f382c = i5;
                this.f383d = qVar2;
                this.f380a = qVar;
            }

            @Override // b1.q
            public void A() {
                this.f381b.f347q = this.f382c;
                this.f383d.A();
                this.f381b.z();
            }

            @Override // b1.q
            public u3.l B() {
                return this.f380a.B();
            }

            @Override // b1.q
            public int a() {
                return this.f380a.a();
            }

            @Override // b1.q
            public int b() {
                return this.f380a.b();
            }

            @Override // b1.q
            public Map z() {
                return this.f380a.z();
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public static final class b implements b1.q {

            /* renamed from: a, reason: collision with root package name */
            private final /* synthetic */ b1.q f384a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f385b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f386c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ b1.q f387d;

            public b(b1.q qVar, g gVar, int i5, b1.q qVar2) {
                this.f385b = gVar;
                this.f386c = i5;
                this.f387d = qVar2;
                this.f384a = qVar;
            }

            @Override // b1.q
            public void A() {
                this.f385b.f346p = this.f386c;
                this.f387d.A();
                g gVar = this.f385b;
                gVar.x(gVar.f346p);
            }

            @Override // b1.q
            public u3.l B() {
                return this.f384a.B();
            }

            @Override // b1.q
            public int a() {
                return this.f384a.a();
            }

            @Override // b1.q
            public int b() {
                return this.f384a.b();
            }

            @Override // b1.q
            public Map z() {
                return this.f384a.z();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(u3.p pVar, String str) {
            super(str);
            this.f379c = pVar;
        }

        @Override // b1.p
        public b1.q a(i iVar, List list, long j5) {
            g.this.f350t.w(iVar.getLayoutDirection());
            g.this.f350t.d(iVar.getDensity());
            g.this.f350t.v(iVar.J());
            if (iVar.O() || g.this.f343m.i0() == null) {
                g.this.f346p = 0;
                b1.q qVar = (b1.q) this.f379c.f(g.this.f350t, y1.b.a(j5));
                return new b(qVar, g.this, g.this.f346p, qVar);
            }
            g.this.f347q = 0;
            b1.q qVar2 = (b1.q) this.f379c.f(g.this.f351u, y1.b.a(j5));
            return new a(qVar2, g.this, g.this.f347q, qVar2);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f implements v.a {

        /* renamed from: a, reason: collision with root package name */
        private final e0 f388a = i.p.b();

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f390c;

        f(Object obj) {
            this.f390c = obj;
        }

        @Override // androidx.compose.ui.layout.v.a
        public void a() {
            g.this.y(this.f390c);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: androidx.compose.ui.layout.g$g, reason: collision with other inner class name */
    static final class C0006g extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ b f391n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0006g(b bVar) {
            super(0);
            this.f391n = bVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            o3 o3VarC;
            if (this.f391n.a() || (o3VarC = this.f391n.c()) == null) {
                return;
            }
            o3VarC.deactivate();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class h extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ b f392n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f393o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b bVar, u3.p pVar) {
            super(2);
            this.f392n = bVar;
            this.f393o = pVar;
        }

        public final void c(v.l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(1524156494, i5, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
            }
            boolean zA = this.f392n.a();
            u3.p pVar = this.f393o;
            lVar.N(207, Boolean.valueOf(zA));
            boolean zC = lVar.c(zA);
            if (zA) {
                pVar.f(lVar, 0);
            } else {
                lVar.w(zC);
            }
            lVar.d();
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public g(g0 g0Var, w wVar) {
        this.f343m = g0Var;
        this.f345o = wVar;
    }

    private final i1 B() {
        if (i0.g.f2735h) {
            return k0.b(this.f343m).getOutOfFrameExecutor();
        }
        return null;
    }

    private final Object C(List list, int i5) {
        Object objE = this.f348r.e((g0) list.get(i5));
        v3.n.b(objE);
        return ((b) objE).h();
    }

    private final void E(boolean z4) {
        this.A = 0;
        this.f352v.k();
        List listS = this.f343m.S();
        int size = listS.size();
        if (this.f356z != size) {
            this.f356z = size;
            l.a aVar = f0.l.f2063e;
            f0.l lVarD = aVar.d();
            u3.l lVarG = lVarD != null ? lVarD.g() : null;
            f0.l lVarE = aVar.e(lVarD);
            for (int i5 = 0; i5 < size; i5++) {
                try {
                    g0 g0Var = (g0) listS.get(i5);
                    b bVar = (b) this.f348r.e(g0Var);
                    if (bVar != null && bVar.a()) {
                        K(g0Var);
                        L(bVar, z4);
                        bVar.q(u.f421a);
                    }
                } catch (Throwable th) {
                    aVar.l(lVarD, lVarE, lVarG);
                    throw th;
                }
            }
            i3.x xVar = i3.x.f2830a;
            aVar.l(lVarD, lVarE, lVarG);
            this.f349s.k();
        }
        D();
    }

    private final void F(int i5, int i6, int i7) {
        g0 g0Var = this.f343m;
        g0Var.C = true;
        this.f343m.d1(i5, i6, i7);
        i3.x xVar = i3.x.f2830a;
        g0Var.C = false;
    }

    static /* synthetic */ void G(g gVar, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            i7 = 1;
        }
        gVar.F(i5, i6, i7);
    }

    private final void J(Object obj, u3.p pVar, boolean z4) {
        if (this.f343m.w()) {
            D();
            if (this.f349s.c(obj)) {
                return;
            }
            this.f354x.t(obj);
            m0 m0Var = this.f352v;
            Object objE = m0Var.e(obj);
            if (objE == null) {
                objE = R(obj);
                if (objE != null) {
                    F(this.f343m.S().indexOf(objE), this.f343m.S().size(), 1);
                    this.A++;
                } else {
                    objE = t(this.f343m.S().size());
                    this.A++;
                }
                m0Var.w(obj, objE);
            }
            Q((g0) objE, obj, z4, pVar);
        }
    }

    private final void K(g0 g0Var) {
        t0 t0VarK0 = g0Var.k0();
        g0.g gVar = g0.g.f1677o;
        t0VarK0.G1(gVar);
        r0 r0VarH0 = g0Var.h0();
        if (r0VarH0 != null) {
            r0VarH0.E1(gVar);
        }
    }

    private final void L(b bVar, boolean z4) {
        o3 o3VarC;
        if (z4 || !bVar.b()) {
            bVar.j(n4.c(Boolean.FALSE, null, 2, null));
        } else {
            bVar.i(false);
        }
        if (bVar.g() != null) {
            r(bVar);
            return;
        }
        if (z4) {
            o3 o3VarC2 = bVar.c();
            if (o3VarC2 != null) {
                o3VarC2.deactivate();
                return;
            }
            return;
        }
        i1 i1VarB = B();
        if (i1VarB != null) {
            v(bVar, i1VarB);
        } else {
            if (bVar.b() || (o3VarC = bVar.c()) == null) {
                return;
            }
            o3VarC.deactivate();
        }
    }

    private final void P(g0 g0Var, b bVar, boolean z4) {
        if (!(bVar.g() == null)) {
            a1.a.a("new subcompose call while paused composition is still active");
        }
        l.a aVar = f0.l.f2063e;
        f0.l lVarD = aVar.d();
        u3.l lVarG = lVarD != null ? lVarD.g() : null;
        f0.l lVarE = aVar.e(lVarD);
        try {
            g0 g0Var2 = this.f343m;
            g0Var2.C = true;
            o3 o3VarC = bVar.c();
            v.x xVar = this.f344n;
            if (xVar == null) {
                a1.a.c("parent composition reference not set");
                throw new i3.f();
            }
            if (o3VarC == null || o3VarC.A()) {
                o3VarC = z4 ? v2.a(g0Var, xVar) : v2.b(g0Var, xVar);
            }
            bVar.l(o3VarC);
            u3.p pVarD = bVar.d();
            if (B() != null) {
                bVar.k(false);
            } else {
                bVar.k(true);
                pVarD = d0.f.b(1524156494, true, new h(bVar, pVarD));
            }
            if (z4) {
                v3.n.c(o3VarC, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (bVar.f()) {
                    bVar.p(((g2) o3VarC).t(pVarD));
                } else {
                    bVar.p(((g2) o3VarC).z(pVarD));
                }
            } else if (bVar.f()) {
                o3VarC.d(pVarD);
            } else {
                o3VarC.j(pVarD);
            }
            bVar.o(false);
            i3.x xVar2 = i3.x.f2830a;
            g0Var2.C = false;
            aVar.l(lVarD, lVarE, lVarG);
        } catch (Throwable th) {
            aVar.l(lVarD, lVarE, lVarG);
            throw th;
        }
    }

    private final void Q(g0 g0Var, Object obj, boolean z4, u3.p pVar) {
        m0 m0Var = this.f348r;
        Object objE = m0Var.e(g0Var);
        if (objE == null) {
            b bVar = new b(obj, b1.e.f1329a.a(), null, 4, null);
            m0Var.w(g0Var, bVar);
            objE = bVar;
        }
        b bVar2 = (b) objE;
        boolean z5 = bVar2.d() != pVar;
        if (bVar2.g() != null) {
            if (z5) {
                r(bVar2);
            } else if (z4) {
                return;
            } else {
                o(bVar2, true);
            }
        }
        o3 o3VarC = bVar2.c();
        boolean zR = o3VarC != null ? o3VarC.r() : true;
        if (z5 || zR || bVar2.e()) {
            bVar2.m(pVar);
            P(g0Var, bVar2, z4);
            bVar2.n(false);
        }
    }

    private final g0 R(Object obj) {
        int i5;
        if (this.f356z == 0) {
            return null;
        }
        List listS = this.f343m.S();
        int size = listS.size() - this.A;
        int i6 = size - this.f356z;
        int i7 = size - 1;
        int i8 = i7;
        while (true) {
            if (i8 < i6) {
                i5 = -1;
                break;
            }
            if (v3.n.a(C(listS, i8), obj)) {
                i5 = i8;
                break;
            }
            i8--;
        }
        if (i5 == -1) {
            while (i7 >= i6) {
                Object objE = this.f348r.e((g0) listS.get(i7));
                v3.n.b(objE);
                b bVar = (b) objE;
                if (bVar.h() == u.f421a || this.f345o.b(obj, bVar.h())) {
                    bVar.q(obj);
                    i8 = i7;
                    i5 = i8;
                    break;
                }
                i7--;
            }
            i8 = i7;
        }
        if (i5 == -1) {
            return null;
        }
        if (i8 != i6) {
            F(i8, i6, 1);
        }
        this.f356z--;
        g0 g0Var = (g0) listS.get(i6);
        Object objE2 = this.f348r.e(g0Var);
        v3.n.b(objE2);
        b bVar2 = (b) objE2;
        bVar2.j(n4.c(Boolean.TRUE, null, 2, null));
        bVar2.o(true);
        bVar2.n(true);
        return g0Var;
    }

    private final void o(b bVar, boolean z4) {
        j2 j2VarG = bVar.g();
        if (j2VarG != null) {
            l.a aVar = f0.l.f2063e;
            f0.l lVarD = aVar.d();
            u3.l lVarG = lVarD != null ? lVarD.g() : null;
            f0.l lVarE = aVar.e(lVarD);
            try {
                g0 g0Var = this.f343m;
                g0Var.C = true;
                if (z4) {
                    while (!j2VarG.c()) {
                        j2VarG.a(new s3() { // from class: b1.l
                            @Override // v.s3
                            public final boolean a() {
                                return androidx.compose.ui.layout.g.p();
                            }
                        });
                    }
                }
                j2VarG.b();
                bVar.p(null);
                i3.x xVar = i3.x.f2830a;
                g0Var.C = false;
                aVar.l(lVarD, lVarE, lVarG);
            } catch (Throwable th) {
                aVar.l(lVarD, lVarE, lVarG);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List q(Object obj, u3.p pVar) {
        if (!(this.f355y.k() >= this.f347q)) {
            a1.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int iK = this.f355y.k();
        int i5 = this.f347q;
        if (iK == i5) {
            this.f355y.b(obj);
        } else {
            this.f355y.t(i5, obj);
        }
        this.f347q++;
        if (this.f352v.b(obj)) {
            g0 g0Var = (g0) this.f352v.e(obj);
            b bVar = g0Var != null ? (b) this.f348r.e(g0Var) : null;
            if (bVar != null && bVar.e()) {
                Q(g0Var, obj, false, pVar);
            }
        } else {
            this.f354x.w(obj, I(obj, pVar));
            if (this.f343m.e0() == g0.e.f1669o) {
                this.f343m.q1(true);
            } else {
                g0.t1(this.f343m, true, false, false, 6, null);
            }
        }
        g0 g0Var2 = (g0) this.f352v.e(obj);
        if (g0Var2 != null) {
            List listA1 = g0Var2.k0().a1();
            int size = listA1.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((t0) listA1.get(i6)).q1();
            }
            if (listA1 != null) {
                return listA1;
            }
        }
        return j3.q.k();
    }

    private final void r(b bVar) {
        j2 j2VarG = bVar.g();
        if (j2VarG != null) {
            j2VarG.cancel();
            bVar.p(null);
            o3 o3VarC = bVar.c();
            if (o3VarC != null) {
                o3VarC.a();
            }
            bVar.l(null);
        }
    }

    private final g0 t(int i5) {
        g0 g0Var = new g0(true, 0, 2, null);
        g0 g0Var2 = this.f343m;
        g0Var2.C = true;
        this.f343m.K0(i5, g0Var);
        i3.x xVar = i3.x.f2830a;
        g0Var2.C = false;
        return g0Var;
    }

    private final v.a u(Object obj) {
        return !this.f343m.w() ? new e() : new f(obj);
    }

    private final void v(b bVar, i1 i1Var) {
        i1Var.z(new C0006g(bVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void w() {
        /*
            r15 = this;
            d1.g0 r0 = r15.f343m
            r1 = 1
            d1.g0.t(r0, r1)
            i.m0 r1 = r15.f348r
            java.lang.Object[] r2 = r1.f2676c
            long[] r1 = r1.f2674a
            int r3 = r1.length
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L53
            r5 = r4
        L13:
            r6 = r1[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L4e
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L2d:
            if (r10 >= r8) goto L4c
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L48
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r2[r11]
            androidx.compose.ui.layout.g$b r11 = (androidx.compose.ui.layout.g.b) r11
            v.o3 r11 = r11.c()
            if (r11 == 0) goto L48
            r11.a()
        L48:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2d
        L4c:
            if (r8 != r9) goto L53
        L4e:
            if (r5 == r3) goto L53
            int r5 = r5 + 1
            goto L13
        L53:
            d1.g0 r1 = r15.f343m
            r1.n1()
            i3.x r1 = i3.x.f2830a
            d1.g0.t(r0, r4)
            i.m0 r0 = r15.f348r
            r0.k()
            i.m0 r0 = r15.f349s
            r0.k()
            r15.A = r4
            r15.f356z = r4
            i.m0 r0 = r15.f352v
            r0.k()
            r15.D()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.g.w():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Object obj) {
        D();
        g0 g0Var = (g0) this.f352v.t(obj);
        if (g0Var != null) {
            if (!(this.A > 0)) {
                a1.a.b("No pre-composed items to dispose");
            }
            int iIndexOf = this.f343m.S().indexOf(g0Var);
            if (!(iIndexOf >= this.f343m.S().size() - this.A)) {
                a1.a.b("Item is not in pre-composed item range");
            }
            this.f356z++;
            this.A--;
            b bVar = (b) this.f348r.e(g0Var);
            if (bVar != null) {
                r(bVar);
            }
            int size = (this.f343m.S().size() - this.A) - this.f356z;
            F(iIndexOf, size, 1);
            x(size);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        m0 m0Var = this.f354x;
        long[] jArr = m0Var.f2674a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        int i8 = (i5 << 3) + i7;
                        Object obj = m0Var.f2675b[i8];
                        v.a aVar = (v.a) m0Var.f2676c[i8];
                        int iL = this.f355y.l(obj);
                        if (iL < 0 || iL >= this.f347q) {
                            aVar.a();
                            m0Var.u(i8);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A() {
        /*
            r14 = this;
            d1.g0 r0 = r14.f343m
            java.util.List r0 = r0.S()
            int r0 = r0.size()
            int r1 = r14.f356z
            if (r1 == r0) goto L83
            i.m0 r0 = r14.f348r
            java.lang.Object[] r1 = r0.f2676c
            long[] r0 = r0.f2674a
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L56
            r3 = 0
            r4 = r3
        L1b:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L51
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L35:
            if (r9 >= r7) goto L4f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4b
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.layout.g$b r10 = (androidx.compose.ui.layout.g.b) r10
            r11 = 1
            r10.n(r11)
        L4b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L4f:
            if (r7 != r8) goto L56
        L51:
            if (r4 == r2) goto L56
            int r4 = r4 + 1
            goto L1b
        L56:
            d1.g0 r0 = r14.f343m
            d1.g0 r0 = r0.i0()
            if (r0 == 0) goto L71
            d1.g0 r0 = r14.f343m
            boolean r0 = r0.g0()
            if (r0 != 0) goto L83
            d1.g0 r1 = r14.f343m
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            d1.g0.t1(r1, r2, r3, r4, r5, r6)
            return
        L71:
            d1.g0 r0 = r14.f343m
            boolean r0 = r0.l0()
            if (r0 != 0) goto L83
            d1.g0 r1 = r14.f343m
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            d1.g0.x1(r1, r2, r3, r4, r5, r6)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.g.A():void");
    }

    public final void D() {
        int size = this.f343m.S().size();
        if (!(this.f348r.g() == size)) {
            a1.a.a("Inconsistency between the count of nodes tracked by the state (" + this.f348r.g() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.f356z) - this.A >= 0)) {
            a1.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.f356z + ". Precomposed children " + this.A);
        }
        if (this.f352v.g() == this.A) {
            return;
        }
        a1.a.a("Incorrect state. Precomposed children " + this.A + ". Map size " + this.f352v.g());
    }

    public void H() {
        E(false);
    }

    public final v.a I(Object obj, u3.p pVar) {
        J(obj, pVar, false);
        return u(obj);
    }

    public final void M(v.x xVar) {
        this.f344n = xVar;
    }

    public final void N(w wVar) {
        if (this.f345o != wVar) {
            this.f345o = wVar;
            E(false);
            g0.x1(this.f343m, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List O(java.lang.Object r13, u3.p r14) {
        /*
            r12 = this;
            r12.D()
            d1.g0 r0 = r12.f343m
            d1.g0$e r0 = r0.e0()
            d1.g0$e r1 = d1.g0.e.f1667m
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L1e
            d1.g0$e r4 = d1.g0.e.f1669o
            if (r0 == r4) goto L1e
            d1.g0$e r4 = d1.g0.e.f1668n
            if (r0 == r4) goto L1e
            d1.g0$e r4 = d1.g0.e.f1670p
            if (r0 != r4) goto L1c
            goto L1e
        L1c:
            r4 = r3
            goto L1f
        L1e:
            r4 = r2
        L1f:
            if (r4 != 0) goto L26
            java.lang.String r4 = "subcompose can only be used inside the measure or layout blocks"
            a1.a.b(r4)
        L26:
            i.m0 r4 = r12.f349s
            java.lang.Object r5 = r4.e(r13)
            if (r5 != 0) goto L5c
            i.m0 r5 = r12.f352v
            java.lang.Object r5 = r5.t(r13)
            d1.g0 r5 = (d1.g0) r5
            if (r5 == 0) goto L4d
            int r6 = r12.A
            if (r6 <= 0) goto L3e
            r6 = r2
            goto L3f
        L3e:
            r6 = r3
        L3f:
            if (r6 != 0) goto L46
            java.lang.String r6 = "Check failed."
            a1.a.b(r6)
        L46:
            int r6 = r12.A
            int r6 = r6 + (-1)
            r12.A = r6
            goto L59
        L4d:
            d1.g0 r5 = r12.R(r13)
            if (r5 != 0) goto L59
            int r5 = r12.f346p
            d1.g0 r5 = r12.t(r5)
        L59:
            r4.w(r13, r5)
        L5c:
            d1.g0 r5 = (d1.g0) r5
            d1.g0 r4 = r12.f343m
            java.util.List r4 = r4.S()
            int r6 = r12.f346p
            java.lang.Object r4 = j3.q.I(r4, r6)
            if (r4 == r5) goto La4
            d1.g0 r4 = r12.f343m
            java.util.List r4 = r4.S()
            int r7 = r4.indexOf(r5)
            int r4 = r12.f346p
            if (r7 < r4) goto L7c
            r4 = r2
            goto L7d
        L7c:
            r4 = r3
        L7d:
            if (r4 != 0) goto L98
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "Key \""
            r4.append(r6)
            r4.append(r13)
            java.lang.String r6 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            a1.a.a(r4)
        L98:
            int r8 = r12.f346p
            if (r8 == r7) goto La4
            r10 = 4
            r11 = 0
            r9 = 0
            r6 = r12
            G(r6, r7, r8, r9, r10, r11)
            goto La5
        La4:
            r6 = r12
        La5:
            int r4 = r6.f346p
            int r4 = r4 + r2
            r6.f346p = r4
            r12.Q(r5, r13, r3, r14)
            if (r0 == r1) goto Lb9
            d1.g0$e r13 = d1.g0.e.f1669o
            if (r0 != r13) goto Lb4
            goto Lb9
        Lb4:
            java.util.List r13 = r5.M()
            return r13
        Lb9:
            java.util.List r13 = r5.N()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.g.O(java.lang.Object, u3.p):java.util.List");
    }

    @Override // v.h
    public void i() {
        w();
    }

    @Override // v.h
    public void l() {
        E(true);
    }

    public final b1.p s(u3.p pVar) {
        return new d(pVar, this.B);
    }

    public final void x(int i5) {
        boolean z4 = false;
        this.f356z = 0;
        List listS = this.f343m.S();
        int size = (listS.size() - this.A) - 1;
        if (i5 <= size) {
            this.f353w.clear();
            if (i5 <= size) {
                int i6 = i5;
                while (true) {
                    this.f353w.add(C(listS, i6));
                    if (i6 == size) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f345o.a(this.f353w);
            l.a aVar = f0.l.f2063e;
            f0.l lVarD = aVar.d();
            u3.l lVarG = lVarD != null ? lVarD.g() : null;
            f0.l lVarE = aVar.e(lVarD);
            boolean z5 = false;
            while (size >= i5) {
                try {
                    g0 g0Var = (g0) listS.get(size);
                    Object objE = this.f348r.e(g0Var);
                    v3.n.b(objE);
                    b bVar = (b) objE;
                    Object objH = bVar.h();
                    if (this.f353w.contains(objH)) {
                        this.f356z++;
                        if (bVar.a()) {
                            K(g0Var);
                            L(bVar, false);
                            if (bVar.b()) {
                                z5 = true;
                            }
                        }
                    } else {
                        g0 g0Var2 = this.f343m;
                        g0Var2.C = true;
                        this.f348r.t(g0Var);
                        o3 o3VarC = bVar.c();
                        if (o3VarC != null) {
                            o3VarC.a();
                        }
                        this.f343m.o1(size, 1);
                        i3.x xVar = i3.x.f2830a;
                        g0Var2.C = false;
                    }
                    this.f349s.t(objH);
                    size--;
                } catch (Throwable th) {
                    aVar.l(lVarD, lVarE, lVarG);
                    throw th;
                }
            }
            i3.x xVar2 = i3.x.f2830a;
            aVar.l(lVarD, lVarE, lVarG);
            z4 = z5;
        }
        if (z4) {
            f0.l.f2063e.m();
        }
        D();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Object f359a;

        /* renamed from: b, reason: collision with root package name */
        private u3.p f360b;

        /* renamed from: c, reason: collision with root package name */
        private o3 f361c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f362d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f363e;

        /* renamed from: f, reason: collision with root package name */
        private j2 f364f;

        /* renamed from: g, reason: collision with root package name */
        private v1 f365g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f366h;

        public b(Object obj, u3.p pVar, o3 o3Var) {
            this.f359a = obj;
            this.f360b = pVar;
            this.f361c = o3Var;
            this.f365g = n4.c(Boolean.TRUE, null, 2, null);
        }

        public final boolean a() {
            return ((Boolean) this.f365g.getValue()).booleanValue();
        }

        public final boolean b() {
            return this.f366h;
        }

        public final o3 c() {
            return this.f361c;
        }

        public final u3.p d() {
            return this.f360b;
        }

        public final boolean e() {
            return this.f362d;
        }

        public final boolean f() {
            return this.f363e;
        }

        public final j2 g() {
            return this.f364f;
        }

        public final Object h() {
            return this.f359a;
        }

        public final void i(boolean z4) {
            this.f365g.setValue(Boolean.valueOf(z4));
        }

        public final void j(v1 v1Var) {
            this.f365g = v1Var;
        }

        public final void k(boolean z4) {
            this.f366h = z4;
        }

        public final void l(o3 o3Var) {
            this.f361c = o3Var;
        }

        public final void m(u3.p pVar) {
            this.f360b = pVar;
        }

        public final void n(boolean z4) {
            this.f362d = z4;
        }

        public final void o(boolean z4) {
            this.f363e = z4;
        }

        public final void p(j2 j2Var) {
            this.f364f = j2Var;
        }

        public final void q(Object obj) {
            this.f359a = obj;
        }

        public /* synthetic */ b(Object obj, u3.p pVar, o3 o3Var, int i5, v3.h hVar) {
            this(obj, pVar, (i5 & 4) != 0 ? null : o3Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e implements v.a {
        e() {
        }

        @Override // androidx.compose.ui.layout.v.a
        public void a() {
        }
    }
}
