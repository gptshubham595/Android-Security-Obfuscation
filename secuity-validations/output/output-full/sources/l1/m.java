package l1;

import android.text.Layout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1988a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1989b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1990c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1991d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1992e;

    public m(Map map) {
        p3.g.e(map, "initialState");
        this.f1989b = new LinkedHashMap(map);
        this.f1990c = new LinkedHashMap();
        this.f1991d = new LinkedHashMap();
        this.f1992e = new LinkedHashMap();
        this.f1988a = new b.e(2, this);
    }

    @Override // l1.p
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.f1988a;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((o) arrayList.get(i4)).f2000a.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d3.e, java.lang.Object] */
    @Override // l1.p
    public float b() {
        return ((Number) this.f1992e.getValue()).floatValue();
    }

    public float c(int i4, boolean z4) {
        Layout layout = (Layout) this.f1989b;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i4));
        if (i4 > lineEnd) {
            i4 = lineEnd;
        }
        return z4 ? layout.getPrimaryHorizontal(i4) : layout.getSecondaryHorizontal(i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float d(int r29, boolean r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.m.d(int, boolean, boolean):float");
    }

    public int e(int i4, int i5) {
        while (i4 > i5) {
            char cCharAt = ((Layout) this.f1989b).getText().charAt(i4 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((p3.g.f(cCharAt, 8192) < 0 || p3.g.f(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i4;
            }
            i4--;
        }
        return i4;
    }

    public void f(Object obj, String str) {
        b4.u uVar = a4.c.f64b;
        p3.g.e(str, "key");
        ((LinkedHashMap) this.f1989b).put(str, obj);
        z3.o oVar = (z3.o) ((LinkedHashMap) this.f1991d).get(str);
        if (oVar != null) {
            ((z3.b0) oVar).i(null, obj == null ? uVar : obj);
        }
        z3.o oVar2 = (z3.o) ((LinkedHashMap) this.f1992e).get(str);
        if (oVar2 != null) {
            z3.b0 b0Var = (z3.b0) oVar2;
            if (obj == null) {
                obj = uVar;
            }
            b0Var.i(null, obj);
        }
    }

    public m(Layout layout) {
        this.f1989b = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iC = v3.g.C(((Layout) this.f1989b).getText(), '\n', length, 4);
            length = iC < 0 ? ((Layout) this.f1989b).getText().length() : iC + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < ((Layout) this.f1989b).getText().length());
        this.f1988a = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(null);
        }
        this.f1990c = arrayList2;
        this.f1991d = new boolean[((ArrayList) this.f1988a).size()];
        ((ArrayList) this.f1988a).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    public m(e eVar, g0 g0Var, List list, w1.c cVar, o1.e eVar2) {
        int i4;
        String strSubstring;
        List list2;
        ArrayList arrayList;
        ?? arrayList2;
        int i5;
        String str;
        int i6;
        int i7;
        e3.u uVar;
        List list3;
        e eVar3 = eVar;
        this.f1989b = eVar3;
        this.f1990c = list;
        final int i8 = 0;
        this.f1991d = a.a.w(new o3.a(this) { // from class: l1.l

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ m f1987e;

            {
                this.f1987e = this;
            }

            @Override // o3.a
            public final Object a() {
                Object obj;
                Object obj2;
                switch (i8) {
                    case 0:
                        ArrayList arrayList3 = (ArrayList) this.f1987e.f1988a;
                        if (arrayList3.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList3.get(0);
                            float fC = ((o) obj3).f2000a.c();
                            int iS = e3.n.S(arrayList3);
                            int i9 = 1;
                            if (1 <= iS) {
                                while (true) {
                                    Object obj4 = arrayList3.get(i9);
                                    float fC2 = ((o) obj4).f2000a.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj3 = obj4;
                                        fC = fC2;
                                    }
                                    if (i9 != iS) {
                                        i9++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        o oVar = (o) obj;
                        return Float.valueOf(oVar != null ? oVar.f2000a.c() : 0.0f);
                    default:
                        ArrayList arrayList4 = (ArrayList) this.f1987e.f1988a;
                        if (arrayList4.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList4.get(0);
                            float fC3 = ((o) obj5).f2000a.f2848i.c();
                            int iS2 = e3.n.S(arrayList4);
                            int i10 = 1;
                            if (1 <= iS2) {
                                while (true) {
                                    Object obj6 = arrayList4.get(i10);
                                    float fC4 = ((o) obj6).f2000a.f2848i.c();
                                    if (Float.compare(fC3, fC4) < 0) {
                                        obj5 = obj6;
                                        fC3 = fC4;
                                    }
                                    if (i10 != iS2) {
                                        i10++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        o oVar2 = (o) obj2;
                        return Float.valueOf(oVar2 != null ? oVar2.f2000a.f2848i.c() : 0.0f);
                }
            }
        });
        final int i9 = 1;
        this.f1992e = a.a.w(new o3.a(this) { // from class: l1.l

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ m f1987e;

            {
                this.f1987e = this;
            }

            @Override // o3.a
            public final Object a() {
                Object obj;
                Object obj2;
                switch (i9) {
                    case 0:
                        ArrayList arrayList3 = (ArrayList) this.f1987e.f1988a;
                        if (arrayList3.isEmpty()) {
                            obj = null;
                        } else {
                            Object obj3 = arrayList3.get(0);
                            float fC = ((o) obj3).f2000a.c();
                            int iS = e3.n.S(arrayList3);
                            int i92 = 1;
                            if (1 <= iS) {
                                while (true) {
                                    Object obj4 = arrayList3.get(i92);
                                    float fC2 = ((o) obj4).f2000a.c();
                                    if (Float.compare(fC, fC2) < 0) {
                                        obj3 = obj4;
                                        fC = fC2;
                                    }
                                    if (i92 != iS) {
                                        i92++;
                                    }
                                }
                            }
                            obj = obj3;
                        }
                        o oVar = (o) obj;
                        return Float.valueOf(oVar != null ? oVar.f2000a.c() : 0.0f);
                    default:
                        ArrayList arrayList4 = (ArrayList) this.f1987e.f1988a;
                        if (arrayList4.isEmpty()) {
                            obj2 = null;
                        } else {
                            Object obj5 = arrayList4.get(0);
                            float fC3 = ((o) obj5).f2000a.f2848i.c();
                            int iS2 = e3.n.S(arrayList4);
                            int i10 = 1;
                            if (1 <= iS2) {
                                while (true) {
                                    Object obj6 = arrayList4.get(i10);
                                    float fC4 = ((o) obj6).f2000a.f2848i.c();
                                    if (Float.compare(fC3, fC4) < 0) {
                                        obj5 = obj6;
                                        fC3 = fC4;
                                    }
                                    if (i10 != iS2) {
                                        i10++;
                                    }
                                }
                            }
                            obj2 = obj5;
                        }
                        o oVar2 = (o) obj2;
                        return Float.valueOf(oVar2 != null ? oVar2.f2000a.f2848i.c() : 0.0f);
                }
            }
        });
        q qVar = g0Var.f1978b;
        int i10 = f.f1964a;
        ArrayList arrayList3 = eVar3.f1959g;
        String str2 = eVar3.f1957e;
        e3.u uVar2 = e3.u.f1130d;
        List listG0 = arrayList3 != null ? e3.m.g0(arrayList3, new d(i9)) : uVar2;
        ArrayList arrayList4 = new ArrayList();
        e3.k kVar = new e3.k();
        int size = listG0.size();
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            c cVar2 = (c) listG0.get(i11);
            q qVarA = qVar.a((q) cVar2.f1935a);
            int i13 = cVar2.f1936b;
            int i14 = cVar2.f1937c;
            if (i13 > i14) {
                q1.a.a("Reversed range is not supported");
            }
            while (i12 < i13 && !kVar.isEmpty()) {
                c cVar3 = (c) kVar.last();
                List list4 = listG0;
                int i15 = cVar3.f1937c;
                e3.u uVar3 = uVar2;
                Object obj = cVar3.f1935a;
                if (i13 < i15) {
                    arrayList4.add(new c(i12, i13, obj));
                    i12 = i13;
                    listG0 = list4;
                    uVar2 = uVar3;
                } else {
                    int i16 = size;
                    arrayList4.add(new c(i12, i15, obj));
                    i12 = cVar3.f1937c;
                    while (!kVar.isEmpty() && i12 == ((c) kVar.last()).f1937c) {
                        kVar.removeLast();
                    }
                    listG0 = list4;
                    uVar2 = uVar3;
                    size = i16;
                }
            }
            List list5 = listG0;
            e3.u uVar4 = uVar2;
            int i17 = size;
            if (i12 < i13) {
                arrayList4.add(new c(i12, i13, qVar));
                i12 = i13;
            }
            c cVar4 = (c) (kVar.isEmpty() ? null : kVar.f1127e[kVar.h(e3.n.S(kVar) + kVar.f1126d)]);
            if (cVar4 != null) {
                int i18 = cVar4.f1937c;
                Object obj2 = cVar4.f1935a;
                int i19 = cVar4.f1936b;
                if (i19 == i13 && i18 == i14) {
                    kVar.removeLast();
                    kVar.addLast(new c(i13, i14, ((q) obj2).a(qVarA)));
                } else if (i19 == i18) {
                    arrayList4.add(new c(i19, i18, obj2));
                    kVar.removeLast();
                    kVar.addLast(new c(i13, i14, qVarA));
                } else if (i18 >= i14) {
                    kVar.addLast(new c(i13, i14, ((q) obj2).a(qVarA)));
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                kVar.addLast(new c(i13, i14, qVarA));
            }
            i11++;
            listG0 = list5;
            uVar2 = uVar4;
            size = i17;
        }
        e3.u uVar5 = uVar2;
        while (i12 <= str2.length() && !kVar.isEmpty()) {
            c cVar5 = (c) kVar.last();
            Object obj3 = cVar5.f1935a;
            int i20 = cVar5.f1937c;
            arrayList4.add(new c(i12, i20, obj3));
            while (!kVar.isEmpty() && i20 == ((c) kVar.last()).f1937c) {
                kVar.removeLast();
            }
            i12 = i20;
        }
        if (i12 < str2.length()) {
            arrayList4.add(new c(i12, str2.length(), qVar));
        }
        if (arrayList4.isEmpty()) {
            i4 = 0;
            arrayList4.add(new c(0, 0, qVar));
        } else {
            i4 = 0;
        }
        ArrayList arrayList5 = new ArrayList(arrayList4.size());
        int size2 = arrayList4.size();
        int i21 = i4;
        while (i21 < size2) {
            c cVar6 = (c) arrayList4.get(i21);
            int i22 = cVar6.f1936b;
            int i23 = cVar6.f1937c;
            if (i22 != i23) {
                strSubstring = str2.substring(i22, i23);
                p3.g.d(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            if (i22 == i23 || (list2 = eVar3.f1956d) == null) {
                arrayList = arrayList4;
                str = str2;
                i6 = size2;
                i7 = i21;
                uVar = null;
            } else {
                if (i22 == 0 && i23 >= str2.length()) {
                    arrayList2 = new ArrayList(list2.size());
                    int size3 = list2.size();
                    arrayList = arrayList4;
                    int i24 = 0;
                    while (i24 < size3) {
                        int i25 = size3;
                        Object obj4 = list2.get(i24);
                        int i26 = i24;
                        if (!(((b) ((c) obj4).f1935a) instanceof q)) {
                            arrayList2.add(obj4);
                        }
                        i24 = i26 + 1;
                        size3 = i25;
                    }
                } else {
                    arrayList = arrayList4;
                    arrayList2 = new ArrayList(list2.size());
                    int size4 = list2.size();
                    int i27 = 0;
                    while (i27 < size4) {
                        int i28 = size4;
                        c cVar7 = (c) list2.get(i27);
                        int i29 = i27;
                        Object obj5 = cVar7.f1935a;
                        int i30 = cVar7.f1937c;
                        String str3 = str2;
                        int i31 = cVar7.f1936b;
                        int i32 = size2;
                        if ((((b) obj5) instanceof q) || !f.a(i22, i23, i31, i30)) {
                            i5 = i21;
                        } else {
                            i5 = i21;
                            arrayList2.add(new c((b) cVar7.f1935a, o.d.j(i31, i22, i23) - i22, o.d.j(i30, i22, i23) - i22, cVar7.f1938d));
                        }
                        i27 = i29 + 1;
                        size4 = i28;
                        str2 = str3;
                        size2 = i32;
                        i21 = i5;
                    }
                }
                str = str2;
                i6 = size2;
                i7 = i21;
                uVar = arrayList2;
            }
            e eVar4 = new e(strSubstring, uVar == null ? uVar5 : uVar);
            q qVar2 = (q) cVar6.f1935a;
            g0 g0Var2 = new g0(g0Var.f1977a, qVar.a(qVar2.f2004b == Integer.MIN_VALUE ? new q(qVar2.f2003a, qVar.f2004b, qVar2.f2005c, qVar2.f2006d, qVar2.f2007e, qVar2.f2008f, qVar2.f2009g, qVar2.f2010h, qVar2.f2011i) : qVar2));
            ?? r12 = eVar4.f1956d;
            e3.u uVar6 = r12 == 0 ? uVar5 : r12;
            List list6 = (List) this.f1990c;
            ArrayList arrayList6 = new ArrayList(list6.size());
            int size5 = list6.size();
            int i33 = 0;
            while (i33 < size5) {
                c cVar8 = (c) list6.get(i33);
                int i34 = cVar8.f1936b;
                int i35 = cVar8.f1937c;
                if (f.a(i22, i23, i34, i35)) {
                    if (i22 > i34 || i35 > i23) {
                        q1.a.a("placeholder can not overlap with paragraph.");
                    }
                    list3 = list6;
                    arrayList6.add(new c(i34 - i22, i35 - i22, cVar8.f1935a));
                } else {
                    list3 = list6;
                }
                i33++;
                list6 = list3;
            }
            arrayList5.add(new o(new s1.d(strSubstring, g0Var2, uVar6, arrayList6, eVar2, cVar), i22, i23));
            i21 = i7 + 1;
            eVar3 = eVar;
            arrayList4 = arrayList;
            str2 = str;
            size2 = i6;
        }
        this.f1988a = arrayList5;
    }
}
