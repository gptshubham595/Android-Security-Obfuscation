package u0;

import u3.l;
import v.n4;
import v.v1;
import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private final l f5092a;

    /* renamed from: b, reason: collision with root package name */
    private final v1 f5093b;

    public /* synthetic */ c(int i5, l lVar, h hVar) {
        this(i5, lVar);
    }

    @Override // u0.b
    public int a() {
        return ((a) this.f5093b.getValue()).i();
    }

    public void b(int i5) {
        this.f5093b.setValue(a.c(i5));
    }

    private c(int i5, l lVar) {
        this.f5092a = lVar;
        this.f5093b = n4.c(a.c(i5), null, 2, null);
    }
}
