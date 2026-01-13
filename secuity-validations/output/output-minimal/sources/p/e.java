package p;

import j3.q;
import java.util.List;
import n1.j2;
import n1.k2;
import n1.l;
import n1.o;
import n1.o2;
import n1.p2;
import p.c;
import q1.h;
import v3.n;
import y1.r;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private n1.d f3958a;

    /* renamed from: b, reason: collision with root package name */
    private o2 f3959b;

    /* renamed from: c, reason: collision with root package name */
    private h.b f3960c;

    /* renamed from: d, reason: collision with root package name */
    private int f3961d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3962e;

    /* renamed from: f, reason: collision with root package name */
    private int f3963f;

    /* renamed from: g, reason: collision with root package name */
    private int f3964g;

    /* renamed from: h, reason: collision with root package name */
    private List f3965h;

    /* renamed from: i, reason: collision with root package name */
    private c f3966i;

    /* renamed from: j, reason: collision with root package name */
    private long f3967j;

    /* renamed from: k, reason: collision with root package name */
    private y1.d f3968k;

    /* renamed from: l, reason: collision with root package name */
    private o f3969l;

    /* renamed from: m, reason: collision with root package name */
    private s f3970m;

    /* renamed from: n, reason: collision with root package name */
    private k2 f3971n;

    /* renamed from: o, reason: collision with root package name */
    private int f3972o;

    /* renamed from: p, reason: collision with root package name */
    private int f3973p;

    public /* synthetic */ e(n1.d dVar, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, List list, v3.h hVar) {
        this(dVar, o2Var, bVar, i5, z4, i6, i7, list);
    }

    private final l d(long j5, s sVar) {
        o oVarI = i(sVar);
        return new l(oVarI, b.a(j5, this.f3962e, this.f3961d, oVarI.c()), b.b(this.f3962e, this.f3961d, this.f3963f), x1.s.g(this.f3961d, x1.s.f6093a.b()), (v3.h) null);
    }

    private final void f() {
        this.f3969l = null;
        this.f3971n = null;
        this.f3973p = -1;
        this.f3972o = -1;
    }

    private final boolean g(k2 k2Var, long j5, s sVar) {
        if (k2Var == null || k2Var.v().k().b() || sVar != k2Var.k().d()) {
            return true;
        }
        if (y1.b.f(j5, k2Var.k().a())) {
            return false;
        }
        return y1.b.l(j5) != y1.b.l(k2Var.k().a()) || ((float) y1.b.k(j5)) < k2Var.v().j() || k2Var.v().h();
    }

    private final o i(s sVar) {
        o oVar = this.f3969l;
        if (oVar == null || sVar != this.f3970m || oVar.b()) {
            this.f3970m = sVar;
            n1.d dVar = this.f3958a;
            o2 o2VarC = p2.c(this.f3959b, sVar);
            y1.d dVar2 = this.f3968k;
            n.b(dVar2);
            h.b bVar = this.f3960c;
            List listK = this.f3965h;
            if (listK == null) {
                listK = q.k();
            }
            oVar = new o(dVar, o2VarC, listK, dVar2, bVar);
        }
        this.f3969l = oVar;
        return oVar;
    }

    private final k2 j(s sVar, long j5, l lVar) {
        float fMin = Math.min(lVar.k().c(), lVar.y());
        n1.d dVar = this.f3958a;
        o2 o2Var = this.f3959b;
        List listK = this.f3965h;
        if (listK == null) {
            listK = q.k();
        }
        int i5 = this.f3963f;
        boolean z4 = this.f3962e;
        int i6 = this.f3961d;
        y1.d dVar2 = this.f3968k;
        n.b(dVar2);
        return new k2(new j2(dVar, o2Var, listK, i5, z4, i6, dVar2, sVar, this.f3960c, j5, (v3.h) null), lVar, y1.c.d(j5, r.a(o.d.a(fMin), o.d.a(lVar.j()))), null);
    }

    public final y1.d a() {
        return this.f3968k;
    }

    public final k2 b() {
        return this.f3971n;
    }

    public final k2 c() {
        k2 k2Var = this.f3971n;
        if (k2Var != null) {
            return k2Var;
        }
        throw new IllegalStateException("You must call layoutWithConstraints first");
    }

    public final boolean e(long j5, s sVar) {
        s sVar2;
        if (this.f3964g > 1) {
            c.a aVar = c.f3946h;
            c cVar = this.f3966i;
            o2 o2Var = this.f3959b;
            y1.d dVar = this.f3968k;
            n.b(dVar);
            sVar2 = sVar;
            c cVarA = aVar.a(cVar, sVar2, o2Var, dVar, this.f3960c);
            this.f3966i = cVarA;
            j5 = cVarA.c(j5, this.f3964g);
        } else {
            sVar2 = sVar;
        }
        if (g(this.f3971n, j5, sVar2)) {
            this.f3971n = j(sVar2, j5, d(j5, sVar2));
            return true;
        }
        k2 k2Var = this.f3971n;
        n.b(k2Var);
        if (y1.b.f(j5, k2Var.k().a())) {
            return false;
        }
        k2 k2Var2 = this.f3971n;
        n.b(k2Var2);
        this.f3971n = j(sVar2, j5, k2Var2.v());
        return true;
    }

    public final void h(y1.d dVar) {
        y1.d dVar2 = this.f3968k;
        long jD = dVar != null ? a.d(dVar) : a.f3944a.a();
        if (dVar2 == null) {
            this.f3968k = dVar;
            this.f3967j = jD;
        } else if (dVar == null || !a.e(this.f3967j, jD)) {
            this.f3968k = dVar;
            this.f3967j = jD;
            f();
        }
    }

    public final void k(n1.d dVar, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, List list) {
        this.f3958a = dVar;
        this.f3959b = o2Var;
        this.f3960c = bVar;
        this.f3961d = i5;
        this.f3962e = z4;
        this.f3963f = i6;
        this.f3964g = i7;
        this.f3965h = list;
        f();
    }

    private e(n1.d dVar, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, List list) {
        this.f3958a = dVar;
        this.f3959b = o2Var;
        this.f3960c = bVar;
        this.f3961d = i5;
        this.f3962e = z4;
        this.f3963f = i6;
        this.f3964g = i7;
        this.f3965h = list;
        this.f3967j = a.f3944a.a();
        this.f3972o = -1;
        this.f3973p = -1;
    }
}
