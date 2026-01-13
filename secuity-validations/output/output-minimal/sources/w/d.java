package w;

import java.util.List;
import v.a2;
import v.l3;
import v.n3;
import v.r1;
import v.u3;
import v.w2;
import v.x3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final int f5645a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5646b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final a f5647c = new a();

        private a() {
            super(1, 0, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.A(eVar.getInt(0));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final a0 f5648c = new a0();

        /* JADX WARN: Illegal instructions before constructor call */
        private a0() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            l3Var.a((u3.a) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final b f5649c = new b();

        private b() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v.b bVar = (v.b) eVar.a(t.a(0));
            Object objA = eVar.a(t.a(1));
            if (objA instanceof n3) {
                l3Var.g((n3) objA);
            }
            x3Var.D(bVar, objA);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final b0 f5650c = new b0();

        /* JADX WARN: Illegal instructions before constructor call */
        private b0() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.U0();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final c f5651c = new c();

        private c() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            d0.h hVar = (d0.h) eVar.a(t.a(1));
            int iA = hVar != null ? hVar.a() : 0;
            w.a aVar = (w.a) eVar.a(t.a(0));
            if (iA > 0) {
                dVar = new a2(dVar, iA);
            }
            aVar.b(dVar, x3Var, l3Var, fVar != null ? w.h.k(fVar, x3Var) : null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final c0 f5652c = new c0();

        /* JADX WARN: Illegal instructions before constructor call */
        private c0() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            l3Var.h((w2) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: w.d$d, reason: collision with other inner class name */
    public static final class C0091d extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final C0091d f5653c = new C0091d();

        private C0091d() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            int iA = ((d0.h) eVar.a(t.a(0))).a();
            List list = (List) eVar.a(t.a(1));
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                Object obj = list.get(i5);
                v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                int i6 = iA + i5;
                dVar.c(i6, obj);
                dVar.g(i6, obj);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final d0 f5654c = new d0();

        private d0() {
            super(1, 0, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            int i5 = eVar.getInt(0);
            int iA0 = x3Var.a0();
            int iA1 = x3Var.a1(iA0);
            int iZ0 = x3Var.Z0(iA0);
            for (int iMax = Math.max(iA1, iZ0 - i5); iMax < iZ0; iMax++) {
                Object obj = x3Var.f5549c[x3Var.P(iMax)];
                if (obj instanceof n3) {
                    l3Var.f((n3) obj);
                } else if (obj instanceof w2) {
                    ((w2) obj).A();
                }
            }
            x3Var.h1(i5);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final e f5655c = new e();

        private e() {
            super(0, 4, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            r1 r1Var = (r1) eVar.a(t.a(2));
            v.x xVar = (v.x) eVar.a(t.a(1));
            xVar.n(r1Var);
            v.v.u("Could not resolve state for movable content");
            throw new i3.f();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final e0 f5656c = new e0();

        private e0() {
            super(1, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            Object objA = eVar.a(t.a(0));
            v.b bVar = (v.b) eVar.a(t.a(1));
            int i5 = eVar.getInt(0);
            if (objA instanceof n3) {
                l3Var.g((n3) objA);
            }
            Object objQ0 = x3Var.Q0(x3Var.C(bVar), i5, objA);
            if (objQ0 instanceof n3) {
                l3Var.f((n3) objQ0);
            } else if (objQ0 instanceof w2) {
                ((w2) objQ0).A();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final f f5657c = new f();

        /* JADX WARN: Illegal instructions before constructor call */
        private f() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v.v.v(x3Var, l3Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class f0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final f0 f5658c = new f0();

        /* JADX WARN: Illegal instructions before constructor call */
        private f0() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.l1(eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class g extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final g f5659c = new g();

        private g() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            d0.h hVar = (d0.h) eVar.a(t.a(0));
            v.b bVar = (v.b) eVar.a(t.a(1));
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            hVar.b(w.h.i(x3Var, bVar, dVar));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class g0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final g0 f5660c = new g0();

        private g0() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            dVar.i((u3.p) eVar.a(t.a(1)), eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class h extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final h f5661c = new h();

        /* JADX WARN: Illegal instructions before constructor call */
        private h() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            for (Object obj : (Object[]) eVar.a(t.a(0))) {
                dVar.d(obj);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class h0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final h0 f5662c = new h0();

        /* JADX WARN: Illegal instructions before constructor call */
        private h0() {
            int i5 = 1;
            super(i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            Object objA = eVar.a(t.a(0));
            int i5 = eVar.getInt(0);
            if (objA instanceof n3) {
                l3Var.g((n3) objA);
            }
            Object objQ0 = x3Var.Q0(x3Var.Z(), i5, objA);
            if (objQ0 instanceof n3) {
                l3Var.f((n3) objQ0);
            } else if (objQ0 instanceof w2) {
                ((w2) objQ0).A();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class i extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final i f5663c = new i();

        private i() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            ((u3.l) eVar.a(t.a(0))).i((v.w) eVar.a(t.a(1)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class i0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final i0 f5664c = new i0();

        private i0() {
            super(1, 0, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            int i5 = eVar.getInt(0);
            for (int i6 = 0; i6 < i5; i6++) {
                dVar.k();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class j extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final j f5665c = new j();

        /* JADX WARN: Illegal instructions before constructor call */
        private j() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.R();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class j0 extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final j0 f5666c = new j0();

        /* JADX WARN: Illegal instructions before constructor call */
        private j0() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            dVar.e();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class k extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final k f5667c = new k();

        /* JADX WARN: Illegal instructions before constructor call */
        private k() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            w.h.j(x3Var, dVar, 0);
            x3Var.R();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class l extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final l f5668c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        private l() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            l3Var.d((w2) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class m extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final m f5669c = new m();

        /* JADX WARN: Illegal instructions before constructor call */
        private m() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.U((v.b) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class n extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final n f5670c = new n();

        /* JADX WARN: Illegal instructions before constructor call */
        private n() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.T(0);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class o extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final o f5671c = new o();

        private o() {
            super(1, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            Object objA = ((u3.a) eVar.a(t.a(0))).a();
            v.b bVar = (v.b) eVar.a(t.a(1));
            int i5 = eVar.getInt(0);
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            x3Var.q1(bVar, objA);
            dVar.g(i5, objA);
            dVar.d(objA);
        }

        @Override // w.d
        protected v.b c(w.e eVar, x3 x3Var) {
            return (v.b) eVar.a(t.a(1));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class p extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final p f5672c = new p();

        private p() {
            super(0, 2, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            u3 u3Var = (u3) eVar.a(t.a(1));
            v.b bVar = (v.b) eVar.a(t.a(0));
            x3Var.F();
            x3Var.t0(u3Var, bVar.d(u3Var), false);
            x3Var.S();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class q extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final q f5673c = new q();

        private q() {
            super(0, 3, 1, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            w.f fVarK;
            u3 u3Var = (u3) eVar.a(t.a(1));
            v.b bVar = (v.b) eVar.a(t.a(0));
            w.c cVar = (w.c) eVar.a(t.a(2));
            x3 x3VarX = u3Var.x();
            if (fVar != null) {
                try {
                    fVarK = w.h.k(fVar, x3Var);
                } catch (Throwable th) {
                    x3VarX.J(false);
                    throw th;
                }
            } else {
                fVarK = null;
            }
            cVar.d(dVar, x3VarX, l3Var, fVarK);
            i3.x xVar = i3.x.f2830a;
            x3VarX.J(true);
            x3Var.F();
            x3Var.t0(u3Var, bVar.d(u3Var), false);
            x3Var.S();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class r extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final r f5674c = new r();

        private r() {
            super(1, 0, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.u0(eVar.getInt(0));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class s extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final s f5675c = new s();

        private s() {
            super(3, 0, 2, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            dVar.j(eVar.getInt(0), eVar.getInt(1), eVar.getInt(2));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class u extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final u f5676c = new u();

        /* JADX WARN: Illegal instructions before constructor call */
        private u() {
            int i5 = 1;
            super(i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v.b bVar = (v.b) eVar.a(t.a(0));
            int i5 = eVar.getInt(0);
            dVar.k();
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            dVar.c(i5, x3Var.z0(bVar));
        }

        @Override // w.d
        protected v.b c(w.e eVar, x3 x3Var) {
            return (v.b) eVar.a(t.a(0));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class v extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final v f5677c = new v();

        /* JADX WARN: Illegal instructions before constructor call */
        private v() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            l3Var.g((n3) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class w extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final w f5678c = new w();

        /* JADX WARN: Illegal instructions before constructor call */
        private w() {
            int i5 = 1;
            super(0, i5, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            l3Var.c((w2) eVar.a(t.a(0)));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class x extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final x f5679c = new x();

        /* JADX WARN: Illegal instructions before constructor call */
        private x() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            v.v.O(x3Var, l3Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class y extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final y f5680c = new y();

        /* JADX WARN: Illegal instructions before constructor call */
        private y() {
            int i5 = 2;
            super(i5, 0, i5, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            dVar.b(eVar.getInt(0), eVar.getInt(1));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class z extends d {

        /* renamed from: c, reason: collision with root package name */
        public static final z f5681c = new z();

        /* JADX WARN: Illegal instructions before constructor call */
        private z() {
            int i5 = 0;
            super(i5, i5, 3, null);
        }

        @Override // w.d
        protected void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) {
            x3Var.M0();
        }
    }

    public /* synthetic */ d(int i5, int i6, v3.h hVar) {
        this(i5, i6);
    }

    protected abstract void a(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar);

    public final void b(w.e eVar, v.d dVar, x3 x3Var, l3 l3Var, w.f fVar) throws Throwable {
        v.b bVarC = c(eVar, x3Var);
        try {
            a(eVar, dVar, x3Var, l3Var, fVar);
        } catch (Throwable th) {
            throw w.h.f(th, fVar, x3Var, bVarC);
        }
    }

    protected v.b c(w.e eVar, x3 x3Var) {
        return null;
    }

    public final int d() {
        return this.f5645a;
    }

    public final String e() {
        String strB = v3.a0.b(getClass()).b();
        return strB == null ? "" : strB;
    }

    public final int f() {
        return this.f5646b;
    }

    public String toString() {
        return e();
    }

    private d(int i5, int i6) {
        this.f5645a = i5;
        this.f5646b = i6;
    }

    public /* synthetic */ d(int i5, int i6, int i7, v3.h hVar) {
        this((i7 & 1) != 0 ? 0 : i5, (i7 & 2) != 0 ? 0 : i6, null);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class t {
        public static int a(int i5) {
            return i5;
        }
    }
}
