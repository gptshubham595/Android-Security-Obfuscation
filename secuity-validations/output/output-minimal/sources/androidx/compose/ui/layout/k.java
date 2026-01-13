package androidx.compose.ui.layout;

import androidx.compose.ui.layout.l;
import d1.k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class k extends l.a {

    /* renamed from: n, reason: collision with root package name */
    private final k1 f396n;

    public k(k1 k1Var) {
        this.f396n = k1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l.a
    public y1.s F() {
        return this.f396n.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l.a
    public int G() {
        return this.f396n.getRoot().C0();
    }

    @Override // y1.k
    public float J() {
        return this.f396n.getDensity().J();
    }

    @Override // y1.d
    public float getDensity() {
        return this.f396n.getDensity().getDensity();
    }
}
