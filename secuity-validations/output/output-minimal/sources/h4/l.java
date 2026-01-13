package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l {
    public static final void a(int i5) {
        if (i5 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i5).toString());
    }

    public static final c4.d0 b(c4.d0 d0Var, String str) {
        return str != null ? new v(d0Var, str) : d0Var;
    }
}
