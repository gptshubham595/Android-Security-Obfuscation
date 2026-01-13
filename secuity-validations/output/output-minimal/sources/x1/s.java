package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6093a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f6094b = f(1);

    /* renamed from: c, reason: collision with root package name */
    private static final int f6095c = f(2);

    /* renamed from: d, reason: collision with root package name */
    private static final int f6096d = f(3);

    /* renamed from: e, reason: collision with root package name */
    private static final int f6097e = f(4);

    /* renamed from: f, reason: collision with root package name */
    private static final int f6098f = f(5);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return s.f6094b;
        }

        public final int b() {
            return s.f6095c;
        }

        public final int c() {
            return s.f6098f;
        }

        public final int d() {
            return s.f6097e;
        }

        public final int e() {
            return s.f6096d;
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
        return g(i5, f6094b) ? "Clip" : g(i5, f6095c) ? "Ellipsis" : g(i5, f6098f) ? "MiddleEllipsis" : g(i5, f6096d) ? "Visible" : g(i5, f6097e) ? "StartEllipsis" : "Invalid";
    }

    public static int f(int i5) {
        return i5;
    }
}
