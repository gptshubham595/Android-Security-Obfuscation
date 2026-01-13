package androidx.compose.ui.input.key;

import d1.u0;
import u3.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class KeyInputElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final l f304b;

    /* renamed from: c, reason: collision with root package name */
    private final l f305c;

    public KeyInputElement(l lVar, l lVar2) {
        this.f304b = lVar;
        this.f305c = lVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return this.f304b == keyInputElement.f304b && this.f305c == keyInputElement.f305c;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f() {
        return new b(this.f304b, this.f305c);
    }

    public int hashCode() {
        l lVar = this.f304b;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        l lVar2 = this.f305c;
        return iHashCode + (lVar2 != null ? lVar2.hashCode() : 0);
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(b bVar) {
        bVar.w1(this.f304b);
        bVar.x1(this.f305c);
    }
}
