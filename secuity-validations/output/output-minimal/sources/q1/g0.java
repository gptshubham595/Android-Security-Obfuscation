package q1;

import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final u1.s f4276a = new u1.s();

    /* renamed from: b, reason: collision with root package name */
    private final i.x f4277b = new i.x(16);

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x c(g0 g0Var, e0 e0Var, h0 h0Var) {
        synchronized (g0Var.f4276a) {
            try {
                if (h0Var.e()) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3.x.f2830a;
    }

    public final t4 b(final e0 e0Var, u3.l lVar) {
        synchronized (this.f4276a) {
            h0 h0Var = (h0) this.f4277b.c(e0Var);
            if (h0Var != null) {
                if (h0Var.e()) {
                    return h0Var;
                }
            }
            try {
                h0 h0Var2 = (h0) lVar.i(new u3.l() { // from class: q1.f0
                    @Override // u3.l
                    public final Object i(Object obj) {
                        return g0.c(this.f4274m, e0Var, (h0) obj);
                    }
                });
                synchronized (this.f4276a) {
                    try {
                        if (this.f4277b.c(e0Var) == null && h0Var2.e()) {
                            this.f4277b.d(e0Var, h0Var2);
                        }
                        i3.x xVar = i3.x.f2830a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return h0Var2;
            } catch (Exception e5) {
                throw new IllegalStateException("Could not load font", e5);
            }
        }
    }
}
