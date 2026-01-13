package b1;

import c1.h2;
import v.o2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g extends p3.h implements o3.e {

    /* renamed from: f, reason: collision with root package name */
    public static final g f367f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f368g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f369h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f370i;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371e;

    static {
        int i4 = 2;
        f367f = new g(i4, 0);
        f368g = new g(i4, 1);
        f369h = new g(i4, 2);
        f370i = new g(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, int i5) {
        super(i4);
        this.f371e = i5;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f371e) {
            case 0:
                ((Number) obj2).intValue();
                ((i) obj).getClass();
                break;
            case 1:
                z0.z zVar = (z0.z) obj2;
                k0 k0Var = (k0) ((i) obj);
                if (!p3.g.a(k0Var.f425x, zVar)) {
                    k0Var.f425x = zVar;
                    k0Var.B();
                }
                break;
            case 2:
                ((k0) ((i) obj)).Z((h0.m) obj2);
                break;
            default:
                v.a0 a0Var = (v.a0) obj2;
                k0 k0Var2 = (k0) ((i) obj);
                k0Var2.B = a0Var;
                g1 g1Var = k0Var2.F;
                o2 o2Var = c1.m1.f766h;
                d0.j jVar = (d0.j) a0Var;
                jVar.getClass();
                k0Var2.W((w1.c) v.y.l(jVar, o2Var));
                w1.i iVar = (w1.i) v.y.l(jVar, c1.m1.f772n);
                if (k0Var2.f427z != iVar) {
                    k0Var2.f427z = iVar;
                    k0Var2.B();
                    k0 k0VarR = k0Var2.r();
                    if (k0VarR != null) {
                        k0VarR.z();
                    }
                    k0Var2.A();
                    for (h0.l lVar = g1Var.f381f; lVar != null; lVar = lVar.f1359i) {
                        lVar.getClass();
                    }
                }
                k0Var2.a0((h2) v.y.l(jVar, c1.m1.f777s));
                h0.l lVar2 = g1Var.f381f;
                if ((lVar2.f1357g & 32768) != 0) {
                    while (lVar2 != null) {
                        if ((lVar2.f1356f & 32768) != 0) {
                            h0.l lVarE = lVar2;
                            x.e eVar = null;
                            while (lVarE != null) {
                                if (lVarE instanceof l0.m) {
                                    h0.l lVar3 = ((l0.m) lVarE).f1354d;
                                    if (lVar3.f1367q) {
                                        l1.c(lVar3);
                                    } else {
                                        lVar3.f1363m = true;
                                    }
                                } else if ((lVarE.f1356f & 32768) != 0 && (lVarE instanceof k)) {
                                    int i4 = 0;
                                    for (h0.l lVar4 = null; lVar4 != null; lVar4 = lVar4.f1359i) {
                                        if ((lVar4.f1356f & 32768) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                lVarE = lVar4;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE != null) {
                                                    eVar.b(lVarE);
                                                    lVarE = null;
                                                }
                                                eVar.b(lVar4);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                lVarE = l.e(eVar);
                            }
                        }
                        if ((lVar2.f1357g & 32768) != 0) {
                            lVar2 = lVar2.f1359i;
                        }
                    }
                }
                break;
        }
        return d3.n.f1059a;
    }
}
