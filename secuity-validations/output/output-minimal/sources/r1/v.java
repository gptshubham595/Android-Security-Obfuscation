package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4473a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f4474b = e(-1);

    /* renamed from: c, reason: collision with root package name */
    private static final int f4475c = e(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f4476d = e(1);

    /* renamed from: e, reason: collision with root package name */
    private static final int f4477e = e(2);

    /* renamed from: f, reason: collision with root package name */
    private static final int f4478f = e(3);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return v.f4476d;
        }

        public final int b() {
            return v.f4475c;
        }

        public final int c() {
            return v.f4478f;
        }

        public final int d() {
            return v.f4477e;
        }

        private a() {
        }
    }

    public static final boolean f(int i5, int i6) {
        return i5 == i6;
    }

    public static int g(int i5) {
        return Integer.hashCode(i5);
    }

    public static String h(int i5) {
        return f(i5, f4474b) ? "Unspecified" : f(i5, f4475c) ? "None" : f(i5, f4476d) ? "Characters" : f(i5, f4477e) ? "Words" : f(i5, f4478f) ? "Sentences" : "Invalid";
    }

    private static int e(int i5) {
        return i5;
    }
}
