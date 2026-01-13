package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3623b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f3624c = e(0);

    /* renamed from: d, reason: collision with root package name */
    private static final int f3625d = e(1);

    /* renamed from: e, reason: collision with root package name */
    private static final int f3626e = e(2);

    /* renamed from: a, reason: collision with root package name */
    private final int f3627a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return h.f3626e;
        }

        public final int b() {
            return h.f3624c;
        }

        public final int c() {
            return h.f3625d;
        }

        private a() {
        }
    }

    private /* synthetic */ h(int i5) {
        this.f3627a = i5;
    }

    public static final /* synthetic */ h d(int i5) {
        return new h(i5);
    }

    public static boolean f(int i5, Object obj) {
        return (obj instanceof h) && i5 == ((h) obj).j();
    }

    public static final boolean g(int i5, int i6) {
        return i5 == i6;
    }

    public static int h(int i5) {
        return Integer.hashCode(i5);
    }

    public static String i(int i5) {
        if (i5 == f3624c) {
            return "EmojiSupportMatch.Default";
        }
        if (i5 == f3625d) {
            return "EmojiSupportMatch.None";
        }
        if (i5 == f3626e) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i5 + ')';
    }

    public boolean equals(Object obj) {
        return f(this.f3627a, obj);
    }

    public int hashCode() {
        return h(this.f3627a);
    }

    public final /* synthetic */ int j() {
        return this.f3627a;
    }

    public String toString() {
        return i(this.f3627a);
    }

    private static int e(int i5) {
        return i5;
    }
}
