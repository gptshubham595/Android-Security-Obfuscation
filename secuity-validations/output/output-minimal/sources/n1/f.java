package n1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import n1.d;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final d f3598a = new d("", null, 2, 0 == true ? 1 : 0);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return l3.a.d(Integer.valueOf(((d.c) obj).h()), Integer.valueOf(((d.c) obj2).h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add((d.c) list.get(i5));
        }
        int size2 = list2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            arrayList.add((d.c) list2.get(i6));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(List list, int i5, int i6) {
        if (!(i5 <= i6)) {
            s1.a.a("start (" + i5 + ") should be less than or equal to end (" + i6 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            d.c cVar = (d.c) list.get(i7);
            if (h(i5, i6, cVar.h(), cVar.f())) {
                arrayList.add(new d.c(cVar.g(), Math.max(i5, cVar.h()) - i5, Math.min(i6, cVar.f()) - i5, cVar.i()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List g(d dVar, int i5, int i6, u3.l lVar) {
        List listB;
        if (i5 == i6 || (listB = dVar.b()) == null) {
            return null;
        }
        if (i5 != 0 || i6 < dVar.i().length()) {
            ArrayList arrayList = new ArrayList(listB.size());
            int size = listB.size();
            for (int i7 = 0; i7 < size; i7++) {
                d.c cVar = (d.c) listB.get(i7);
                if ((lVar != null ? ((Boolean) lVar.i(cVar.g())).booleanValue() : true) && h(i5, i6, cVar.h(), cVar.f())) {
                    arrayList.add(new d.c((d.a) cVar.g(), y3.g.l(cVar.h(), i5, i6) - i5, y3.g.l(cVar.f(), i5, i6) - i5, cVar.i()));
                }
            }
            return arrayList;
        }
        if (lVar == null) {
            return listB;
        }
        ArrayList arrayList2 = new ArrayList(listB.size());
        int size2 = listB.size();
        for (int i8 = 0; i8 < size2; i8++) {
            Object obj = listB.get(i8);
            if (((Boolean) lVar.i(((d.c) obj).g())).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final boolean h(int i5, int i6, int i7, int i8) {
        return ((i5 < i8) & (i7 < i6)) | (((i5 == i6) | (i7 == i8)) & (i5 == i7));
    }

    public static final List i(d dVar, z zVar) {
        List listK;
        List listF = dVar.f();
        if (listF == null || (listK = j3.q.X(listF, new a())) == null) {
            listK = j3.q.k();
        }
        ArrayList arrayList = new ArrayList();
        j3.j jVar = new j3.j();
        int size = listK.size();
        int iF = 0;
        for (int i5 = 0; i5 < size; i5++) {
            d.c cVar = (d.c) listK.get(i5);
            d.c cVarE = d.c.e(cVar, zVar.l((z) cVar.g()), 0, 0, null, 14, null);
            while (iF < cVarE.h() && !jVar.isEmpty()) {
                d.c cVar2 = (d.c) jVar.last();
                if (cVarE.h() < cVar2.f()) {
                    arrayList.add(new d.c(cVar2.g(), iF, cVarE.h()));
                    iF = cVarE.h();
                } else {
                    arrayList.add(new d.c(cVar2.g(), iF, cVar2.f()));
                    iF = cVar2.f();
                    while (!jVar.isEmpty() && iF == ((d.c) jVar.last()).f()) {
                        jVar.removeLast();
                    }
                }
            }
            if (iF < cVarE.h()) {
                arrayList.add(new d.c(zVar, iF, cVarE.h()));
                iF = cVarE.h();
            }
            d.c cVar3 = (d.c) jVar.l();
            if (cVar3 == null) {
                jVar.add(new d.c(cVarE.g(), cVarE.h(), cVarE.f()));
            } else if (cVar3.h() == cVarE.h() && cVar3.f() == cVarE.f()) {
                jVar.removeLast();
                jVar.add(new d.c(((z) cVar3.g()).l((z) cVarE.g()), cVarE.h(), cVarE.f()));
            } else if (cVar3.h() == cVar3.f()) {
                arrayList.add(new d.c(cVar3.g(), cVar3.h(), cVar3.f()));
                jVar.removeLast();
                jVar.add(new d.c(cVarE.g(), cVarE.h(), cVarE.f()));
            } else {
                if (cVar3.f() < cVarE.f()) {
                    throw new IllegalArgumentException();
                }
                jVar.add(new d.c(((z) cVar3.g()).l((z) cVarE.g()), cVarE.h(), cVarE.f()));
            }
        }
        while (iF <= dVar.i().length() && !jVar.isEmpty()) {
            d.c cVar4 = (d.c) jVar.last();
            arrayList.add(new d.c(cVar4.g(), iF, cVar4.f()));
            iF = cVar4.f();
            while (!jVar.isEmpty() && iF == ((d.c) jVar.last()).f()) {
                jVar.removeLast();
            }
        }
        if (iF < dVar.i().length()) {
            arrayList.add(new d.c(zVar, iF, dVar.i().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new d.c(zVar, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d j(d dVar, int i5, int i6) {
        String strSubstring;
        if (i5 != i6) {
            strSubstring = dVar.i().substring(i5, i6);
            v3.n.d(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List listG = g(dVar, i5, i6, new u3.l() { // from class: n1.e
            @Override // u3.l
            public final Object i(Object obj) {
                return Boolean.valueOf(f.k((d.a) obj));
            }
        });
        if (listG == null) {
            listG = j3.q.k();
        }
        return new d(strSubstring, listG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(d.a aVar) {
        return !(aVar instanceof z);
    }
}
