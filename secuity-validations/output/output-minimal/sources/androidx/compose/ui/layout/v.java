package androidx.compose.ui.layout;

import d1.g0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final w f432a;

    /* renamed from: b, reason: collision with root package name */
    private g f433b;

    /* renamed from: c, reason: collision with root package name */
    private final u3.p f434c;

    /* renamed from: d, reason: collision with root package name */
    private final u3.p f435d;

    /* renamed from: e, reason: collision with root package name */
    private final u3.p f436e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface a {
        void a();
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {
        b() {
            super(2);
        }

        public final void c(g0 g0Var, v.x xVar) {
            v.this.h().M(xVar);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((g0) obj, (v.x) obj2);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.p {
        c() {
            super(2);
        }

        public final void c(g0 g0Var, u3.p pVar) {
            g0Var.m(v.this.h().s(pVar));
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((g0) obj, (u3.p) obj2);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.p {
        d() {
            super(2);
        }

        public final void c(g0 g0Var, v vVar) {
            v vVar2 = v.this;
            g gVarZ0 = g0Var.z0();
            if (gVarZ0 == null) {
                gVarZ0 = new g(g0Var, v.this.f432a);
                g0Var.N1(gVarZ0);
            }
            vVar2.f433b = gVarZ0;
            v.this.h().D();
            v.this.h().N(v.this.f432a);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((g0) obj, (v) obj2);
            return i3.x.f2830a;
        }
    }

    public v(w wVar) {
        this.f432a = wVar;
        this.f434c = new d();
        this.f435d = new b();
        this.f436e = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g h() {
        g gVar = this.f433b;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final void d() {
        h().A();
    }

    public final u3.p e() {
        return this.f435d;
    }

    public final u3.p f() {
        return this.f436e;
    }

    public final u3.p g() {
        return this.f434c;
    }

    public v() {
        this(j.f395a);
    }
}
