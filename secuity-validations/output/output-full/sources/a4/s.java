package a4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s extends j3.c implements z3.f {

    /* renamed from: g, reason: collision with root package name */
    public final z3.f f99g;

    /* renamed from: h, reason: collision with root package name */
    public final h3.i f100h;

    /* renamed from: i, reason: collision with root package name */
    public final int f101i;

    /* renamed from: j, reason: collision with root package name */
    public h3.i f102j;

    /* renamed from: k, reason: collision with root package name */
    public h3.d f103k;

    public s(z3.f fVar, h3.i iVar) {
        super(p.f96d, h3.j.f1457d);
        this.f99g = fVar;
        this.f100h = iVar;
        this.f101i = ((Number) iVar.s(0, new r(0))).intValue();
    }

    @Override // z3.f
    public final Object b(Object obj, h3.d dVar) {
        try {
            Object objO = o(dVar, obj);
            return objO == i3.a.f1753d ? objO : d3.n.f1059a;
        } catch (Throwable th) {
            this.f102j = new n(dVar.j(), th);
            throw th;
        }
    }

    @Override // j3.a, j3.d
    public final j3.d e() {
        h3.d dVar = this.f103k;
        if (dVar instanceof j3.d) {
            return (j3.d) dVar;
        }
        return null;
    }

    @Override // j3.c, h3.d
    public final h3.i j() {
        h3.i iVar = this.f102j;
        return iVar == null ? h3.j.f1457d : iVar;
    }

    @Override // j3.a
    public final StackTraceElement k() {
        return null;
    }

    @Override // j3.a
    public final Object l(Object obj) {
        Throwable thA = d3.k.a(obj);
        if (thA != null) {
            this.f102j = new n(j(), thA);
        }
        h3.d dVar = this.f103k;
        if (dVar != null) {
            dVar.n(obj);
        }
        return i3.a.f1753d;
    }

    public final Object o(h3.d dVar, Object obj) {
        Comparable comparable;
        String strSubstring;
        h3.i iVarJ = dVar.j();
        w3.u.c(iVarJ);
        h3.i iVar = this.f102j;
        if (iVar != iVarJ) {
            int i4 = 0;
            if (iVar instanceof n) {
                String str = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((n) iVar).f95e + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                p3.g.e(str, "<this>");
                p3.g.e(str, "<this>");
                List listAsList = Arrays.asList("\r\n", "\n", "\r");
                p3.g.d(listAsList, "asList(...)");
                List listA = u3.f.A(new u3.i(new u3.i(str, new c1.a(6, listAsList)), new b1.a(16, str)));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listA) {
                    if (!v3.g.E((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(e3.o.V(arrayList));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    String str2 = (String) obj3;
                    int length = str2.length();
                    int length2 = 0;
                    while (true) {
                        if (length2 >= length) {
                            length2 = -1;
                            break;
                        }
                        if (!o.d.s(str2.charAt(length2))) {
                            break;
                        }
                        length2++;
                    }
                    if (length2 == -1) {
                        length2 = str2.length();
                    }
                    arrayList2.add(Integer.valueOf(length2));
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    comparable = (Comparable) it.next();
                    while (it.hasNext()) {
                        Comparable comparable2 = (Comparable) it.next();
                        if (comparable.compareTo(comparable2) > 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                int iIntValue = num != null ? num.intValue() : 0;
                int length3 = str.length();
                listA.size();
                int iS = e3.n.S(listA);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listA) {
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        e3.n.U();
                        throw null;
                    }
                    String str3 = (String) obj4;
                    if ((i4 == 0 || i4 == iS) && v3.g.E(str3)) {
                        strSubstring = null;
                    } else {
                        p3.g.e(str3, "<this>");
                        if (iIntValue < 0) {
                            throw new IllegalArgumentException(("Requested character count " + iIntValue + " is less than zero.").toString());
                        }
                        int length4 = str3.length();
                        if (iIntValue <= length4) {
                            length4 = iIntValue;
                        }
                        strSubstring = str3.substring(length4);
                        p3.g.d(strSubstring, "substring(...)");
                    }
                    if (strSubstring != null) {
                        arrayList3.add(strSubstring);
                    }
                    i4 = i6;
                }
                StringBuilder sb = new StringBuilder(length3);
                e3.m.b0(arrayList3, sb, "\n", "", "", "...", null);
                String string = sb.toString();
                p3.g.d(string, "toString(...)");
                throw new IllegalStateException(string.toString());
            }
            if (((Number) iVarJ.s(0, new v(0, this))).intValue() != this.f101i) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f100h + ",\n\t\tbut emission happened in " + iVarJ + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f102j = iVarJ;
        }
        this.f103k = dVar;
        o3.f fVar = u.f105a;
        z3.f fVar2 = this.f99g;
        p3.g.c(fVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object objF = fVar.f(fVar2, obj, this);
        if (!p3.g.a(objF, i3.a.f1753d)) {
            this.f103k = null;
        }
        return objF;
    }
}
