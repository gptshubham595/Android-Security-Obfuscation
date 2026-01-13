package androidx.compose.ui.layout;

import d1.c0;
import d1.q0;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements b1.h, i {

    /* renamed from: m, reason: collision with root package name */
    private final c0 f316m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements b1.q {

        /* renamed from: a, reason: collision with root package name */
        private final int f317a;

        /* renamed from: b, reason: collision with root package name */
        private final int f318b;

        /* renamed from: c, reason: collision with root package name */
        private final Map f319c;

        /* renamed from: d, reason: collision with root package name */
        private final u3.l f320d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3.l f321e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ b f322f;

        a(int i5, int i6, Map map, u3.l lVar, u3.l lVar2, b bVar) {
            this.f321e = lVar2;
            this.f322f = bVar;
            this.f317a = i5;
            this.f318b = i6;
            this.f319c = map;
            this.f320d = lVar;
        }

        @Override // b1.q
        public void A() {
            this.f321e.i(this.f322f.v().h1());
        }

        @Override // b1.q
        public u3.l B() {
            return this.f320d;
        }

        @Override // b1.q
        public int a() {
            return this.f318b;
        }

        @Override // b1.q
        public int b() {
            return this.f317a;
        }

        @Override // b1.q
        public Map z() {
            return this.f319c;
        }
    }

    public b(c0 c0Var, androidx.compose.ui.layout.a aVar) {
        this.f316m = c0Var;
    }

    @Override // y1.d
    public long F0(float f5) {
        return this.f316m.F0(f5);
    }

    @Override // y1.k
    public float J() {
        return this.f316m.J();
    }

    @Override // y1.d
    public float K0(int i5) {
        return this.f316m.K0(i5);
    }

    @Override // y1.d
    public float M0(float f5) {
        return this.f316m.M0(f5);
    }

    @Override // b1.h
    public boolean O() {
        return false;
    }

    @Override // y1.k
    public long R(float f5) {
        return this.f316m.R(f5);
    }

    @Override // y1.d
    public float S(float f5) {
        return this.f316m.S(f5);
    }

    @Override // androidx.compose.ui.layout.i
    public b1.q Y(int i5, int i6, Map map, u3.l lVar) {
        return this.f316m.Y(i5, i6, map, lVar);
    }

    public final androidx.compose.ui.layout.a d() {
        return null;
    }

    @Override // androidx.compose.ui.layout.i
    public b1.q f0(int i5, int i6, Map map, u3.l lVar, u3.l lVar2) {
        if (!((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0)) {
            a1.a.b("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(i5, i6, map, lVar, lVar2, this);
    }

    @Override // y1.k
    public float g0(long j5) {
        return this.f316m.g0(j5);
    }

    @Override // y1.d
    public float getDensity() {
        return this.f316m.getDensity();
    }

    @Override // b1.h
    public y1.s getLayoutDirection() {
        return this.f316m.getLayoutDirection();
    }

    @Override // y1.d
    public int o0(float f5) {
        return this.f316m.o0(f5);
    }

    @Override // y1.d
    public long t0(long j5) {
        return this.f316m.t0(j5);
    }

    public final c0 v() {
        return this.f316m;
    }

    public long w() {
        q0 q0VarB2 = this.f316m.b2();
        v3.n.b(q0VarB2);
        b1.q qVarF1 = q0VarB2.f1();
        return y1.q.c((qVarF1.b() << 32) | (qVarF1.a() & 4294967295L));
    }

    @Override // y1.d
    public float x0(long j5) {
        return this.f316m.x0(j5);
    }

    public final void z(androidx.compose.ui.layout.a aVar) {
    }
}
