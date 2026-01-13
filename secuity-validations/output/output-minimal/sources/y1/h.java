package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public static final a f6123n = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private static final float f6124o = e(0.0f);

    /* renamed from: p, reason: collision with root package name */
    private static final float f6125p = e(Float.POSITIVE_INFINITY);

    /* renamed from: q, reason: collision with root package name */
    private static final float f6126q = e(Float.NaN);

    /* renamed from: m, reason: collision with root package name */
    private final float f6127m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final float a() {
            return h.f6126q;
        }

        private a() {
        }
    }

    private /* synthetic */ h(float f5) {
        this.f6127m = f5;
    }

    public static final /* synthetic */ h b(float f5) {
        return new h(f5);
    }

    public static int d(float f5, float f6) {
        return Float.compare(f5, f6);
    }

    public static boolean f(float f5, Object obj) {
        return (obj instanceof h) && Float.compare(f5, ((h) obj).j()) == 0;
    }

    public static final boolean g(float f5, float f6) {
        return Float.compare(f5, f6) == 0;
    }

    public static int h(float f5) {
        return Float.hashCode(f5);
    }

    public static String i(float f5) {
        if (Float.isNaN(f5)) {
            return "Dp.Unspecified";
        }
        return f5 + ".dp";
    }

    public int c(float f5) {
        return d(this.f6127m, f5);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return c(((h) obj).j());
    }

    public boolean equals(Object obj) {
        return f(this.f6127m, obj);
    }

    public int hashCode() {
        return h(this.f6127m);
    }

    public final /* synthetic */ float j() {
        return this.f6127m;
    }

    public String toString() {
        return i(this.f6127m);
    }

    public static float e(float f5) {
        return f5;
    }
}
