package l1;

import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final e f1939a;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f1940b;

    /* renamed from: c, reason: collision with root package name */
    public final List f1941c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1942d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1943e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1944f;

    /* renamed from: g, reason: collision with root package name */
    public final w1.c f1945g;

    /* renamed from: h, reason: collision with root package name */
    public final w1.i f1946h;

    /* renamed from: i, reason: collision with root package name */
    public final o1.e f1947i;

    /* renamed from: j, reason: collision with root package name */
    public final long f1948j;

    public c0(e eVar, g0 g0Var, List list, int i4, boolean z4, int i5, w1.c cVar, w1.i iVar, o1.e eVar2, long j4) {
        this.f1939a = eVar;
        this.f1940b = g0Var;
        this.f1941c = list;
        this.f1942d = i4;
        this.f1943e = z4;
        this.f1944f = i5;
        this.f1945g = cVar;
        this.f1946h = iVar;
        this.f1947i = eVar2;
        this.f1948j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return p3.g.a(this.f1939a, c0Var.f1939a) && p3.g.a(this.f1940b, c0Var.f1940b) && this.f1941c.equals(c0Var.f1941c) && this.f1942d == c0Var.f1942d && this.f1943e == c0Var.f1943e && this.f1944f == c0Var.f1944f && p3.g.a(this.f1945g, c0Var.f1945g) && this.f1946h == c0Var.f1946h && p3.g.a(this.f1947i, c0Var.f1947i) && w1.a.b(this.f1948j, c0Var.f1948j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f1948j) + ((this.f1947i.hashCode() + ((this.f1946h.hashCode() + ((this.f1945g.hashCode() + b1.c.b(this.f1944f, (Boolean.hashCode(this.f1943e) + ((((this.f1941c.hashCode() + ((this.f1940b.hashCode() + (this.f1939a.hashCode() * 31)) * 31)) * 31) + this.f1942d) * 31)) * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutInput(text=");
        sb.append((Object) this.f1939a);
        sb.append(", style=");
        sb.append(this.f1940b);
        sb.append(", placeholders=");
        sb.append(this.f1941c);
        sb.append(", maxLines=");
        sb.append(this.f1942d);
        sb.append(", softWrap=");
        sb.append(this.f1943e);
        sb.append(", overflow=");
        int i4 = this.f1944f;
        sb.append((Object) (i4 == 1 ? "Clip" : i4 == 2 ? "Ellipsis" : i4 == 5 ? "MiddleEllipsis" : i4 == 3 ? "Visible" : i4 == 4 ? "StartEllipsis" : "Invalid"));
        sb.append(", density=");
        sb.append(this.f1945g);
        sb.append(", layoutDirection=");
        sb.append(this.f1946h);
        sb.append(", fontFamilyResolver=");
        sb.append(this.f1947i);
        sb.append(", constraints=");
        sb.append((Object) w1.a.i(this.f1948j));
        sb.append(')');
        return sb.toString();
    }
}
