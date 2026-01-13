package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final long f5882a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5883b;

    /* renamed from: c, reason: collision with root package name */
    private long f5884c;

    public /* synthetic */ b(long j5, long j6, long j7, v3.h hVar) {
        this(j5, j6, j7);
    }

    public final long a() {
        return this.f5884c;
    }

    public final long b() {
        return this.f5883b;
    }

    public final long c() {
        return this.f5882a;
    }

    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f5882a + ", position=" + ((Object) o0.f.n(this.f5883b)) + ')';
    }

    public /* synthetic */ b(long j5, long j6, v3.h hVar) {
        this(j5, j6);
    }

    private b(long j5, long j6) {
        this.f5882a = j5;
        this.f5883b = j6;
        this.f5884c = o0.f.f3816b.c();
    }

    private b(long j5, long j6, long j7) {
        this(j5, j6, (v3.h) null);
        this.f5884c = j7;
    }
}
