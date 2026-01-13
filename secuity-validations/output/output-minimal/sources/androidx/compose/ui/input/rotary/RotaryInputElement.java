package androidx.compose.ui.input.rotary;

import d1.u0;
import u3.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class RotaryInputElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final l f310b;

    /* renamed from: c, reason: collision with root package name */
    private final l f311c;

    public RotaryInputElement(l lVar, l lVar2) {
        this.f310b = lVar;
        this.f311c = lVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        RotaryInputElement rotaryInputElement = (RotaryInputElement) obj;
        return this.f310b == rotaryInputElement.f310b && this.f311c == rotaryInputElement.f311c;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f() {
        return new b(this.f310b, this.f311c);
    }

    public int hashCode() {
        l lVar = this.f310b;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        l lVar2 = this.f311c;
        return iHashCode + (lVar2 != null ? lVar2.hashCode() : 0);
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(b bVar) {
        bVar.w1(this.f310b);
        bVar.x1(this.f311c);
    }
}
