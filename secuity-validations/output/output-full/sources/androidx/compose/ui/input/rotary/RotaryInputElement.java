package androidx.compose.ui.input.rotary;

import b1.b1;
import c1.q;
import h0.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class RotaryInputElement extends b1 {
    @Override // b1.b1
    public final l d() {
        q qVar = q.f804h;
        x0.a aVar = new x0.a();
        aVar.f3745r = qVar;
        return aVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        ((x0.a) lVar).f3745r = q.f804h;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof RotaryInputElement);
    }

    public final int hashCode() {
        return q.f804h.hashCode() * 31;
    }
}
