package a1;

import b1.g1;
import b1.j;
import b1.k;
import b1.k0;
import h0.l;
import p3.h;
import x.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public interface c extends j {
    default a b() {
        return a.f35a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [o3.a, p3.h] */
    /* JADX WARN: Type inference failed for: r2v10, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [a1.c, b1.j] */
    default Object z(d dVar) {
        g1 g1Var;
        l lVar = (l) this;
        if (!lVar.f1354d.f1367q) {
            y0.a.a("ModifierLocal accessed from an unattached node");
        }
        if (!lVar.f1354d.f1367q) {
            y0.a.b("visitAncestors called on an unattached node");
        }
        l lVar2 = lVar.f1354d.f1358h;
        k0 k0VarP = b1.l.p(this);
        while (k0VarP != null) {
            if ((k0VarP.F.f381f.f1357g & 32) != 0) {
                while (lVar2 != null) {
                    if ((lVar2.f1356f & 32) != 0) {
                        ?? E = lVar2;
                        ?? eVar = 0;
                        while (E != 0) {
                            if (E instanceof c) {
                                c cVar = (c) E;
                                if (cVar.b().a()) {
                                    cVar.b().b();
                                    throw null;
                                }
                            } else if ((E.f1356f & 32) != 0 && (E instanceof k)) {
                                int i4 = 0;
                                l lVar3 = null;
                                E = E;
                                eVar = eVar;
                                while (lVar3 != null) {
                                    if ((lVar3.f1356f & 32) != 0) {
                                        i4++;
                                        eVar = eVar;
                                        if (i4 == 1) {
                                            E = lVar3;
                                        } else {
                                            if (eVar == 0) {
                                                eVar = new e(new l[16]);
                                            }
                                            if (E != 0) {
                                                eVar.b(E);
                                                E = 0;
                                            }
                                            eVar.b(lVar3);
                                        }
                                    }
                                    lVar3 = lVar3.f1359i;
                                    E = E;
                                    eVar = eVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            E = b1.l.e(eVar);
                        }
                    }
                    lVar2 = lVar2.f1358h;
                }
            }
            k0VarP = k0VarP.r();
            lVar2 = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
        }
        return ((h) dVar.f37e).a();
    }
}
