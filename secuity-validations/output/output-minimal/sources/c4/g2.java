package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g2 extends d0 {

    /* renamed from: o, reason: collision with root package name */
    public static final g2 f1430o = new g2();

    private g2() {
    }

    @Override // c4.d0
    public void l(m3.g gVar, Runnable runnable) {
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // c4.d0
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // c4.d0
    public boolean u(m3.g gVar) {
        return false;
    }

    @Override // c4.d0
    public d0 v(int i5, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
