package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final w f3696a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3697b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3698c;

    public v(w wVar, int i5, int i6) {
        this.f3696a = wVar;
        this.f3697b = i5;
        this.f3698c = i6;
    }

    public final int a() {
        return this.f3698c;
    }

    public final w b() {
        return this.f3696a;
    }

    public final int c() {
        return this.f3697b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return v3.n.a(this.f3696a, vVar.f3696a) && this.f3697b == vVar.f3697b && this.f3698c == vVar.f3698c;
    }

    public int hashCode() {
        return (((this.f3696a.hashCode() * 31) + Integer.hashCode(this.f3697b)) * 31) + Integer.hashCode(this.f3698c);
    }

    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f3696a + ", startIndex=" + this.f3697b + ", endIndex=" + this.f3698c + ')';
    }
}
