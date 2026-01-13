package p;

import n1.j2;
import n1.k2;
import n1.l;
import n1.o;
import n1.o2;
import n1.p2;
import n1.t;
import n1.w;
import n1.x;
import p.c;
import q1.h;
import v3.n;
import y1.q;
import y1.r;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private String f3974a;

    /* renamed from: b, reason: collision with root package name */
    private o2 f3975b;

    /* renamed from: c, reason: collision with root package name */
    private h.b f3976c;

    /* renamed from: d, reason: collision with root package name */
    private int f3977d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f3978e;

    /* renamed from: f, reason: collision with root package name */
    private int f3979f;

    /* renamed from: g, reason: collision with root package name */
    private int f3980g;

    /* renamed from: h, reason: collision with root package name */
    private long f3981h;

    /* renamed from: i, reason: collision with root package name */
    private y1.d f3982i;

    /* renamed from: j, reason: collision with root package name */
    private t f3983j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f3984k;

    /* renamed from: l, reason: collision with root package name */
    private long f3985l;

    /* renamed from: m, reason: collision with root package name */
    private c f3986m;

    /* renamed from: n, reason: collision with root package name */
    private w f3987n;

    /* renamed from: o, reason: collision with root package name */
    private s f3988o;

    /* renamed from: p, reason: collision with root package name */
    private long f3989p;

    /* renamed from: q, reason: collision with root package name */
    private int f3990q;

    /* renamed from: r, reason: collision with root package name */
    private int f3991r;

    public /* synthetic */ f(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, v3.h hVar) {
        this(str, o2Var, bVar, i5, z4, i6, i7);
    }

    private final t f(long j5, s sVar) {
        w wVarK = k(sVar);
        return u1.g.a(wVarK, b.b(this.f3978e, this.f3977d, this.f3979f), x1.s.g(this.f3977d, x1.s.f6093a.b()) ? x1.s.f6093a.b() : x1.s.f6093a.a(), b.a(j5, this.f3978e, this.f3977d, wVarK.c()));
    }

    private final void h() {
        this.f3983j = null;
        this.f3987n = null;
        this.f3988o = null;
        this.f3990q = -1;
        this.f3991r = -1;
        this.f3989p = y1.b.f6116b.c(0, 0);
        this.f3985l = r.a(0, 0);
        this.f3984k = false;
    }

    private final boolean i(long j5, s sVar) {
        w wVar;
        t tVar = this.f3983j;
        if (tVar == null || (wVar = this.f3987n) == null || wVar.b() || sVar != this.f3988o) {
            return true;
        }
        if (y1.b.f(j5, this.f3989p)) {
            return false;
        }
        return y1.b.l(j5) != y1.b.l(this.f3989p) || ((float) y1.b.k(j5)) < tVar.a() || tVar.o();
    }

    private final w k(s sVar) {
        w wVarC = this.f3987n;
        if (wVarC == null || sVar != this.f3988o || wVarC.b()) {
            this.f3988o = sVar;
            String str = this.f3974a;
            o2 o2VarC = p2.c(this.f3975b, sVar);
            y1.d dVar = this.f3982i;
            n.b(dVar);
            wVarC = x.c(str, o2VarC, null, null, dVar, this.f3976c, 12, null);
        }
        this.f3987n = wVarC;
        return wVarC;
    }

    public final y1.d a() {
        return this.f3982i;
    }

    public final boolean b() {
        return this.f3984k;
    }

    public final long c() {
        return this.f3985l;
    }

    public final i3.x d() {
        w wVar = this.f3987n;
        if (wVar != null) {
            wVar.b();
        }
        return i3.x.f2830a;
    }

    public final t e() {
        return this.f3983j;
    }

    public final boolean g(long j5, s sVar) {
        s sVar2;
        boolean z4 = true;
        if (this.f3980g > 1) {
            c.a aVar = c.f3946h;
            c cVar = this.f3986m;
            o2 o2Var = this.f3975b;
            y1.d dVar = this.f3982i;
            n.b(dVar);
            sVar2 = sVar;
            c cVarA = aVar.a(cVar, sVar2, o2Var, dVar, this.f3976c);
            this.f3986m = cVarA;
            j5 = cVarA.c(j5, this.f3980g);
        } else {
            sVar2 = sVar;
        }
        boolean z5 = false;
        if (i(j5, sVar2)) {
            t tVarF = f(j5, sVar2);
            this.f3989p = j5;
            this.f3985l = y1.c.d(j5, r.a(o.d.a(tVarF.b()), o.d.a(tVarF.a())));
            if (!x1.s.g(this.f3977d, x1.s.f6093a.e()) && (q.g(r9) < tVarF.b() || q.f(r9) < tVarF.a())) {
                z5 = true;
            }
            this.f3984k = z5;
            this.f3983j = tVarF;
            return true;
        }
        if (!y1.b.f(j5, this.f3989p)) {
            t tVar = this.f3983j;
            n.b(tVar);
            this.f3985l = y1.c.d(j5, r.a(o.d.a(Math.min(tVar.c(), tVar.b())), o.d.a(tVar.a())));
            if (x1.s.g(this.f3977d, x1.s.f6093a.e()) || (q.g(r2) >= tVar.b() && q.f(r2) >= tVar.a())) {
                z4 = false;
            }
            this.f3984k = z4;
            this.f3989p = j5;
        }
        return false;
    }

    public final void j(y1.d dVar) {
        y1.d dVar2 = this.f3982i;
        long jD = dVar != null ? a.d(dVar) : a.f3944a.a();
        if (dVar2 == null) {
            this.f3982i = dVar;
            this.f3981h = jD;
        } else if (dVar == null || !a.e(this.f3981h, jD)) {
            this.f3982i = dVar;
            this.f3981h = jD;
            h();
        }
    }

    public final k2 l(o2 o2Var) {
        y1.d dVar;
        s sVar = this.f3988o;
        if (sVar == null || (dVar = this.f3982i) == null) {
            return null;
        }
        n1.d dVar2 = new n1.d(this.f3974a, null, null, 6, null);
        if (this.f3983j == null || this.f3987n == null) {
            return null;
        }
        long jD = y1.b.d(this.f3989p, 0, 0, 0, 0, 10, null);
        return new k2(new j2(dVar2, o2Var, j3.q.k(), this.f3979f, this.f3978e, this.f3977d, dVar, sVar, this.f3976c, jD, (v3.h) null), new l(new o(dVar2, o2Var, j3.q.k(), dVar, this.f3976c), jD, this.f3979f, x1.s.g(this.f3977d, x1.s.f6093a.b()), (v3.h) null), this.f3985l, null);
    }

    public final void m(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7) {
        this.f3974a = str;
        this.f3975b = o2Var;
        this.f3976c = bVar;
        this.f3977d = i5;
        this.f3978e = z4;
        this.f3979f = i6;
        this.f3980g = i7;
        h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ParagraphLayoutCache(paragraph=");
        sb.append(this.f3983j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) a.h(this.f3981h));
        sb.append(')');
        return sb.toString();
    }

    private f(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7) {
        this.f3974a = str;
        this.f3975b = o2Var;
        this.f3976c = bVar;
        this.f3977d = i5;
        this.f3978e = z4;
        this.f3979f = i6;
        this.f3980g = i7;
        this.f3981h = a.f3944a.a();
        this.f3985l = r.a(0, 0);
        this.f3989p = y1.b.f6116b.c(0, 0);
        this.f3990q = -1;
        this.f3991r = -1;
    }
}
