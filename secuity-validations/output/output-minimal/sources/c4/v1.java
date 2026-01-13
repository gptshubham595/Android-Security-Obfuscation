package c4;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v1 extends m3.a implements k1 {

    /* renamed from: n, reason: collision with root package name */
    public static final v1 f1502n = new v1();

    private v1() {
        super(k1.f1445c);
    }

    @Override // c4.k1
    public boolean b() {
        return true;
    }

    @Override // c4.k1
    public boolean e() {
        return false;
    }

    @Override // c4.k1
    public t0 f(u3.l lVar) {
        return w1.f1506m;
    }

    @Override // c4.k1
    public Object o(m3.d dVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // c4.k1
    public t0 p(boolean z4, boolean z5, u3.l lVar) {
        return w1.f1506m;
    }

    @Override // c4.k1
    public CancellationException r() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // c4.k1
    public q s(s sVar) {
        return w1.f1506m;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // c4.k1
    public void c(CancellationException cancellationException) {
    }
}
