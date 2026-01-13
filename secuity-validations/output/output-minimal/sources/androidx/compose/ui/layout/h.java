package androidx.compose.ui.layout;

import androidx.compose.ui.layout.l;
import d1.p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class h extends l.a {

    /* renamed from: n, reason: collision with root package name */
    private final p0 f394n;

    public h(p0 p0Var) {
        this.f394n = p0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l.a
    public y1.s F() {
        return this.f394n.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l.a
    public int G() {
        return this.f394n.A0();
    }

    @Override // y1.k
    public float J() {
        return this.f394n.J();
    }

    @Override // y1.d
    public float getDensity() {
        return this.f394n.getDensity();
    }

    @Override // androidx.compose.ui.layout.l.a
    public float z(r rVar, float f5) {
        return rVar.b() != null ? ((Number) rVar.b().f(this, Float.valueOf(f5))).floatValue() : this.f394n.a1(rVar, f5);
    }
}
