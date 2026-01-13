package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class w {
    public static final void a(u3.l lVar, Object obj, m3.g gVar) {
        p0 p0VarB = b(lVar, obj, null);
        if (p0VarB != null) {
            c4.f0.a(gVar, p0VarB);
        }
    }

    public static final p0 b(u3.l lVar, Object obj, p0 p0Var) {
        try {
            lVar.i(obj);
            return p0Var;
        } catch (Throwable th) {
            if (p0Var != null && p0Var.getCause() != th) {
                i3.c.a(p0Var, th);
                return p0Var;
            }
            return new p0("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static /* synthetic */ p0 c(u3.l lVar, Object obj, p0 p0Var, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            p0Var = null;
        }
        return b(lVar, obj, p0Var);
    }
}
