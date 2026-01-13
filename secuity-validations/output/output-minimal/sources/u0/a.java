package u0;

import v3.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0087a f5088b = new C0087a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f5089c = d(1);

    /* renamed from: d, reason: collision with root package name */
    private static final int f5090d = d(2);

    /* renamed from: a, reason: collision with root package name */
    private final int f5091a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: u0.a$a, reason: collision with other inner class name */
    public static final class C0087a {
        public /* synthetic */ C0087a(h hVar) {
            this();
        }

        public final int a() {
            return a.f5090d;
        }

        public final int b() {
            return a.f5089c;
        }

        private C0087a() {
        }
    }

    private /* synthetic */ a(int i5) {
        this.f5091a = i5;
    }

    public static final /* synthetic */ a c(int i5) {
        return new a(i5);
    }

    public static boolean e(int i5, Object obj) {
        return (obj instanceof a) && i5 == ((a) obj).i();
    }

    public static final boolean f(int i5, int i6) {
        return i5 == i6;
    }

    public static int g(int i5) {
        return Integer.hashCode(i5);
    }

    public static String h(int i5) {
        return f(i5, f5089c) ? "Touch" : f(i5, f5090d) ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return e(this.f5091a, obj);
    }

    public int hashCode() {
        return g(this.f5091a);
    }

    public final /* synthetic */ int i() {
        return this.f5091a;
    }

    public String toString() {
        return h(this.f5091a);
    }

    public static int d(int i5) {
        return i5;
    }
}
