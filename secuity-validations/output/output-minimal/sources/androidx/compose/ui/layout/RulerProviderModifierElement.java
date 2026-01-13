package androidx.compose.ui.layout;

import d1.u0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class RulerProviderModifierElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final f f312b;

    public RulerProviderModifierElement(f fVar) {
        this.f312b = fVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.f312b : null) == this.f312b;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public t f() {
        return new t(this.f312b);
    }

    public int hashCode() {
        return this.f312b.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(t tVar) {
        tVar.A1(this.f312b);
    }
}
