package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f0 {
    public static final void a(m3.g gVar, Throwable th) {
        try {
            e0 e0Var = (e0) gVar.a(e0.f1423b);
            if (e0Var != null) {
                e0Var.n(gVar, th);
            } else {
                h4.f.a(gVar, th);
            }
        } catch (Throwable th2) {
            h4.f.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        i3.c.a(runtimeException, th);
        return runtimeException;
    }
}
