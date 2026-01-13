package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f3657a = new ThreadLocal();

    public static h0 a() {
        ThreadLocal threadLocal = f3657a;
        h0 h0Var = (h0) threadLocal.get();
        if (h0Var != null) {
            return h0Var;
        }
        d dVar = new d(Thread.currentThread());
        threadLocal.set(dVar);
        return dVar;
    }
}
