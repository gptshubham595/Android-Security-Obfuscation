package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final a f3080d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final e f3081e = new e(0.0f, y3.g.b(0.0f, 0.0f), 0, 4, null);

    /* renamed from: a, reason: collision with root package name */
    private final float f3082a;

    /* renamed from: b, reason: collision with root package name */
    private final y3.b f3083b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3084c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final e a() {
            return e.f3081e;
        }

        private a() {
        }
    }

    public e(float f5, y3.b bVar, int i5) {
        this.f3082a = f5;
        this.f3083b = bVar;
        this.f3084c = i5;
        if (Float.isNaN(f5)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final float b() {
        return this.f3082a;
    }

    public final y3.b c() {
        return this.f3083b;
    }

    public final int d() {
        return this.f3084c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f3082a == eVar.f3082a && v3.n.a(this.f3083b, eVar.f3083b) && this.f3084c == eVar.f3084c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f3082a) * 31) + this.f3083b.hashCode()) * 31) + this.f3084c;
    }

    public String toString() {
        return "ProgressBarRangeInfo(current=" + this.f3082a + ", range=" + this.f3083b + ", steps=" + this.f3084c + ')';
    }

    public /* synthetic */ e(float f5, y3.b bVar, int i5, int i6, v3.h hVar) {
        this(f5, bVar, (i6 & 4) != 0 ? 0 : i5);
    }
}
