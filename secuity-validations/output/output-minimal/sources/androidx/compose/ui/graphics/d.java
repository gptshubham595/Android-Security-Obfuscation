package androidx.compose.ui.graphics;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f280a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final int f281b = d(0);

    /* renamed from: c, reason: collision with root package name */
    private static final int f282c = d(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f283d = d(2);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a() {
            return d.f281b;
        }

        public final int b() {
            return d.f283d;
        }

        public final int c() {
            return d.f282c;
        }

        private a() {
        }
    }

    public static final boolean e(int i5, int i6) {
        return i5 == i6;
    }

    public static int f(int i5) {
        return Integer.hashCode(i5);
    }

    public static String g(int i5) {
        return "CompositingStrategy(value=" + i5 + ')';
    }

    public static int d(int i5) {
        return i5;
    }
}
