package n1;

import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class r2 implements d.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f3687a;

    public r2(String str) {
        this.f3687a = str;
    }

    public final String a() {
        return this.f3687a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r2) && v3.n.a(this.f3687a, ((r2) obj).f3687a);
    }

    public int hashCode() {
        return this.f3687a.hashCode();
    }

    public String toString() {
        return "UrlAnnotation(url=" + this.f3687a + ')';
    }
}
