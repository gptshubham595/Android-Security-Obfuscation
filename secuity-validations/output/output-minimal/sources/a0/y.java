package a0;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y extends u {

    /* renamed from: p, reason: collision with root package name */
    private final i f42p;

    public y(i iVar) {
        this.f42p = iVar;
    }

    @Override // java.util.Iterator
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        c0.a.a(i());
        o(h() + 2);
        return new c(this.f42p, d()[h() - 2], d()[h() - 1]);
    }
}
