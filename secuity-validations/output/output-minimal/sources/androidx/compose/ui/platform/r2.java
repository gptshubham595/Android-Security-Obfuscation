package androidx.compose.ui.platform;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    private final k1.k f832a;

    /* renamed from: b, reason: collision with root package name */
    private final i.e0 f833b;

    public r2(k1.r rVar, i.m mVar) {
        this.f832a = rVar.y();
        this.f833b = new i.e0(rVar.v().size());
        List listV = rVar.v();
        int size = listV.size();
        for (int i5 = 0; i5 < size; i5++) {
            k1.r rVar2 = (k1.r) listV.get(i5);
            if (mVar.a(rVar2.q())) {
                this.f833b.g(rVar2.q());
            }
        }
    }

    public final i.e0 a() {
        return this.f833b;
    }

    public final k1.k b() {
        return this.f832a;
    }
}
