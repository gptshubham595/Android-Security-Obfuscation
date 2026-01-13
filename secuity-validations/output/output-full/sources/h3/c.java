package h3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements i, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final i f1454d;

    /* renamed from: e, reason: collision with root package name */
    public final g f1455e;

    public c(g gVar, i iVar) {
        p3.g.e(iVar, "left");
        p3.g.e(gVar, "element");
        this.f1454d = iVar;
        this.f1455e = gVar;
    }

    @Override // h3.i
    public final g c(h hVar) {
        p3.g.e(hVar, "key");
        c cVar = this;
        while (true) {
            g gVarC = cVar.f1455e.c(hVar);
            if (gVarC != null) {
                return gVarC;
            }
            i iVar = cVar.f1454d;
            if (!(iVar instanceof c)) {
                return iVar.c(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            int i4 = 2;
            c cVar2 = cVar;
            int i5 = 2;
            while (true) {
                i iVar = cVar2.f1454d;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i5++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f1454d;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i4++;
            }
            if (i5 == i4) {
                c cVar4 = this;
                while (true) {
                    g gVar = cVar4.f1455e;
                    if (!p3.g.a(cVar.c(gVar.getKey()), gVar)) {
                        zA = false;
                        break;
                    }
                    i iVar3 = cVar4.f1454d;
                    if (!(iVar3 instanceof c)) {
                        p3.g.c(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        g gVar2 = (g) iVar3;
                        zA = p3.g.a(cVar.c(gVar2.getKey()), gVar2);
                        break;
                    }
                    cVar4 = (c) iVar3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1455e.hashCode() + this.f1454d.hashCode();
    }

    @Override // h3.i
    public final i q(h hVar) {
        p3.g.e(hVar, "key");
        g gVar = this.f1455e;
        g gVarC = gVar.c(hVar);
        i iVar = this.f1454d;
        if (gVarC != null) {
            return iVar;
        }
        i iVarQ = iVar.q(hVar);
        return iVarQ == iVar ? this : iVarQ == j.f1457d ? gVar : new c(gVar, iVarQ);
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return eVar.g(this.f1454d.s(obj, eVar), this.f1455e);
    }

    @Override // h3.i
    public final i t(i iVar) {
        p3.g.e(iVar, "context");
        return iVar == j.f1457d ? this : (i) iVar.s(this, b.f1452g);
    }

    public final String toString() {
        return "[" + ((String) s("", b.f1451f)) + ']';
    }
}
