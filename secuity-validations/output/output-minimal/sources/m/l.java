package m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final int f3477a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3478b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3479c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3480d;

    public l(int i5, int i6, int i7, int i8) {
        this.f3477a = i5;
        this.f3478b = i6;
        this.f3479c = i7;
        this.f3480d = i8;
    }

    public final int a() {
        return this.f3480d;
    }

    public final int b() {
        return this.f3477a;
    }

    public final int c() {
        return this.f3479c;
    }

    public final int d() {
        return this.f3478b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f3477a == lVar.f3477a && this.f3478b == lVar.f3478b && this.f3479c == lVar.f3479c && this.f3480d == lVar.f3480d;
    }

    public int hashCode() {
        return (((((this.f3477a * 31) + this.f3478b) * 31) + this.f3479c) * 31) + this.f3480d;
    }

    public String toString() {
        return "InsetsValues(left=" + this.f3477a + ", top=" + this.f3478b + ", right=" + this.f3479c + ", bottom=" + this.f3480d + ')';
    }
}
