package j0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i implements i0 {

    /* renamed from: b, reason: collision with root package name */
    private final int f2856b;

    private /* synthetic */ i(int i5) {
        this.f2856b = i5;
    }

    public static final /* synthetic */ i a(int i5) {
        return new i(i5);
    }

    public static boolean c(int i5, Object obj) {
        return (obj instanceof i) && i5 == ((i) obj).f();
    }

    public static int d(int i5) {
        return Integer.hashCode(i5);
    }

    public static String e(int i5) {
        return "AndroidContentDataType(androidAutofillType=" + i5 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f2856b, obj);
    }

    public final /* synthetic */ int f() {
        return this.f2856b;
    }

    public int hashCode() {
        return d(this.f2856b);
    }

    public String toString() {
        return e(this.f2856b);
    }

    public static int b(int i5) {
        return i5;
    }
}
