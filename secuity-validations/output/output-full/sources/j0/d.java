package j0;

import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f1786a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1787b;

    /* renamed from: c, reason: collision with root package name */
    public final e f1788c;

    /* renamed from: d, reason: collision with root package name */
    public final a1.d f1789d;

    public d(int i4, long j4, e eVar, a1.d dVar) {
        this.f1786a = i4;
        this.f1787b = j4;
        this.f1788c = eVar;
        this.f1789d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f1786a == dVar.f1786a && this.f1787b == dVar.f1787b && this.f1788c == dVar.f1788c && g.a(this.f1789d, dVar.f1789d);
    }

    public final int hashCode() {
        int iHashCode = (this.f1788c.hashCode() + b1.c.c(Integer.hashCode(this.f1786a) * 31, 31, this.f1787b)) * 31;
        a1.d dVar = this.f1789d;
        return iHashCode + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f1786a + ", timestamp=" + this.f1787b + ", type=" + this.f1788c + ", structureCompat=" + this.f1789d + ')';
    }
}
