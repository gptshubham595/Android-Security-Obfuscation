package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final s1.d f2000a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2001b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2002c;

    public o(s1.d dVar, int i4, int i5) {
        this.f2000a = dVar;
        this.f2001b = i4;
        this.f2002c = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2000a.equals(oVar.f2000a) && this.f2001b == oVar.f2001b && this.f2002c == oVar.f2002c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2002c) + b1.c.b(this.f2001b, this.f2000a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f2000a + ", startIndex=" + this.f2001b + ", endIndex=" + this.f2002c + ')';
    }
}
