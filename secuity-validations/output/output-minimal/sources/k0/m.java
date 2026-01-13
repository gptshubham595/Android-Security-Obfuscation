package k0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class m {

    /* renamed from: a, reason: collision with root package name */
    private final int f3061a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3062b;

    /* renamed from: c, reason: collision with root package name */
    private final n f3063c;

    /* renamed from: d, reason: collision with root package name */
    private final g1.f f3064d;

    public m(int i5, long j5, n nVar, g1.f fVar) {
        this.f3061a = i5;
        this.f3062b = j5;
        this.f3063c = nVar;
        this.f3064d = fVar;
    }

    public final int a() {
        return this.f3061a;
    }

    public final g1.f b() {
        return this.f3064d;
    }

    public final n c() {
        return this.f3063c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f3061a == mVar.f3061a && this.f3062b == mVar.f3062b && this.f3063c == mVar.f3063c && v3.n.a(this.f3064d, mVar.f3064d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f3061a) * 31) + Long.hashCode(this.f3062b)) * 31) + this.f3063c.hashCode()) * 31;
        g1.f fVar = this.f3064d;
        return iHashCode + (fVar == null ? 0 : fVar.hashCode());
    }

    public String toString() {
        return "ContentCaptureEvent(id=" + this.f3061a + ", timestamp=" + this.f3062b + ", type=" + this.f3063c + ", structureCompat=" + this.f3064d + ')';
    }
}
