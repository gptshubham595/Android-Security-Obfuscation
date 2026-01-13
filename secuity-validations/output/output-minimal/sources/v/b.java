package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private int f5153a;

    public b(int i5) {
        this.f5153a = i5;
    }

    public final int a() {
        return this.f5153a;
    }

    public final boolean b() {
        return this.f5153a != Integer.MIN_VALUE;
    }

    public final void c(int i5) {
        this.f5153a = i5;
    }

    public final int d(u3 u3Var) {
        return u3Var.c(this);
    }

    public final int e(x3 x3Var) {
        return x3Var.C(this);
    }

    public String toString() {
        return super.toString() + "{ location = " + this.f5153a + " }";
    }
}
