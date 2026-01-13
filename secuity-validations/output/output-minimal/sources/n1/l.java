package n1;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final o f3659a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3660b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3661c;

    /* renamed from: d, reason: collision with root package name */
    private final float f3662d;

    /* renamed from: e, reason: collision with root package name */
    private final float f3663e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3664f;

    /* renamed from: g, reason: collision with root package name */
    private final List f3665g;

    /* renamed from: h, reason: collision with root package name */
    private final List f3666h;

    public /* synthetic */ l(o oVar, long j5, int i5, int i6, v3.h hVar) {
        this(oVar, j5, i5, i6);
    }

    public static /* synthetic */ void C(l lVar, p0.q0 q0Var, p0.o0 o0Var, float f5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            f5 = Float.NaN;
        }
        lVar.B(q0Var, o0Var, f5, (i6 & 8) != 0 ? null : u1Var, (i6 & 16) != 0 ? null : jVar, (i6 & 32) != 0 ? null : gVar, (i6 & 64) != 0 ? r0.f.f4373j.a() : i5);
    }

    private final void D(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < d().i().length()) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        s1.a.a("offset(" + i5 + ") is out of bounds [0, " + d().length() + ')');
    }

    private final void E(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 <= d().i().length()) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        s1.a.a("offset(" + i5 + ") is out of bounds [0, " + d().length() + ']');
    }

    private final void F(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f3664f) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        s1.a.a("lineIndex(" + i5 + ") is out of bounds [0, " + this.f3664f + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x c(long j5, float[] fArr, v3.y yVar, v3.x xVar, u uVar) {
        long jB = n2.b(uVar.m(uVar.f() > m2.j(j5) ? uVar.f() : m2.j(j5)), uVar.m(uVar.b() < m2.i(j5) ? uVar.b() : m2.i(j5)));
        uVar.e().m(jB, fArr, yVar.f5626m);
        int iH = yVar.f5626m + (m2.h(jB) * 4);
        for (int i5 = yVar.f5626m; i5 < iH; i5 += 4) {
            int i6 = i5 + 1;
            float f5 = fArr[i6];
            float f6 = xVar.f5625m;
            fArr[i6] = f5 + f6;
            int i7 = i5 + 3;
            fArr[i7] = fArr[i7] + f6;
        }
        yVar.f5626m = iH;
        xVar.f5625m += uVar.e().a();
        return i3.x.f2830a;
    }

    private final d d() {
        return this.f3659a.g();
    }

    public final void B(p0.q0 q0Var, p0.o0 o0Var, float f5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        u1.b.a(this, q0Var, o0Var, f5, u1Var, jVar, gVar, i5);
    }

    public final float[] b(final long j5, final float[] fArr, int i5) {
        D(m2.j(j5));
        E(m2.i(j5));
        final v3.y yVar = new v3.y();
        yVar.f5626m = i5;
        final v3.x xVar = new v3.x();
        r.f(this.f3666h, j5, new u3.l() { // from class: n1.k
            @Override // u3.l
            public final Object i(Object obj) {
                return l.c(j5, fArr, yVar, xVar, (u) obj);
            }
        });
        return fArr;
    }

    public final x1.h e(int i5) {
        E(i5);
        u uVar = (u) this.f3666h.get(i5 == d().length() ? j3.q.m(this.f3666h) : r.b(this.f3666h, i5));
        return uVar.e().w(uVar.m(i5));
    }

    public final o0.g f(int i5) {
        D(i5);
        u uVar = (u) this.f3666h.get(r.b(this.f3666h, i5));
        return uVar.i(uVar.e().d(uVar.m(i5)));
    }

    public final o0.g g(int i5) {
        E(i5);
        u uVar = (u) this.f3666h.get(i5 == d().length() ? j3.q.m(this.f3666h) : r.b(this.f3666h, i5));
        return uVar.i(uVar.e().r(uVar.m(i5)));
    }

    public final boolean h() {
        return this.f3661c;
    }

    public final float i() {
        if (this.f3666h.isEmpty()) {
            return 0.0f;
        }
        return ((u) this.f3666h.get(0)).e().u();
    }

    public final float j() {
        return this.f3663e;
    }

    public final o k() {
        return this.f3659a;
    }

    public final float l() {
        if (this.f3666h.isEmpty()) {
            return 0.0f;
        }
        u uVar = (u) j3.q.P(this.f3666h);
        return uVar.l(uVar.e().q());
    }

    public final float m(int i5) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.l(uVar.e().x(uVar.n(i5)));
    }

    public final int n() {
        return this.f3664f;
    }

    public final int o(int i5, boolean z4) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.j(uVar.e().h(uVar.n(i5), z4));
    }

    public final int p(int i5) {
        u uVar = (u) this.f3666h.get(i5 >= d().length() ? j3.q.m(this.f3666h) : i5 < 0 ? 0 : r.b(this.f3666h, i5));
        return uVar.k(uVar.e().t(uVar.m(i5)));
    }

    public final int q(float f5) {
        u uVar = (u) this.f3666h.get(r.e(this.f3666h, f5));
        return uVar.d() == 0 ? uVar.g() : uVar.k(uVar.e().s(uVar.o(f5)));
    }

    public final float r(int i5) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.e().y(uVar.n(i5));
    }

    public final float s(int i5) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.e().k(uVar.n(i5));
    }

    public final int t(int i5) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.j(uVar.e().g(uVar.n(i5)));
    }

    public final float u(int i5) {
        F(i5);
        u uVar = (u) this.f3666h.get(r.d(this.f3666h, i5));
        return uVar.l(uVar.e().p(uVar.n(i5)));
    }

    public final x1.h v(int i5) {
        E(i5);
        u uVar = (u) this.f3666h.get(i5 == d().length() ? j3.q.m(this.f3666h) : r.b(this.f3666h, i5));
        return uVar.e().n(uVar.m(i5));
    }

    public final List w() {
        return this.f3666h;
    }

    public final List x() {
        return this.f3665g;
    }

    public final float y() {
        return this.f3662d;
    }

    public final void z(p0.q0 q0Var, long j5, p0.u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        q0Var.i();
        List list = this.f3666h;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            u uVar = (u) list.get(i6);
            uVar.e().l(q0Var, j5, u1Var, jVar, gVar, i5);
            q0Var.f(0.0f, uVar.e().a());
        }
        q0Var.h();
    }

    public /* synthetic */ l(o oVar, long j5, int i5, boolean z4, v3.h hVar) {
        this(oVar, j5, i5, z4);
    }

    private l(o oVar, long j5, int i5, int i6) {
        int iK;
        this.f3659a = oVar;
        this.f3660b = i5;
        boolean z4 = true;
        if (!(y1.b.n(j5) == 0 && y1.b.m(j5) == 0)) {
            s1.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List listH = oVar.h();
        int size = listH.size();
        int i7 = 0;
        float f5 = 0.0f;
        int i8 = 0;
        while (i8 < size) {
            v vVar = (v) listH.get(i8);
            w wVarB = vVar.b();
            int iL = y1.b.l(j5);
            if (y1.b.g(j5)) {
                iK = y3.g.e(y1.b.k(j5) - y.e(f5), 0);
            } else {
                iK = y1.b.k(j5);
            }
            t tVarD = y.d(wVarB, y1.c.b(0, iL, 0, iK, 5, null), this.f3660b - i7, i6);
            float fA = f5 + tVarD.a();
            int iJ = i7 + tVarD.j();
            arrayList.add(new u(tVarD, vVar.c(), vVar.a(), i7, iJ, f5, fA));
            if (tVarD.o() || (iJ == this.f3660b && i8 != j3.q.m(this.f3659a.h()))) {
                i7 = iJ;
                f5 = fA;
                break;
            } else {
                i8++;
                i7 = iJ;
                f5 = fA;
            }
        }
        z4 = false;
        this.f3663e = f5;
        this.f3664f = i7;
        this.f3661c = z4;
        this.f3666h = arrayList;
        this.f3662d = y1.b.l(j5);
        List arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = 0; i9 < size2; i9++) {
            u uVar = (u) arrayList.get(i9);
            List listF = uVar.e().f();
            ArrayList arrayList3 = new ArrayList(listF.size());
            int size3 = listF.size();
            for (int i10 = 0; i10 < size3; i10++) {
                o0.g gVar = (o0.g) listF.get(i10);
                arrayList3.add(gVar != null ? uVar.i(gVar) : null);
            }
            j3.q.u(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.f3659a.i().size()) {
            int size4 = this.f3659a.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i11 = 0; i11 < size4; i11++) {
                arrayList4.add(null);
            }
            arrayList2 = j3.q.T(arrayList2, arrayList4);
        }
        this.f3665g = arrayList2;
    }

    private l(o oVar, long j5, int i5, boolean z4) {
        this(oVar, j5, i5, z4 ? x1.s.f6093a.b() : x1.s.f6093a.a(), (v3.h) null);
    }
}
