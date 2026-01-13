package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3683a;

    /* renamed from: b, reason: collision with root package name */
    public final e f3684b;

    /* renamed from: c, reason: collision with root package name */
    public final o3.f f3685c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f3686d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f3687e;

    public l(Object obj, e eVar, o3.f fVar, Object obj2, Throwable th) {
        this.f3683a = obj;
        this.f3684b = eVar;
        this.f3685c = fVar;
        this.f3686d = obj2;
        this.f3687e = th;
    }

    public static l a(l lVar, e eVar, Throwable th, int i4) {
        Object obj = lVar.f3683a;
        if ((i4 & 2) != 0) {
            eVar = lVar.f3684b;
        }
        e eVar2 = eVar;
        o3.f fVar = lVar.f3685c;
        Object obj2 = lVar.f3686d;
        if ((i4 & 16) != 0) {
            th = lVar.f3687e;
        }
        return new l(obj, eVar2, fVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return p3.g.a(this.f3683a, lVar.f3683a) && p3.g.a(this.f3684b, lVar.f3684b) && p3.g.a(this.f3685c, lVar.f3685c) && p3.g.a(this.f3686d, lVar.f3686d) && p3.g.a(this.f3687e, lVar.f3687e);
    }

    public final int hashCode() {
        Object obj = this.f3683a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        e eVar = this.f3684b;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        o3.f fVar = this.f3685c;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Object obj2 = this.f3686d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f3687e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f3683a + ", cancelHandler=" + this.f3684b + ", onCancellation=" + this.f3685c + ", idempotentResume=" + this.f3686d + ", cancelCause=" + this.f3687e + ')';
    }

    public /* synthetic */ l(Object obj, e eVar, o3.f fVar, Throwable th, int i4) {
        this(obj, (i4 & 2) != 0 ? null : eVar, (i4 & 4) != 0 ? null : fVar, (Object) null, (i4 & 16) != 0 ? null : th);
    }
}
