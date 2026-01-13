package q1;

import q1.h;
import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class k implements h.b {

    /* renamed from: a, reason: collision with root package name */
    private final w f4290a;

    /* renamed from: b, reason: collision with root package name */
    private final x f4291b;

    /* renamed from: c, reason: collision with root package name */
    private final g0 f4292c;

    /* renamed from: d, reason: collision with root package name */
    private final n f4293d;

    /* renamed from: e, reason: collision with root package name */
    private final v f4294e;

    /* renamed from: f, reason: collision with root package name */
    private final u3.l f4295f;

    public k(w wVar, x xVar, g0 g0Var, n nVar, v vVar) {
        this.f4290a = wVar;
        this.f4291b = xVar;
        this.f4292c = g0Var;
        this.f4293d = nVar;
        this.f4294e = vVar;
        this.f4295f = new u3.l() { // from class: q1.i
            @Override // u3.l
            public final Object i(Object obj) {
                return k.e(this.f4287m, (e0) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(k kVar, e0 e0Var) {
        return kVar.f(e0.b(e0Var, null, null, 0, 0, null, 30, null)).getValue();
    }

    private final t4 f(final e0 e0Var) {
        return this.f4292c.b(e0Var, new u3.l() { // from class: q1.j
            @Override // u3.l
            public final Object i(Object obj) {
                return k.g(this.f4288m, e0Var, (u3.l) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 g(k kVar, e0 e0Var, u3.l lVar) {
        h0 h0VarA = kVar.f4293d.a(e0Var, kVar.f4290a, lVar, kVar.f4295f);
        if (h0VarA != null) {
            return h0VarA;
        }
        h0 h0VarA2 = kVar.f4294e.a(e0Var, kVar.f4290a, lVar, kVar.f4295f);
        if (h0VarA2 != null) {
            return h0VarA2;
        }
        throw new IllegalStateException("Could not load font");
    }

    @Override // q1.h.b
    public t4 b(h hVar, r rVar, int i5, int i6) {
        return f(new e0(this.f4291b.c(hVar), this.f4291b.d(rVar), this.f4291b.b(i5), this.f4291b.a(i6), this.f4290a.a(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k(w wVar, x xVar, g0 g0Var, n nVar, v vVar, int i5, v3.h hVar) {
        this(wVar, (i5 & 2) != 0 ? x.f4333a.a() : xVar, (i5 & 4) != 0 ? l.b() : g0Var, (i5 & 8) != 0 ? new n(l.a(), null, 2, 0 == true ? 1 : 0) : nVar, (i5 & 16) != 0 ? new v() : vVar);
    }
}
