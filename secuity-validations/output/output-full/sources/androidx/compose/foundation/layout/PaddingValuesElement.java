package androidx.compose.foundation.layout;

import b1.b1;
import h0.l;
import m.o;
import m.p;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class PaddingValuesElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final o f127a;

    public PaddingValuesElement(o oVar) {
        this.f127a = oVar;
    }

    @Override // b1.b1
    public final l d() {
        p pVar = new p();
        pVar.f2102r = this.f127a;
        return pVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        ((p) lVar).f2102r = this.f127a;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return g.a(this.f127a, paddingValuesElement.f127a);
    }

    public final int hashCode() {
        return this.f127a.hashCode();
    }
}
