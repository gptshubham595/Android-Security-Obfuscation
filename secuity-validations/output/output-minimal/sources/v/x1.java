package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class x1 {

    /* renamed from: a, reason: collision with root package name */
    private final i.m0 f5542a = x.b.e(null, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final i.m0 f5543b = x.b.e(null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(r1 r1Var, y1 y1Var) {
        return v3.n.a(y1Var.a(), r1Var);
    }

    public final void b() {
        x.b.c(this.f5542a);
        x.b.c(this.f5543b);
    }

    public final boolean c(p1 p1Var) {
        return x.b.f(this.f5542a, p1Var);
    }

    public final y1 d(p1 p1Var) {
        y1 y1Var = (y1) x.b.l(this.f5542a, p1Var);
        if (x.b.i(this.f5542a)) {
            x.b.c(this.f5543b);
        }
        return y1Var;
    }

    public final void e(final r1 r1Var) {
        Object objE = this.f5543b.e(r1Var);
        if (objE != null) {
            if (!(objE instanceof i.j0)) {
                v3.n.c(objE, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                e.b.a(objE);
                x.b.m(this.f5542a, null, new u3.l() { // from class: v.w1
                    @Override // u3.l
                    public final Object i(Object obj) {
                        return Boolean.valueOf(x1.f(r1Var, (y1) obj));
                    }
                });
                return;
            }
            i.r0 r0Var = (i.r0) objE;
            Object[] objArr = r0Var.f2643a;
            int i5 = r0Var.f2644b;
            for (int i6 = 0; i6 < i5; i6++) {
                Object obj = objArr[i6];
                v3.n.c(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                e.b.a(obj);
                x.b.m(this.f5542a, null, new u3.l() { // from class: v.w1
                    @Override // u3.l
                    public final Object i(Object obj2) {
                        return Boolean.valueOf(x1.f(r1Var, (y1) obj2));
                    }
                });
            }
        }
    }
}
