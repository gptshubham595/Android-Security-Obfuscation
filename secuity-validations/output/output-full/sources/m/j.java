package m;

import z0.c0;
import z0.d0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f2087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(d0 d0Var, int i4) {
        super(1);
        this.f2086e = i4;
        this.f2087f = d0Var;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        switch (this.f2086e) {
            case 0:
                c0.k((c0) obj, this.f2087f);
                break;
            case 1:
                c0.h((c0) obj, this.f2087f, 0, 0);
                break;
            case 2:
                c0.m((c0) obj, this.f2087f);
                break;
            default:
                c0.h((c0) obj, this.f2087f, 0, 0);
                break;
        }
        return d3.n.f1059a;
    }
}
