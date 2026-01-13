package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e implements androidx.compose.ui.focus.f {

    /* renamed from: a, reason: collision with root package name */
    public static final e f1622a = new e();

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f1623b;

    private e() {
    }

    @Override // androidx.compose.ui.focus.f
    public boolean f() {
        Boolean bool = f1623b;
        if (bool != null) {
            return bool.booleanValue();
        }
        a1.a.c("canFocus is read before it is written");
        throw new i3.f();
    }

    public final boolean l() {
        return f1623b != null;
    }

    public final void m() {
        f1623b = null;
    }
}
