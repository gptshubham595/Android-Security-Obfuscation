package h3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends p3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final b f1451f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f1452g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1453e;

    static {
        int i4 = 2;
        f1451f = new b(i4, 0);
        f1452g = new b(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i5) {
        super(i4);
        this.f1453e = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        c cVar;
        switch (this.f1453e) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                p3.g.e(str, "acc");
                p3.g.e(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                p3.g.e(iVar, "acc");
                p3.g.e(gVar2, "element");
                i iVarQ = iVar.q(gVar2.getKey());
                j jVar = j.f1457d;
                if (iVarQ == jVar) {
                    return gVar2;
                }
                e eVar = e.f1456d;
                f fVar = (f) iVarQ.c(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarQ);
                } else {
                    i iVarQ2 = iVarQ.q(eVar);
                    if (iVarQ2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarQ2));
                }
                return cVar;
        }
    }
}
