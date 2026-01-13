package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d0 implements n {

    /* renamed from: a, reason: collision with root package name */
    private final int f4393a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4394b;

    public d0(int i5, int i6) {
        this.f4393a = i5;
        this.f4394b = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f4393a == d0Var.f4393a && this.f4394b == d0Var.f4394b;
    }

    public int hashCode() {
        return (this.f4393a * 31) + this.f4394b;
    }

    public String toString() {
        return "SetSelectionCommand(start=" + this.f4393a + ", end=" + this.f4394b + ')';
    }
}
