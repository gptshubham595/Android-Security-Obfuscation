package b;

import android.view.View;
import h2.m0;
import h2.q0;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements h2.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f290d;

    public /* synthetic */ t(Object obj) {
        this.f290d = obj;
    }

    @Override // h2.d
    public q0 a(View view, q0 q0Var) {
        j2.g gVar = (j2.g) this.f290d;
        ArrayList arrayList = gVar.f1839b;
        m0 m0Var = q0Var.f1419a;
        c2.b bVarB = c2.b.b(m0Var.f(519), m0Var.f(64));
        c2.b bVarB2 = c2.b.b(m0Var.g(519), m0Var.g(64));
        if (!bVarB.equals(gVar.f1840c) || !bVarB2.equals(gVar.f1841d)) {
            gVar.f1840c = bVarB;
            gVar.f1841d = bVarB2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                j2.c cVar = (j2.c) arrayList.get(size);
                cVar.f1827c = bVarB;
                cVar.f1828d = bVarB2;
                cVar.c();
            }
        }
        return q0Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Iterable, java.lang.Object] */
    public void b() {
        o3.e eVar = (o3.e) this.f290d;
        synchronized (f0.p.f1209c) {
            ?? r22 = f0.p.f1214h;
            p3.g.e(r22, "<this>");
            ArrayList arrayList = new ArrayList(e3.o.V(r22));
            boolean z4 = false;
            for (Object obj : r22) {
                boolean z5 = true;
                if (!z4 && p3.g.a(obj, eVar)) {
                    z4 = true;
                    z5 = false;
                }
                if (z5) {
                    arrayList.add(obj);
                }
            }
            f0.p.f1214h = arrayList;
        }
    }
}
