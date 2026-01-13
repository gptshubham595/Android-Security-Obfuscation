package d0;

import java.io.Serializable;
import p3.p;
import v.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements o3.e, p3.e, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f1012d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f1013e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1014f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1015g;

    /* renamed from: i, reason: collision with root package name */
    public final int f1017i;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f1016h = false;

    /* renamed from: j, reason: collision with root package name */
    public final int f1018j = 4;

    public e(int i4, Object obj, Class cls, String str, String str2) {
        this.f1012d = obj;
        this.f1013e = cls;
        this.f1014f = str;
        this.f1015g = str2;
        this.f1017i = i4;
    }

    @Override // p3.e
    public final int c() {
        return this.f1017i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1016h == eVar.f1016h && this.f1017i == eVar.f1017i && this.f1018j == eVar.f1018j && this.f1012d.equals(eVar.f1012d) && this.f1013e.equals(eVar.f1013e) && this.f1014f.equals(eVar.f1014f) && this.f1015g.equals(eVar.f1015g);
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        ((f) this.f1012d).i((q) obj, iIntValue);
        return d3.n.f1059a;
    }

    public final int hashCode() {
        return ((((((this.f1015g.hashCode() + ((this.f1014f.hashCode() + ((this.f1013e.hashCode() + (this.f1012d.hashCode() * 31)) * 31)) * 31)) * 31) + (this.f1016h ? 1231 : 1237)) * 31) + this.f1017i) * 31) + this.f1018j;
    }

    public final String toString() {
        p3.o.f2531a.getClass();
        return p.a(this);
    }
}
