package o1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final l f2431e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f2432f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f2433g;

    /* renamed from: d, reason: collision with root package name */
    public final int f2434d;

    static {
        l lVar = new l(100);
        l lVar2 = new l(200);
        l lVar3 = new l(300);
        l lVar4 = new l(400);
        l lVar5 = new l(500);
        l lVar6 = new l(600);
        f2431e = lVar6;
        l lVar7 = new l(700);
        l lVar8 = new l(800);
        l lVar9 = new l(900);
        f2432f = lVar4;
        f2433g = lVar5;
        e3.n.T(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9);
    }

    public l(int i4) {
        this.f2434d = i4;
        boolean z4 = false;
        if (1 <= i4 && i4 < 1001) {
            z4 = true;
        }
        if (z4) {
            return;
        }
        q1.a.a("Font weight can be in range [1, 1000]. Current value: " + i4);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return p3.g.f(this.f2434d, ((l) obj).f2434d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return this.f2434d == ((l) obj).f2434d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2434d;
    }

    public final String toString() {
        return "FontWeight(weight=" + this.f2434d + ')';
    }
}
