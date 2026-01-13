package j1;

import d1.a1;
import java.util.List;
import k1.r;
import k1.v;
import k1.w;
import u3.p;
import y1.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m {
    private static final boolean a(r rVar) {
        c(rVar);
        e.b.a(k1.l.a(rVar.y(), w.f3158a.L()));
        return false;
    }

    private static final List b(r rVar) {
        return rVar.n(false, false, false);
    }

    public static final p c(r rVar) {
        return (p) k1.l.a(rVar.y(), k1.j.f3109a.u());
    }

    private static final void d(r rVar, int i5, u3.l lVar) {
        r rVar2;
        x.c cVar = new x.c(new r[16], 0);
        List listB = b(rVar);
        while (true) {
            cVar.d(cVar.k(), listB);
            while (cVar.k() != 0) {
                rVar2 = (r) cVar.p(cVar.k() - 1);
                if (!v.c(rVar2) && !rVar2.y().d(w.f3158a.f())) {
                    a1 a1VarF = rVar2.f();
                    if (a1VarF == null) {
                        a1.a.c("Expected semantics node to have a coordinator.");
                        throw new i3.f();
                    }
                    b1.i iVarS = a1VarF.s();
                    o oVarA = y1.p.a(b1.j.c(iVarS));
                    if (oVarA.j()) {
                        continue;
                    } else {
                        if (!a(rVar2)) {
                            break;
                        }
                        int i6 = i5 + 1;
                        lVar.i(new l(rVar2, i6, oVarA, iVarS));
                        d(rVar2, i6, lVar);
                    }
                }
            }
            return;
            listB = b(rVar2);
        }
    }

    static /* synthetic */ void e(r rVar, int i5, u3.l lVar, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        d(rVar, i5, lVar);
    }
}
