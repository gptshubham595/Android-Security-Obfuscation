package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i implements q {

    /* renamed from: b, reason: collision with root package name */
    private final int f3467b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3468c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3469d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3470e;

    public i(int i5, int i6, int i7, int i8) {
        this.f3467b = i5;
        this.f3468c = i6;
        this.f3469d = i7;
        this.f3470e = i8;
    }

    @Override // m.q
    public int a(y1.d dVar, y1.s sVar) {
        return this.f3467b;
    }

    @Override // m.q
    public int b(y1.d dVar) {
        return this.f3470e;
    }

    @Override // m.q
    public int c(y1.d dVar) {
        return this.f3468c;
    }

    @Override // m.q
    public int d(y1.d dVar, y1.s sVar) {
        return this.f3469d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f3467b == iVar.f3467b && this.f3468c == iVar.f3468c && this.f3469d == iVar.f3469d && this.f3470e == iVar.f3470e;
    }

    public int hashCode() {
        return (((((this.f3467b * 31) + this.f3468c) * 31) + this.f3469d) * 31) + this.f3470e;
    }

    public String toString() {
        return "Insets(left=" + this.f3467b + ", top=" + this.f3468c + ", right=" + this.f3469d + ", bottom=" + this.f3470e + ')';
    }
}
