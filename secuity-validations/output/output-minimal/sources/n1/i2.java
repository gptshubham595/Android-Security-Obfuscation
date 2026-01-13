package n1;

import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i2 implements d.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f3637a;

    private /* synthetic */ i2(String str) {
        this.f3637a = str;
    }

    public static final /* synthetic */ i2 a(String str) {
        return new i2(str);
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof i2) && v3.n.a(str, ((i2) obj).f());
    }

    public static int d(String str) {
        return str.hashCode();
    }

    public static String e(String str) {
        return "StringAnnotation(value=" + str + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f3637a, obj);
    }

    public final /* synthetic */ String f() {
        return this.f3637a;
    }

    public int hashCode() {
        return d(this.f3637a);
    }

    public String toString() {
        return e(this.f3637a);
    }

    public static String b(String str) {
        return str;
    }
}
