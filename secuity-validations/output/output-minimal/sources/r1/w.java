package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4479a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f4480b = j(0);

    /* renamed from: c, reason: collision with root package name */
    private static final int f4481c = j(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f4482d = j(2);

    /* renamed from: e, reason: collision with root package name */
    private static final int f4483e = j(3);

    /* renamed from: f, reason: collision with root package name */
    private static final int f4484f = j(4);

    /* renamed from: g, reason: collision with root package name */
    private static final int f4485g = j(5);

    /* renamed from: h, reason: collision with root package name */
    private static final int f4486h = j(6);

    /* renamed from: i, reason: collision with root package name */
    private static final int f4487i = j(7);

    /* renamed from: j, reason: collision with root package name */
    private static final int f4488j = j(8);

    /* renamed from: k, reason: collision with root package name */
    private static final int f4489k = j(9);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return w.f4482d;
        }

        public final int b() {
            return w.f4489k;
        }

        public final int c() {
            return w.f4486h;
        }

        public final int d() {
            return w.f4483e;
        }

        public final int e() {
            return w.f4488j;
        }

        public final int f() {
            return w.f4487i;
        }

        public final int g() {
            return w.f4484f;
        }

        public final int h() {
            return w.f4481c;
        }

        public final int i() {
            return w.f4485g;
        }

        private a() {
        }
    }

    public static final boolean k(int i5, int i6) {
        return i5 == i6;
    }

    public static int l(int i5) {
        return Integer.hashCode(i5);
    }

    public static String m(int i5) {
        return k(i5, f4480b) ? "Unspecified" : k(i5, f4481c) ? "Text" : k(i5, f4482d) ? "Ascii" : k(i5, f4483e) ? "Number" : k(i5, f4484f) ? "Phone" : k(i5, f4485g) ? "Uri" : k(i5, f4486h) ? "Email" : k(i5, f4487i) ? "Password" : k(i5, f4488j) ? "NumberPassword" : k(i5, f4489k) ? "Decimal" : "Invalid";
    }

    private static int j(int i5) {
        return i5;
    }
}
