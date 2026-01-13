package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final z f1960a;

    /* renamed from: b, reason: collision with root package name */
    public final z f1961b;

    /* renamed from: c, reason: collision with root package name */
    public final z f1962c;

    /* renamed from: d, reason: collision with root package name */
    public final z f1963d;

    public e0(z zVar, z zVar2, z zVar3, z zVar4) {
        this.f1960a = zVar;
        this.f1961b = zVar2;
        this.f1962c = zVar3;
        this.f1963d = zVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return p3.g.a(this.f1960a, e0Var.f1960a) && p3.g.a(this.f1961b, e0Var.f1961b) && p3.g.a(this.f1962c, e0Var.f1962c) && p3.g.a(this.f1963d, e0Var.f1963d);
    }

    public final int hashCode() {
        z zVar = this.f1960a;
        int iHashCode = (zVar != null ? zVar.hashCode() : 0) * 31;
        z zVar2 = this.f1961b;
        int iHashCode2 = (iHashCode + (zVar2 != null ? zVar2.hashCode() : 0)) * 31;
        z zVar3 = this.f1962c;
        int iHashCode3 = (iHashCode2 + (zVar3 != null ? zVar3.hashCode() : 0)) * 31;
        z zVar4 = this.f1963d;
        return iHashCode3 + (zVar4 != null ? zVar4.hashCode() : 0);
    }
}
