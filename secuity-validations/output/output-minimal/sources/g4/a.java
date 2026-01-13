package g4;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a extends CancellationException {

    /* renamed from: m, reason: collision with root package name */
    public final transient Object f2307m;

    public a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f2307m = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
