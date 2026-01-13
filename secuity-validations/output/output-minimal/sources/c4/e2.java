package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final e2 f1426a = new e2();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f1427b = h4.l0.a(new h4.d0("ThreadLocalEventLoop"));

    private e2() {
    }

    public final w0 a() {
        return (w0) f1427b.get();
    }

    public final w0 b() {
        ThreadLocal threadLocal = f1427b;
        w0 w0Var = (w0) threadLocal.get();
        if (w0Var != null) {
            return w0Var;
        }
        w0 w0VarA = z0.a();
        threadLocal.set(w0VarA);
        return w0VarA;
    }

    public final void c() {
        f1427b.set(null);
    }

    public final void d(w0 w0Var) {
        f1427b.set(w0Var);
    }
}
