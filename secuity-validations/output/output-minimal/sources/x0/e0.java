package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f5898a;

    private /* synthetic */ e0(int i5) {
        this.f5898a = i5;
    }

    public static final /* synthetic */ e0 a(int i5) {
        return new e0(i5);
    }

    public static boolean c(int i5, Object obj) {
        return (obj instanceof e0) && i5 == ((e0) obj).f();
    }

    public static int d(int i5) {
        return Integer.hashCode(i5);
    }

    public static String e(int i5) {
        return "PointerKeyboardModifiers(packedValue=" + i5 + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f5898a, obj);
    }

    public final /* synthetic */ int f() {
        return this.f5898a;
    }

    public int hashCode() {
        return d(this.f5898a);
    }

    public String toString() {
        return e(this.f5898a);
    }

    public static int b(int i5) {
        return i5;
    }
}
