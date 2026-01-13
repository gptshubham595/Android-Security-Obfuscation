package n;

import o0.j;
import o0.l;
import p0.i1;
import v3.n;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends a {
    public f(b bVar, b bVar2, b bVar3, b bVar4) {
        super(bVar, bVar2, bVar3, bVar4);
    }

    @Override // n.a
    public i1 b(long j5, float f5, float f6, float f7, float f8, s sVar) {
        if (f5 + f6 + f7 + f8 == 0.0f) {
            return new i1.b(l.c(j5));
        }
        o0.g gVarC = l.c(j5);
        s sVar2 = s.f6144m;
        return new i1.c(j.b(gVarC, o0.b.a(sVar == sVar2 ? f5 : f6, 0.0f, 2, null), o0.b.a(sVar == sVar2 ? f6 : f5, 0.0f, 2, null), o0.b.a(sVar == sVar2 ? f7 : f8, 0.0f, 2, null), o0.b.a(sVar == sVar2 ? f8 : f7, 0.0f, 2, null)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return n.a(f(), fVar.f()) && n.a(e(), fVar.e()) && n.a(c(), fVar.c()) && n.a(d(), fVar.d());
    }

    public int hashCode() {
        return (((((f().hashCode() * 31) + e().hashCode()) * 31) + c().hashCode()) * 31) + d().hashCode();
    }

    public String toString() {
        return "RoundedCornerShape(topStart = " + f() + ", topEnd = " + e() + ", bottomEnd = " + c() + ", bottomStart = " + d() + ')';
    }
}
