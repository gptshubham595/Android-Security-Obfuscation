package d0;

import java.util.Set;
import v.m3;
import v.n3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i implements m3 {

    /* renamed from: m, reason: collision with root package name */
    private final Set f1534m;

    /* renamed from: n, reason: collision with root package name */
    private final x.c f1535n = new x.c(new n3[16], 0);

    public i(Set set) {
        this.f1534m = set;
    }

    public final x.c a() {
        return this.f1535n;
    }

    @Override // v.m3
    public void d() {
        x.c cVar = this.f1535n;
        Object[] objArr = cVar.f5856m;
        int iK = cVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            m3 m3VarB = ((n3) objArr[i5]).b();
            this.f1534m.remove(m3VarB);
            m3VarB.d();
        }
    }

    @Override // v.m3
    public void g() {
    }

    @Override // v.m3
    public void i() {
    }
}
