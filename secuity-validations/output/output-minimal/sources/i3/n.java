package i3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final Object f2816m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f2817n;

    public n(Object obj, Object obj2) {
        this.f2816m = obj;
        this.f2817n = obj2;
    }

    public final Object a() {
        return this.f2816m;
    }

    public final Object b() {
        return this.f2817n;
    }

    public final Object c() {
        return this.f2816m;
    }

    public final Object d() {
        return this.f2817n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return v3.n.a(this.f2816m, nVar.f2816m) && v3.n.a(this.f2817n, nVar.f2817n);
    }

    public int hashCode() {
        Object obj = this.f2816m;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f2817n;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f2816m + ", " + this.f2817n + ')';
    }
}
