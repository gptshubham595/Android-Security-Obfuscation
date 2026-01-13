package v;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements o3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3247d = 1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3248e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3250g;

    public /* synthetic */ l(a aVar, f2 f2Var, w.j0 j0Var) {
        this.f3248e = aVar;
        this.f3249f = f2Var;
        this.f3250g = j0Var;
    }

    @Override // o3.a
    public final Object a() {
        List listE;
        switch (this.f3247d) {
            case 0:
                q qVar = (q) this.f3248e;
                w.a aVar = (w.a) this.f3249f;
                b2 b2Var = (b2) this.f3250g;
                w.b bVar = qVar.M;
                w.a aVar2 = bVar.f3569b;
                try {
                    bVar.f3569b = aVar;
                    b2 b2Var2 = qVar.G;
                    int[] iArr = qVar.f3311o;
                    i.v vVar = qVar.f3318v;
                    qVar.f3311o = null;
                    qVar.f3318v = null;
                    try {
                        qVar.G = b2Var;
                        boolean z4 = bVar.f3572e;
                        try {
                            bVar.f3572e = false;
                            throw null;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    bVar.f3569b = aVar2;
                    throw th;
                }
            default:
                a aVar3 = (a) this.f3248e;
                f2 f2Var = (f2) this.f3249f;
                w.j0 j0Var = (w.j0) this.f3250g;
                if (aVar3 != null) {
                    f2Var.a(f2Var.c(aVar3) - f2Var.f3216t);
                }
                List listI = r3.a.i(f2Var, null, f2Var.f3216t, null);
                p3.g.e(listI, "<this>");
                g0.a aVar4 = (g0.a) (listI.isEmpty() ? null : listI.get(listI.size() - 1));
                Integer num = aVar4 != null ? aVar4.f1302a : null;
                List listI2 = j0Var.i(num);
                if (num != null && !listI2.isEmpty()) {
                    g0.a aVar5 = (g0.a) e3.m.Z(listI2);
                    int size = listI2.size() - 1;
                    if (size <= 0) {
                        listE = e3.u.f1130d;
                    } else if (size == 1) {
                        listE = r3.a.E(e3.m.d0(listI2));
                    } else {
                        ArrayList arrayList = new ArrayList(size);
                        if (listI2 instanceof RandomAccess) {
                            int size2 = listI2.size();
                            for (int i4 = 1; i4 < size2; i4++) {
                                arrayList.add(listI2.get(i4));
                            }
                        } else {
                            ListIterator listIterator = listI2.listIterator(1);
                            while (listIterator.hasNext()) {
                                arrayList.add(listIterator.next());
                            }
                        }
                        listE = arrayList;
                    }
                    aVar5.getClass();
                    listI2 = e3.m.f0(r3.a.E(new g0.a(null, num)), listE);
                }
                return e3.m.f0(listI, listI2);
        }
    }

    public /* synthetic */ l(q qVar, w.a aVar, b2 b2Var, x0 x0Var) {
        this.f3248e = qVar;
        this.f3249f = aVar;
        this.f3250g = b2Var;
    }
}
