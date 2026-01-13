package androidx.compose.ui.semantics;

import d1.u0;
import k1.b;
import k1.k;
import k1.p;
import u3.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class AppendedSemanticsElement extends u0 implements p {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f938b;

    /* renamed from: c, reason: collision with root package name */
    private final l f939c;

    public AppendedSemanticsElement(boolean z4, l lVar) {
        this.f938b = z4;
        this.f939c = lVar;
    }

    @Override // k1.p
    public k c() {
        k kVar = new k();
        kVar.s(this.f938b);
        this.f939c.i(kVar);
        return kVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f938b == appendedSemanticsElement.f938b && this.f939c == appendedSemanticsElement.f939c;
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f() {
        return new b(this.f938b, false, this.f939c);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f938b) * 31) + this.f939c.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(b bVar) {
        bVar.w1(this.f938b);
        bVar.x1(this.f939c);
    }
}
