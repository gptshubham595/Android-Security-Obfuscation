package n1;

import java.util.ArrayList;
import java.util.List;
import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p {
    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list, int i5, int i6) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            d.c cVar = (d.c) list.get(i7);
            if (f.h(i5, i6, cVar.h(), cVar.f())) {
                if (!(i5 <= cVar.h() && cVar.f() <= i6)) {
                    s1.a.a("placeholder can not overlap with paragraph.");
                }
                arrayList.add(new d.c(cVar.g(), cVar.h() - i5, cVar.f() - i5));
            }
        }
        return arrayList;
    }
}
