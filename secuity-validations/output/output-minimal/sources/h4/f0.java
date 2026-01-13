package h4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class f0 {

    /* renamed from: a, reason: collision with root package name */
    private static final int f2465a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f2465a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
