package p3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class f extends b implements e, t3.a, d3.c {

    /* renamed from: j, reason: collision with root package name */
    public final int f2522j;

    /* renamed from: k, reason: collision with root package name */
    public final int f2523k;

    public f(int i4, Class cls, String str, String str2, int i5) {
        this(i4, a.f2512d, cls, str, str2, i5, 0);
    }

    @Override // p3.b
    public final t3.a b() {
        o.f2531a.getClass();
        return this;
    }

    @Override // p3.e
    public final int c() {
        return this.f2522j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f2516g.equals(fVar.f2516g) && this.f2517h.equals(fVar.f2517h) && this.f2523k == fVar.f2523k && this.f2522j == fVar.f2522j && g.a(this.f2514e, fVar.f2514e) && e().equals(fVar.e());
        }
        if (!(obj instanceof f)) {
            return false;
        }
        t3.a aVar = this.f2513d;
        if (aVar == null) {
            b();
            this.f2513d = this;
            aVar = this;
        }
        return obj.equals(aVar);
    }

    public final int hashCode() {
        e();
        return this.f2517h.hashCode() + ((this.f2516g.hashCode() + (e().hashCode() * 31)) * 31);
    }

    public final String toString() {
        t3.a aVar = this.f2513d;
        if (aVar == null) {
            b();
            this.f2513d = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.f2516g;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public f(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(obj, cls, str, str2, (i5 & 1) == 1);
        this.f2522j = i4;
        this.f2523k = 0;
    }
}
