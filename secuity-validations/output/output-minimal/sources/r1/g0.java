package r1;

import java.util.List;
import n1.m2;
import n1.n2;
import n1.x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f4396d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final e0.f f4397e = e0.i.e(new u3.p() { // from class: r1.e0
        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return g0.c((e0.j) obj, (g0) obj2);
        }
    }, new u3.l() { // from class: r1.f0
        @Override // u3.l
        public final Object i(Object obj) {
            return g0.d(obj);
        }
    });

    /* renamed from: a, reason: collision with root package name */
    private final n1.d f4398a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4399b;

    /* renamed from: c, reason: collision with root package name */
    private final m2 f4400c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ g0(String str, long j5, m2 m2Var, v3.h hVar) {
        this(str, j5, m2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(e0.j jVar, g0 g0Var) {
        return j3.q.g(x1.a1(g0Var.f4398a, x1.L0(), jVar), x1.a1(m2.b(g0Var.f4399b), x1.M0(m2.f3672b), jVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 d(Object obj) {
        v3.n.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        e0.f fVarL0 = x1.L0();
        Boolean bool = Boolean.FALSE;
        m2 m2Var = null;
        n1.d dVar = ((!v3.n.a(obj2, bool) || (fVarL0 instanceof n1.s)) && obj2 != null) ? (n1.d) fVarL0.a(obj2) : null;
        v3.n.b(dVar);
        Object obj3 = list.get(1);
        e0.f fVarM0 = x1.M0(m2.f3672b);
        if ((!v3.n.a(obj3, bool) || (fVarM0 instanceof n1.s)) && obj3 != null) {
            m2Var = (m2) fVarM0.a(obj3);
        }
        v3.n.b(m2Var);
        return new g0(dVar, m2Var.n(), (m2) null, 4, (v3.h) null);
    }

    public final n1.d e() {
        return this.f4398a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return m2.e(this.f4399b, g0Var.f4399b) && v3.n.a(this.f4400c, g0Var.f4400c) && v3.n.a(this.f4398a, g0Var.f4398a);
    }

    public final m2 f() {
        return this.f4400c;
    }

    public final long g() {
        return this.f4399b;
    }

    public final String h() {
        return this.f4398a.i();
    }

    public int hashCode() {
        int iHashCode = ((this.f4398a.hashCode() * 31) + m2.l(this.f4399b)) * 31;
        m2 m2Var = this.f4400c;
        return iHashCode + (m2Var != null ? m2.l(m2Var.n()) : 0);
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f4398a) + "', selection=" + ((Object) m2.m(this.f4399b)) + ", composition=" + this.f4400c + ')';
    }

    public /* synthetic */ g0(n1.d dVar, long j5, m2 m2Var, v3.h hVar) {
        this(dVar, j5, m2Var);
    }

    private g0(n1.d dVar, long j5, m2 m2Var) {
        this.f4398a = dVar;
        this.f4399b = n2.c(j5, 0, h().length());
        this.f4400c = m2Var != null ? m2.b(n2.c(m2Var.n(), 0, h().length())) : null;
    }

    public /* synthetic */ g0(n1.d dVar, long j5, m2 m2Var, int i5, v3.h hVar) {
        this(dVar, (i5 & 2) != 0 ? m2.f3672b.a() : j5, (i5 & 4) != 0 ? null : m2Var, (v3.h) null);
    }

    public /* synthetic */ g0(String str, long j5, m2 m2Var, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? m2.f3672b.a() : j5, (i5 & 4) != 0 ? null : m2Var, (v3.h) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private g0(String str, long j5, m2 m2Var) {
        this(new n1.d(str, null, 2, 0 == true ? 1 : 0), j5, m2Var, (v3.h) null);
    }
}
