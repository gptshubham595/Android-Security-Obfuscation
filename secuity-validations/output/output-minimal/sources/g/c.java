package g;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f2271c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f2272d = new Executor() { // from class: g.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f2273e = new Executor() { // from class: g.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f2274a;

    /* renamed from: b, reason: collision with root package name */
    private final e f2275b;

    private c() {
        d dVar = new d();
        this.f2275b = dVar;
        this.f2274a = dVar;
    }

    public static c f() {
        if (f2271c != null) {
            return f2271c;
        }
        synchronized (c.class) {
            try {
                if (f2271c == null) {
                    f2271c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2271c;
    }

    @Override // g.e
    public void a(Runnable runnable) {
        this.f2274a.a(runnable);
    }

    @Override // g.e
    public boolean b() {
        return this.f2274a.b();
    }

    @Override // g.e
    public void c(Runnable runnable) {
        this.f2274a.c(runnable);
    }
}
