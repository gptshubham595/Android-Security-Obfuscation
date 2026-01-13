package a4;

import j3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v3.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class l extends k {
    public static d f(d dVar, u3.l lVar) {
        n.e(dVar, "<this>");
        n.e(lVar, "transform");
        return new m(dVar, lVar);
    }

    public static List g(d dVar) {
        n.e(dVar, "<this>");
        Iterator it = dVar.iterator();
        if (!it.hasNext()) {
            return q.k();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return q.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
