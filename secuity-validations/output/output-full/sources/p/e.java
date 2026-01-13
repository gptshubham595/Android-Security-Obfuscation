package p;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f2477a;

    /* renamed from: b, reason: collision with root package name */
    public String f2478b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2479c = false;

    /* renamed from: d, reason: collision with root package name */
    public d f2480d = null;

    public e(String str, String str2) {
        this.f2477a = str;
        this.f2478b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return p3.g.a(this.f2477a, eVar.f2477a) && p3.g.a(this.f2478b, eVar.f2478b) && this.f2479c == eVar.f2479c && p3.g.a(this.f2480d, eVar.f2480d);
    }

    public final int hashCode() {
        int iHashCode = (Boolean.hashCode(this.f2479c) + ((this.f2478b.hashCode() + (this.f2477a.hashCode() * 31)) * 31)) * 31;
        d dVar = this.f2480d;
        return iHashCode + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f2480d + ", isShowingSubstitution=" + this.f2479c + ')';
    }
}
