package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final d0 f2454a = new d0("CLOSED");

    public static final b b(b bVar) {
        while (true) {
            Object objG = bVar.g();
            if (objG == f2454a) {
                return bVar;
            }
            b bVar2 = (b) objG;
            if (bVar2 != null) {
                bVar = bVar2;
            } else if (bVar.m()) {
                return bVar;
            }
        }
    }

    public static final Object c(a0 a0Var, long j5, u3.p pVar) {
        while (true) {
            if (a0Var.f2456c >= j5 && !a0Var.k()) {
                return b0.a(a0Var);
            }
            Object objG = a0Var.g();
            if (objG == f2454a) {
                return b0.a(f2454a);
            }
            a0 a0Var2 = (a0) ((b) objG);
            if (a0Var2 == null) {
                a0Var2 = (a0) pVar.f(Long.valueOf(a0Var.f2456c + 1), a0Var);
                if (a0Var.o(a0Var2)) {
                    if (a0Var.k()) {
                        a0Var.n();
                    }
                }
            }
            a0Var = a0Var2;
        }
    }
}
