package androidx.lifecycle;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    private final x2.g f1128a = new x2.g();

    public final void a(String str, AutoCloseable autoCloseable) {
        v3.n.e(str, "key");
        v3.n.e(autoCloseable, "closeable");
        x2.g gVar = this.f1128a;
        if (gVar != null) {
            gVar.d(str, autoCloseable);
        }
    }

    public final void b() {
        x2.g gVar = this.f1128a;
        if (gVar != null) {
            gVar.e();
        }
        d();
    }

    public final AutoCloseable c(String str) {
        v3.n.e(str, "key");
        x2.g gVar = this.f1128a;
        if (gVar != null) {
            return gVar.g(str);
        }
        return null;
    }

    protected void d() {
    }
}
