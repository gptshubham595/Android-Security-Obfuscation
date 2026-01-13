package androidx.compose.foundation.layout;

import b1.b1;
import h0.l;
import m.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class FillElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f126a;

    public FillElement(int i4) {
        this.f126a = i4;
    }

    @Override // b1.b1
    public final l d() {
        k kVar = new k();
        kVar.f2088r = this.f126a;
        kVar.f2089s = 1.0f;
        return kVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        k kVar = (k) lVar;
        kVar.f2088r = this.f126a;
        kVar.f2089s = 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FillElement) {
            return this.f126a == ((FillElement) obj).f126a;
        }
        return false;
    }

    public final int hashCode() {
        int i4 = this.f126a;
        if (i4 == 0) {
            throw null;
        }
        return Float.hashCode(1.0f) + ((i4 - 1) * 31);
    }
}
