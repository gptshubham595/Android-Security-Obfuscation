package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private final transient m3.g f2466m;

    public g(m3.g gVar) {
        this.f2466m = gVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f2466m.toString();
    }
}
