package n;

import m0.d;
import n0.r;
import n0.s;
import n0.t;
import n0.y;
import p3.g;
import w1.c;
import w1.i;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements y {

    /* renamed from: a, reason: collision with root package name */
    public final a f2245a;

    /* renamed from: b, reason: collision with root package name */
    public final a f2246b;

    /* renamed from: c, reason: collision with root package name */
    public final a f2247c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2248d;

    public b(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f2245a = aVar;
        this.f2246b = aVar2;
        this.f2247c = aVar3;
        this.f2248d = aVar4;
    }

    @Override // n0.y
    public final t a(long j4, i iVar, c cVar) {
        float fA = this.f2245a.a(j4, cVar);
        float fA2 = this.f2246b.a(j4, cVar);
        float fA3 = this.f2247c.a(j4, cVar);
        float fA4 = this.f2248d.a(j4, cVar);
        float fMin = Math.min(Float.intBitsToFloat((int) ((j4 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j4 & 2147483647L)));
        float f4 = fA + fA4;
        if (f4 > fMin) {
            float f5 = fMin / f4;
            fA *= f5;
            fA4 *= f5;
        }
        float f6 = fA2 + fA3;
        if (f6 > fMin) {
            float f7 = fMin / f6;
            fA2 *= f7;
            fA3 *= f7;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!").toString());
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new r(a.a.c(0L, j4));
        }
        m0.c cVarC = a.a.c(0L, j4);
        i iVar2 = i.f3639d;
        long jB = a.a.b(iVar == iVar2 ? fA : fA2);
        if (iVar == iVar2) {
            fA = fA2;
        }
        long jB2 = a.a.b(fA);
        long jB3 = a.a.b(iVar == iVar2 ? fA3 : fA4);
        if (iVar != iVar2) {
            fA4 = fA3;
        }
        return new s(new d(cVarC.f2137a, cVarC.f2138b, cVarC.f2139c, cVarC.f2140d, jB, jB2, jB3, a.a.b(fA4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return g.a(this.f2245a, bVar.f2245a) && g.a(this.f2246b, bVar.f2246b) && g.a(this.f2247c, bVar.f2247c) && g.a(this.f2248d, bVar.f2248d);
    }

    public final int hashCode() {
        return this.f2248d.hashCode() + ((this.f2247c.hashCode() + ((this.f2246b.hashCode() + (this.f2245a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f2245a + ", topEnd = " + this.f2246b + ", bottomEnd = " + this.f2247c + ", bottomStart = " + this.f2248d + ')';
    }
}
