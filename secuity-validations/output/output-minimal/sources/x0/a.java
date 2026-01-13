package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements s {

    /* renamed from: b, reason: collision with root package name */
    private final int f5876b;

    public a(int i5) {
        this.f5876b = i5;
    }

    public final int a() {
        return this.f5876b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!v3.n.a(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        v3.n.c(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.f5876b == ((a) obj).f5876b;
    }

    public int hashCode() {
        return this.f5876b;
    }

    public String toString() {
        return "AndroidPointerIcon(type=" + this.f5876b + ')';
    }
}
