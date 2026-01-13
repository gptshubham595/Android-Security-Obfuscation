package o3;

import v3.a0;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k extends j implements v3.j {

    /* renamed from: n, reason: collision with root package name */
    private final int f3942n;

    public k(int i5, m3.d dVar) {
        super(dVar);
        this.f3942n = i5;
    }

    @Override // v3.j
    public int b() {
        return this.f3942n;
    }

    @Override // o3.a
    public String toString() {
        if (p() != null) {
            return super.toString();
        }
        String strF = a0.f(this);
        n.d(strF, "renderLambdaToString(...)");
        return strF;
    }
}
