package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    private final c0 f3594a;

    public e0(d0 d0Var, c0 c0Var) {
        this.f3594a = c0Var;
    }

    public final c0 a() {
        return this.f3594a;
    }

    public final d0 b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e0) && v3.n.a(this.f3594a, ((e0) obj).f3594a) && v3.n.a(null, null);
    }

    public int hashCode() {
        c0 c0Var = this.f3594a;
        if (c0Var != null) {
            return c0Var.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "PlatformTextStyle(spanStyle=" + ((Object) null) + ", paragraphSyle=" + this.f3594a + ')';
    }

    public e0(boolean z4) {
        this(null, new c0(z4));
    }
}
