package k1;

import android.graphics.Region;
import p0.q1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Region f3108a = new Region();

    @Override // k1.c0
    public boolean a(c0 c0Var) {
        Region region = this.f3108a;
        v3.n.c(c0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticRegionImpl");
        return region.op(((i) c0Var).f3108a, Region.Op.INTERSECT);
    }

    @Override // k1.c0
    public void b(y1.o oVar) {
        this.f3108a.set(oVar.f(), oVar.h(), oVar.g(), oVar.d());
    }

    @Override // k1.c0
    public boolean c(y1.o oVar) {
        return this.f3108a.op(oVar.f(), oVar.h(), oVar.g(), oVar.d(), Region.Op.DIFFERENCE);
    }

    @Override // k1.c0
    public y1.o getBounds() {
        return q1.d(this.f3108a.getBounds());
    }

    @Override // k1.c0
    public boolean isEmpty() {
        return this.f3108a.isEmpty();
    }
}
