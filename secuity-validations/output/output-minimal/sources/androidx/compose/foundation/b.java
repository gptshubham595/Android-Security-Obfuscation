package androidx.compose.foundation;

import d1.e1;
import d1.f1;
import d1.r;
import i0.k;
import i3.x;
import p0.i1;
import p0.j1;
import p0.o0;
import p0.r1;
import p0.v1;
import p0.x0;
import r0.c;
import r0.f;
import v3.h;
import v3.n;
import v3.o;
import v3.z;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class b extends k.c implements r, e1 {
    private long A;
    private o0 B;
    private float C;
    private v1 D;
    private long E;
    private s F;
    private i1 G;
    private v1 H;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ z f79n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ b f80o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ c f81p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z zVar, b bVar, c cVar) {
            super(0);
            this.f79n = zVar;
            this.f80o = bVar;
            this.f81p = cVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return x.f2830a;
        }

        public final void c() {
            this.f79n.f5627m = this.f80o.z1().a(this.f81p.m(), this.f81p.getLayoutDirection(), this.f81p);
        }
    }

    public /* synthetic */ b(long j5, o0 o0Var, float f5, v1 v1Var, h hVar) {
        this(j5, o0Var, f5, v1Var);
    }

    private final void w1(c cVar) {
        c cVar2;
        i1 i1VarY1 = y1(cVar);
        if (x0.l(this.A, x0.f4075b.e())) {
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            j1.d(cVar2, i1VarY1, this.A, 0.0f, null, null, 0, 60, null);
        }
        o0 o0Var = this.B;
        if (o0Var != null) {
            j1.b(cVar2, i1VarY1, o0Var, this.C, null, null, 0, 56, null);
        }
    }

    private final void x1(c cVar) {
        if (!x0.l(this.A, x0.f4075b.e())) {
            f.O0(cVar, this.A, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        o0 o0Var = this.B;
        if (o0Var != null) {
            f.l0(cVar, o0Var, 0L, 0L, this.C, null, null, 0, 118, null);
        }
    }

    private final i1 y1(c cVar) {
        z zVar = new z();
        if (o0.k.f(cVar.m(), this.E) && cVar.getLayoutDirection() == this.F && n.a(this.H, this.D)) {
            i1 i1Var = this.G;
            n.b(i1Var);
            zVar.f5627m = i1Var;
        } else {
            f1.a(this, new a(zVar, this, cVar));
        }
        this.G = (i1) zVar.f5627m;
        this.E = cVar.m();
        this.F = cVar.getLayoutDirection();
        this.H = this.D;
        Object obj = zVar.f5627m;
        n.b(obj);
        return (i1) obj;
    }

    public final void A1(o0 o0Var) {
        this.B = o0Var;
    }

    public final void B1(long j5) {
        this.A = j5;
    }

    @Override // d1.r
    public void F(c cVar) {
        if (this.D == r1.a()) {
            x1(cVar);
        } else {
            w1(cVar);
        }
        cVar.J0();
    }

    public final void P(v1 v1Var) {
        this.D = v1Var;
    }

    public final void a(float f5) {
        this.C = f5;
    }

    @Override // d1.e1
    public void h0() {
        this.E = o0.k.f3837b.a();
        this.F = null;
        this.G = null;
        this.H = null;
        d1.s.a(this);
    }

    public final v1 z1() {
        return this.D;
    }

    private b(long j5, o0 o0Var, float f5, v1 v1Var) {
        this.A = j5;
        this.B = o0Var;
        this.C = f5;
        this.D = v1Var;
        this.E = o0.k.f3837b.a();
    }
}
