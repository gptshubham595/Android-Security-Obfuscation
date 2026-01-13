package v3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o implements j, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final int f5620m;

    public o(int i5) {
        this.f5620m = i5;
    }

    @Override // v3.j
    public int b() {
        return this.f5620m;
    }

    public String toString() {
        String strG = a0.g(this);
        n.d(strG, "renderLambdaToString(...)");
        return strG;
    }
}
