package androidx.lifecycle;

import androidx.lifecycle.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b0 implements m {

    /* renamed from: m, reason: collision with root package name */
    private final f0 f1084m;

    public b0(f0 f0Var) {
        v3.n.e(f0Var, "provider");
        this.f1084m = f0Var;
    }

    @Override // androidx.lifecycle.m
    public void n(o oVar, k.a aVar) {
        v3.n.e(oVar, "source");
        v3.n.e(aVar, "event");
        if (aVar == k.a.ON_CREATE) {
            oVar.f().c(this);
            this.f1084m.e();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
        }
    }
}
