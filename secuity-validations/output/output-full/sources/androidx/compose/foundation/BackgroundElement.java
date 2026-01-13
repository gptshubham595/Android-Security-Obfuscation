package androidx.compose.foundation;

import b1.b1;
import b1.c;
import h0.l;
import n0.y;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
final class BackgroundElement extends b1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f123a;

    /* renamed from: b, reason: collision with root package name */
    public final float f124b = 1.0f;

    /* renamed from: c, reason: collision with root package name */
    public final y f125c;

    public BackgroundElement(long j4, y yVar) {
        this.f123a = j4;
        this.f125c = yVar;
    }

    @Override // b1.b1
    public final l d() {
        l.a aVar = new l.a();
        aVar.f1869r = this.f123a;
        aVar.f1870s = this.f125c;
        aVar.f1871t = 9205357640488583168L;
        return aVar;
    }

    @Override // b1.b1
    public final void e(l lVar) {
        l.a aVar = (l.a) lVar;
        aVar.f1869r = this.f123a;
        aVar.f1870s = this.f125c;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && n0.l.c(this.f123a, backgroundElement.f123a) && this.f124b == backgroundElement.f124b && g.a(this.f125c, backgroundElement.f125c);
    }

    public final int hashCode() {
        int i4 = n0.l.f2271g;
        return this.f125c.hashCode() + c.a(this.f124b, Long.hashCode(this.f123a) * 961, 31);
    }
}
