package p3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k extends b implements t3.c {

    /* renamed from: j, reason: collision with root package name */
    public final boolean f2527j;

    public k(Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, true);
        this.f2527j = false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            return e().equals(kVar.e()) && this.f2516g.equals(kVar.f2516g) && this.f2517h.equals(kVar.f2517h) && g.a(this.f2514e, kVar.f2514e);
        }
        if (obj instanceof t3.c) {
            return obj.equals(i());
        }
        return false;
    }

    public final int hashCode() {
        return this.f2517h.hashCode() + ((this.f2516g.hashCode() + (e().hashCode() * 31)) * 31);
    }

    public final t3.a i() {
        if (this.f2527j) {
            return this;
        }
        t3.a aVar = this.f2513d;
        if (aVar != null) {
            return aVar;
        }
        t3.a aVarB = b();
        this.f2513d = aVarB;
        return aVarB;
    }

    public final String toString() {
        t3.a aVarI = i();
        if (aVarI != this) {
            return aVarI.toString();
        }
        return "property " + this.f2516g + " (Kotlin reflection is not available)";
    }
}
