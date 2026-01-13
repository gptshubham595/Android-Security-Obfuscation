package androidx.compose.ui.layout;

import b1.b1;
import b1.k0;
import z0.h0;
import z0.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class RulerProviderModifierElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final l f148a;

    public RulerProviderModifierElement(l lVar) {
        this.f148a = lVar;
    }

    @Override // b1.b1
    public final h0.l d() {
        return new h0(this.f148a);
    }

    @Override // b1.b1
    public final void e(h0.l lVar) {
        h0 h0Var = (h0) lVar;
        l lVar2 = h0Var.f3868r;
        l lVar3 = this.f148a;
        if (lVar2 != lVar3) {
            h0Var.f3868r = lVar3;
            k0.S(b1.l.p(h0Var), false, 7);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.f148a : null) == this.f148a;
    }

    public final int hashCode() {
        return this.f148a.hashCode();
    }
}
