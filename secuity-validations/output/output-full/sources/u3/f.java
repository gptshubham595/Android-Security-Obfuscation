package u3;

import e3.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class f extends g {
    public static List A(d dVar) {
        Iterator it = dVar.iterator();
        if (!it.hasNext()) {
            return u.f1130d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return r3.a.E(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
