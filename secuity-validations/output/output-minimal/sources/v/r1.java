package v;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    private final Object f5461a;

    /* renamed from: b, reason: collision with root package name */
    private final p0 f5462b;

    /* renamed from: c, reason: collision with root package name */
    private final u3 f5463c;

    /* renamed from: d, reason: collision with root package name */
    private final b f5464d;

    /* renamed from: e, reason: collision with root package name */
    private List f5465e;

    /* renamed from: f, reason: collision with root package name */
    private final n2 f5466f;

    /* renamed from: g, reason: collision with root package name */
    private final List f5467g;

    public r1(p1 p1Var, Object obj, p0 p0Var, u3 u3Var, b bVar, List list, n2 n2Var, List list2) {
        this.f5461a = obj;
        this.f5462b = p0Var;
        this.f5463c = u3Var;
        this.f5464d = bVar;
        this.f5465e = list;
        this.f5466f = n2Var;
        this.f5467g = list2;
    }

    public final b a() {
        return this.f5464d;
    }

    public final p0 b() {
        return this.f5462b;
    }

    public final p1 c() {
        return null;
    }

    public final List d() {
        return this.f5465e;
    }

    public final n2 e() {
        return this.f5466f;
    }

    public final Object f() {
        return this.f5461a;
    }

    public final u3 g() {
        return this.f5463c;
    }

    public final void h() {
        List list = this.f5465e;
        p0 p0Var = this.f5462b;
        v3.n.c(p0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        this.f5465e = j3.q.T(list, ((b0) p0Var).N(this.f5464d));
    }
}
