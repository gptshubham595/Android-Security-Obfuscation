package androidx.compose.ui.input.key;

import b1.b1;
import c1.s;
import h0.l;
import u0.c;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class KeyInputElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final s f144a;

    public KeyInputElement(s sVar) {
        this.f144a = sVar;
    }

    @Override // b1.b1
    public final l d() {
        c cVar = new c();
        cVar.f3072r = this.f144a;
        return cVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        ((c) lVar).f3072r = this.f144a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyInputElement) {
            return this.f144a == ((KeyInputElement) obj).f144a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f144a.hashCode() * 31;
    }
}
