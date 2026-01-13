package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5905a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f5906b = f(0);

    /* renamed from: c, reason: collision with root package name */
    private static final int f5907c = f(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f5908d = f(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f5909e = f(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f5910f = f(4);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return f0.f5910f;
        }

        public final int b() {
            return f0.f5908d;
        }

        public final int c() {
            return f0.f5909e;
        }

        public final int d() {
            return f0.f5907c;
        }

        public final int e() {
            return f0.f5906b;
        }

        private a() {
        }
    }

    public static final boolean g(int i5, int i6) {
        return i5 == i6;
    }

    public static int h(int i5) {
        return Integer.hashCode(i5);
    }

    public static String i(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch";
    }

    private static int f(int i5) {
        return i5;
    }
}
