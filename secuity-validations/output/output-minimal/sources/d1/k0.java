package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    private static final y1.d f1696a = y1.f.b(1.0f, 0.0f, 2, null);

    public static final k1 b(g0 g0Var) {
        k1 k1VarW0 = g0Var.w0();
        if (k1VarW0 != null) {
            return k1VarW0;
        }
        a1.a.c("LayoutNode should be attached to an owner");
        throw new i3.f();
    }
}
