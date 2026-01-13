package androidx.compose.foundation.layout;

import d1.u0;
import m.m;
import u3.l;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class PaddingValuesElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final m f86b;

    /* renamed from: c, reason: collision with root package name */
    private final l f87c;

    public PaddingValuesElement(m mVar, l lVar) {
        this.f86b = mVar;
        this.f87c = lVar;
    }

    public boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return n.a(this.f86b, paddingValuesElement.f86b);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public c f() {
        return new c(this.f86b);
    }

    public int hashCode() {
        return this.f86b.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(c cVar) {
        cVar.x1(this.f86b);
    }
}
