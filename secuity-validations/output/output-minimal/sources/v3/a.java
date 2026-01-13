package v3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements j, Serializable {

    /* renamed from: m, reason: collision with root package name */
    protected final Object f5590m;

    /* renamed from: n, reason: collision with root package name */
    private final Class f5591n;

    /* renamed from: o, reason: collision with root package name */
    private final String f5592o;

    /* renamed from: p, reason: collision with root package name */
    private final String f5593p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f5594q;

    /* renamed from: r, reason: collision with root package name */
    private final int f5595r;

    /* renamed from: s, reason: collision with root package name */
    private final int f5596s;

    public a(int i5, Object obj, Class cls, String str, String str2, int i6) {
        this.f5590m = obj;
        this.f5591n = cls;
        this.f5592o = str;
        this.f5593p = str2;
        this.f5594q = (i6 & 1) == 1;
        this.f5595r = i5;
        this.f5596s = i6 >> 1;
    }

    @Override // v3.j
    public int b() {
        return this.f5595r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5594q == aVar.f5594q && this.f5595r == aVar.f5595r && this.f5596s == aVar.f5596s && n.a(this.f5590m, aVar.f5590m) && n.a(this.f5591n, aVar.f5591n) && this.f5592o.equals(aVar.f5592o) && this.f5593p.equals(aVar.f5593p);
    }

    public int hashCode() {
        Object obj = this.f5590m;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f5591n;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f5592o.hashCode()) * 31) + this.f5593p.hashCode()) * 31) + (this.f5594q ? 1231 : 1237)) * 31) + this.f5595r) * 31) + this.f5596s;
    }

    public String toString() {
        return a0.f(this);
    }
}
