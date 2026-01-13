package j4;

import c4.k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i extends h {

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f3005o;

    public i(Runnable runnable, long j5, boolean z4) {
        super(j5, z4);
        this.f3005o = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3005o.run();
    }

    public String toString() {
        return "Task[" + k0.a(this.f3005o) + '@' + k0.b(this.f3005o) + ", " + this.f3003m + ", " + j.c(this.f3004n) + ']';
    }
}
